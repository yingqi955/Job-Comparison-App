package edu.gatech.seclass.jobcompare6300;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.DecimalFormat;

public class CompareTwoJobsFragment extends Fragment {

    private static final String ARG_JOB_ID_LEFT = "jobIDLeft";
    private static final String ARG_JOB_ID_RIGHT = "JobIDRight";
    private static final String ARG_SOURCE_FRAGMENT = "sourceFragment";

    private Long jobIDLeft;
    private Long jobIDRight;
    private String sourceFragment;

    private Job jobLeft;
    private Job jobRight;
    private Weights weights;



    private JobViewModel jobViewModel;

    TextView cmpTblHeaderLeft;
    TextView cmpTblTitleLeft;
    TextView cmpTblCompanyLeft;
    TextView cmpTblLocationLeft;
    TextView cmpTblAysLeft;
    TextView cmpTblAybLeft;
    TextView cmpTbl401kLeft;
    TextView cmpTblIsLeft;
    TextView cmpTblAiLeft;
    TextView cmpTblTrLeft;
    TextView cmpTblJsLeft;

    TextView cmpTblHeaderRight;
    TextView cmpTblTitleRight;
    TextView cmpTblCompanyRight;
    TextView cmpTblLocationRight;
    TextView cmpTblAysRight;
    TextView cmpTblAybRight;
    TextView cmpTbl401kRight;
    TextView cmpTblIsRight;
    TextView cmpTblAiRight;
    TextView cmpTblTrRight;
    TextView cmpTblJsRight;



    public CompareTwoJobsFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_compare_two_jobs, container, false);

        cmpTblHeaderLeft = v.findViewById(R.id.cmp_tbl_header_left);
        cmpTblTitleLeft = v.findViewById(R.id.cmp_tbl_title_left);
        cmpTblCompanyLeft = v.findViewById(R.id.cmp_tbl_company_left);
        cmpTblLocationLeft = v.findViewById(R.id.cmp_tbl_location_left);
        cmpTblAysLeft = v.findViewById(R.id.cmp_tbl_ays_left);
        cmpTblAybLeft = v.findViewById(R.id.cmp_tbl_ayb_left);
        cmpTbl401kLeft = v.findViewById(R.id.cmp_tbl_401k_left);
        cmpTblIsLeft = v.findViewById(R.id.cmp_tbl_is_left);
        cmpTblAiLeft = v.findViewById(R.id.cmp_tbl_ai_left);
        cmpTblTrLeft = v.findViewById(R.id.cmp_tbl_tr_left);
        cmpTblJsLeft = v.findViewById(R.id.cmp_tbl_js_left);

        cmpTblHeaderRight = v.findViewById(R.id.cmp_tbl_header_right);
        cmpTblTitleRight = v.findViewById(R.id.cmp_tbl_title_right);
        cmpTblCompanyRight = v.findViewById(R.id.cmp_tbl_company_right);
        cmpTblLocationRight = v.findViewById(R.id.cmp_tbl_location_right);
        cmpTblAysRight = v.findViewById(R.id.cmp_tbl_ays_right);
        cmpTblAybRight = v.findViewById(R.id.cmp_tbl_ayb_right);
        cmpTbl401kRight = v.findViewById(R.id.cmp_tbl_401k_right);
        cmpTblIsRight = v.findViewById(R.id.cmp_tbl_is_right);
        cmpTblAiRight = v.findViewById(R.id.cmp_tbl_ai_right);
        cmpTblTrRight = v.findViewById(R.id.cmp_tbl_tr_right);
        cmpTblJsRight = v.findViewById(R.id.cmp_tbl_js_right);

        return  v;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        jobViewModel = new ViewModelProvider(this).get(JobViewModel.class);

        CompareTwoJobsFragmentArgs args = CompareTwoJobsFragmentArgs.fromBundle(getArguments());
        jobIDLeft = args.getJobIdLeft();
        jobIDRight = args.getJobIdRight();
        sourceFragment = args.getSourceFragment();

        if(jobIDLeft != null && jobIDRight != null && sourceFragment != null) {

            if(sourceFragment.equals("jobOfferFragment")) {
                cmpTblHeaderLeft.setText("Current Job");
                cmpTblHeaderRight.setText("Last Saved Job Offer");
            }
            else {
                cmpTblHeaderLeft.setText("Job 1");
                cmpTblHeaderRight.setText("Job 2");
            }

            jobViewModel.getJobById(jobIDLeft).observe(getViewLifecycleOwner(), job -> {
                jobLeft = job;
                tryPopulateTable();
            });

            jobViewModel.getJobById(jobIDRight).observe(getViewLifecycleOwner(), job -> {
                jobRight = job;
                tryPopulateTable();
            });

            // TODO not yet implemented
//            jobViewModel.getComparisonWeights().observe(getViewLifecycleOwner(), weights -> {
//                this.weights = weights;
//                tryPopulateTable();
//            });
            // TODO Testing
            this.weights = new Weights();
            this.weights.yearlySalaryWeight = 1;
            this.weights.yearlyBonusWeight = 1;
            this.weights.match401kWeight = 1;
            this.weights.internetStipendWeight = 1;
            this.weights.accidentInsuranceWeight = 1;
            this.weights.tuitionReimbursementWeight = 1;

        }
    }

    private void tryPopulateTable() {
        if(jobLeft == null || jobRight == null || weights == null) {
            return; //wait until all data is loaded
        }

        RankedJob rankedJobLeft = JobRanker.getRankedJob(jobLeft, weights);
        RankedJob rankedJobRight = JobRanker.getRankedJob(jobRight, weights);


        cmpTblTitleLeft.setText(rankedJobLeft.job.title);
        cmpTblCompanyLeft.setText(rankedJobLeft.job.company);
        cmpTblLocationLeft.setText(rankedJobLeft.job.city + ", " + rankedJobLeft.job.state);
        cmpTblAysLeft.setText(withTwoDecimal(rankedJobLeft.adjustedYearlySalary));
        cmpTblAybLeft.setText(withTwoDecimal(rankedJobLeft.adjustedYearlyBonus));
        cmpTbl401kLeft.setText(String.valueOf(rankedJobLeft.job.match401k));
        cmpTblIsLeft.setText(withTwoDecimal(rankedJobLeft.job.internetStipend));
        cmpTblAiLeft.setText(withTwoDecimal(rankedJobLeft.job.accidentInsurance));
        cmpTblTrLeft.setText(withTwoDecimal(rankedJobLeft.job.tuitionReimbursement));
        cmpTblJsLeft.setText(withTwoDecimal(rankedJobLeft.jobScore));

        cmpTblTitleRight.setText(rankedJobRight.job.title);
        cmpTblCompanyRight.setText(rankedJobRight.job.company);
        cmpTblLocationRight.setText(rankedJobRight.job.city + ", " + jobRight.state);
        cmpTblAysRight.setText(withTwoDecimal(rankedJobRight.adjustedYearlySalary));
        cmpTblAybRight.setText(withTwoDecimal(rankedJobRight.adjustedYearlyBonus));
        cmpTbl401kRight.setText(String.valueOf(rankedJobRight.job.match401k));
        cmpTblIsRight.setText(withTwoDecimal(rankedJobRight.job.internetStipend));
        cmpTblAiRight.setText(withTwoDecimal(rankedJobRight.job.accidentInsurance));
        cmpTblTrRight.setText(withTwoDecimal(rankedJobRight.job.tuitionReimbursement));
        cmpTblJsRight.setText(withTwoDecimal(rankedJobRight.jobScore));



    }

    private String withTwoDecimal(Double value) {
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        return decimalFormat.format(value);
    }
}