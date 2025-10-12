package edu.gatech.seclass.jobcompare6300;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import java.util.List;

public class JobCompareRepository {

    private final JobDAO jobDao;
    private final WeightsDAO weightsDao;
    private final AppStateDAO appStateDao;

    private final LiveData<Job> currentJob;
    private final LiveData<List<Job>> jobOffers;
    private final LiveData<Weights> currentWeights;
    private final LiveData<AppState> liveAppState;

    private final MediatorLiveData<Boolean> canCompare = new MediatorLiveData<>();


    public JobCompareRepository(Application application) {
        JobCompareRoomDatabase db = JobCompareRoomDatabase.getDatabase(application);
        this.jobDao = db.jobDao();
        this.appStateDao = db.appStateDao();
        this.currentJob = jobDao.getCurrentJob();
        this.jobOffers = jobDao.getJobOffers();
        //need this for weights
        this.weightsDao = db.weightsDao();
        this.currentWeights = weightsDao.getWeights();
        this.liveAppState = appStateDao.getLive();

        canCompare.setValue(false);
        canCompare.addSource(currentJob, job -> updateCanCompare());
        canCompare.addSource(jobOffers, jobs -> updateCanCompare());
        canCompare.addSource(currentWeights, weights -> updateCanCompare());


        JobCompareRoomDatabase.databaseExecutorService.execute(() -> {
            AppState s = new AppState();
            appStateDao.insertIfMissing(s);

            Weights w = new Weights();
            weightsDao.insert(w);

        });
    }

    private void updateCanCompare() {
        Job j = currentJob.getValue();
        List<Job> offers = jobOffers.getValue();
        Weights w = currentWeights.getValue();

        boolean enabled = (j != null) && (offers != null && !offers.isEmpty()) && (w != null);
        Boolean prev = canCompare.getValue();
        if (prev == null || prev != enabled) {
            canCompare.setValue(enabled);
        }
    }


    // reads
    public LiveData<Job> getCurrentJob() { return currentJob; }

    public LiveData<Weights> getCurrentWeights() { return currentWeights; }
    public LiveData<List<Job>> getJobOffers() { return jobOffers; }
    public LiveData<AppState> getLiveAppState() { return liveAppState; }

    public LiveData<Boolean> canCompare() { return canCompare; }

    public LiveData<Job> getJobById(long id) { return jobDao.getJobById(id); }


    // writes
    public void insertJob(Job job) {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> {
            Long id = jobDao.insert(job);
            appStateDao.setLastJobOfferId(id);
        });
    }

    public void updateJob(Job job) {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> jobDao.update(job));
    }

    public void deleteJob(Job job) {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> {
            jobDao.delete(job);
            // If the deleted job was current, Room FK onDelete=SET_NULL will clear currentJobId automatically
            // because of the foreign key on AppState.
        });
    }

    public void saveCurrentJob(Job formJob) {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> {
            AppState appState = appStateDao.getBlocking();
            if(appState == null || appState.currentJobId == null) {
                Long id = jobDao.insert(formJob);
                appStateDao.setCurrentJobId(id);
            }
            else {
                formJob.jobId = appState.currentJobId;
                jobDao.update(formJob);
            }
        });
            }

    public void setCurrentJob(long jobId) {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> appStateDao.setCurrentJobId(jobId));
    }

    public void clearCurrentJob() {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> appStateDao.setCurrentJobId(null));
    }

    public LiveData<Long> getCurrentJobId() { return appStateDao.getCurrentJobId(); }
    public LiveData<Long> getLastJobOfferId() { return appStateDao.getLastJobOfferId(); }



    public void saveCurrentWeights(Weights weights) {
        JobCompareRoomDatabase.databaseExecutorService.execute(() -> weightsDao.insert(weights));
    }
}
