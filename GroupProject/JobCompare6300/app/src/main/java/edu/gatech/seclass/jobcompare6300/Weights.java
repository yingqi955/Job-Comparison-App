package edu.gatech.seclass.jobcompare6300;

public class Weights {

    public int yearlySalaryWeight;
    public int yearlyBonusWeight;
    public int match401kWeight;
    public int internetStipendWeight;
    public int accidentInsuranceWeight;
    public int tuitionReimbursementWeight;

    public Weights(int yearlySalaryWeight, int yearlyBonusWeight, int match401kWeight, int internetStipendWeight, int accidentInsuranceWeight, int tuitionReimbursementWeight) {
        this.yearlySalaryWeight = yearlySalaryWeight;
        this.yearlyBonusWeight = yearlyBonusWeight;
        this.match401kWeight = match401kWeight;
        this.internetStipendWeight = internetStipendWeight;
        this.accidentInsuranceWeight = accidentInsuranceWeight;
        this.tuitionReimbursementWeight = tuitionReimbursementWeight;
    }

    public Weights(Weights otherWeights) {
        this.yearlySalaryWeight = otherWeights.yearlySalaryWeight;
        this.yearlyBonusWeight = otherWeights.yearlyBonusWeight;
        this.match401kWeight = otherWeights.match401kWeight;
        this.internetStipendWeight = otherWeights.internetStipendWeight;
        this.accidentInsuranceWeight = otherWeights.accidentInsuranceWeight;
        this.tuitionReimbursementWeight = otherWeights.tuitionReimbursementWeight;
    }
}
