package edu.gatech.seclass.jobcompare6300;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "weights_table")
public class Weights {
    @PrimaryKey
    @ColumnInfo(name = "weights_id")
    public int weightsID = 1;

    @ColumnInfo(name = "salary_weight")
    public int yearlySalaryWeight;

    @ColumnInfo(name = "bonus_weight")
    public int yearlyBonusWeight;

    @ColumnInfo(name = "match401k_weight")
    public int match401kWeight;

    @ColumnInfo(name = "internet_stipend_weight")
    public int internetStipendWeight;

    @ColumnInfo(name = "accident_insurance_weight")
    public int accidentInsuranceWeight;

    @ColumnInfo(name = "tuition_reimbursement_weight")
    public int tuitionReimbursementWeight;

    public Weights() {
    }

    public Weights(Weights otherWeights) {
        this.weightsID = otherWeights.weightsID;
        this.yearlySalaryWeight = otherWeights.yearlySalaryWeight;
        this.yearlyBonusWeight = otherWeights.yearlyBonusWeight;
        this.match401kWeight = otherWeights.match401kWeight;
        this.internetStipendWeight = otherWeights.internetStipendWeight;
        this.accidentInsuranceWeight = otherWeights.accidentInsuranceWeight;
        this.tuitionReimbursementWeight = otherWeights.tuitionReimbursementWeight;
    }

}
