package edu.gatech.seclass.jobcompare6300;

public class ComparisonWeight {

    public int yearlySalaryWeight;
    public int yearlyBonusWeight;
    public int match401kWeight;
    public int internetStipendWeight;
    public int accidentInsuranceWeight;
    public int tuitionReimbursementWeight;

    public ComparisonWeight(int yearlySalaryWeight, int yearlyBonusWeight, int match401kWeight, int internetStipendWeight, int accidentInsuranceWeight, int tuitionReimbursementWeight) {
        this.yearlySalaryWeight = yearlySalaryWeight;
        this.yearlyBonusWeight = yearlyBonusWeight;
        this.match401kWeight = match401kWeight;
        this.internetStipendWeight = internetStipendWeight;
        this.accidentInsuranceWeight = accidentInsuranceWeight;
        this.tuitionReimbursementWeight = tuitionReimbursementWeight;
    }

    public ComparisonWeight(ComparisonWeight otherWeight) {
        this.yearlySalaryWeight = otherWeight.yearlySalaryWeight;
        this.yearlyBonusWeight = otherWeight.yearlyBonusWeight;
        this.match401kWeight = otherWeight.match401kWeight;
        this.internetStipendWeight = otherWeight.internetStipendWeight;
        this.accidentInsuranceWeight = otherWeight.accidentInsuranceWeight;
        this.tuitionReimbursementWeight = otherWeight.tuitionReimbursementWeight;
    }
}
