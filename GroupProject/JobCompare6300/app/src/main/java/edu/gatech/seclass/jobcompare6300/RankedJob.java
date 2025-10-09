package edu.gatech.seclass.jobcompare6300;

public class RankedJob {
    Job job;

    double adjustedYearlySalary;

    double adjustedYearlyBonus;

    double jobScore;

    public RankedJob(Job job, double adjustedYearlySalary, double adjustedYearlyBonus, double jobScore) {
        this.job = job;
        this.adjustedYearlySalary = adjustedYearlySalary;
        this.adjustedYearlyBonus = adjustedYearlyBonus;
        this.jobScore = jobScore;
    }
}
