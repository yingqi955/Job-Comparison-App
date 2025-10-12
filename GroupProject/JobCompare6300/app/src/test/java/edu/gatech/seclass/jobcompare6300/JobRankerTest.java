package edu.gatech.seclass.jobcompare6300;
//import edu.gatech.seclass.jobcompare6300.Job;

import org.junit.Before;
import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.robolectric.Robolectric;
//import org.robolectric.RobolectricTestRunner;
//import org.robolectric.annotation.Config;
//import android.widget.EditText;
import static org.junit.Assert.*;
//import android.widget.Button;
public class JobRankerTest {
    Job job = new Job();
    JobRanker jobRanker = new JobRanker();
    Weights weights = new Weights();
    @Before
    public void setUp(){
        //setting easily calculated values for verification
        job.title = "Software engineer";
        job.company = "Global";
        job.city = "Baton Rouge";
        job.state = "Louisiana";
        job.costOfLivingIndex = 110;
        job.yearlySalary = 100000.;
        job.yearlyBonus = 1000.;
        job.match401k = 1;
        job.internetStipend = 100.;
        job.accidentInsurance = 10000.;
        job.tuitionReimbursement = 1000.;

        weights.yearlySalaryWeight = 2;
        weights.yearlyBonusWeight = 3;
        weights.match401kWeight = 4;
        weights.internetStipendWeight = 5;
        weights.accidentInsuranceWeight = 6;
        weights.tuitionReimbursementWeight = 7;
    }
    @Test
    public void adjustForCostOfLiving_validInputs_returnsCorrectValueSalary(){
        job.yearlySalary = 120000.;
        job.costOfLivingIndex = 90;
        Double adjusted_salary = JobRanker.adjustForCostOfLiving(job.yearlySalary, job.costOfLivingIndex);
        assertEquals(133333.33, adjusted_salary, .01);


    }
    @Test
    public void adjustForCostOfLiving_validInputs_returnsCorrectValueBonus(){
        job.yearlyBonus = 10000.;
        job.costOfLivingIndex = 175;
        Double adjusted_bonus = JobRanker.adjustForCostOfLiving(job.yearlyBonus, job.costOfLivingIndex);
        assertEquals(5714.29, adjusted_bonus, .01);

    }


    @Test
    public void getJobScore_validInputs_returnsCorrectScore(){
        Double score = JobRanker.getJobScore(job, weights);
        assertEquals(9469.696967, score,.01);

    }

    @Test
    public void getJobScore_zeroWeights_weightsAreOne(){
        weights.yearlySalaryWeight = 0;
        weights.yearlyBonusWeight = 0;
        weights.match401kWeight = 0;
        weights.internetStipendWeight = 0;
        weights.accidentInsuranceWeight = 0;
        weights.tuitionReimbursementWeight = 0;
        Double score = JobRanker.getJobScore(job, weights);

        assertEquals(17304.5454, score,.01);

        //calculated by hand the score when weights are all 1

    }











}
