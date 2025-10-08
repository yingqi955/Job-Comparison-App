package edu.gatech.seclass.jobcompare6300;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "weights_table")
public class Weights {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "weights_id")
    public Long weightID;
    @ColumnInfo(name = "salary_weight")
    public int salaryWeight;

    @ColumnInfo(name = "bonus_weight")
    public int bonusWeight;

    @ColumnInfo(name = "match401k_weight")
    public int match401kWeight;

    @ColumnInfo(name = "internet_stipend_weight")
    public int internetStipendWeight;

    @ColumnInfo(name = "accident_insurance_weight")
    public int accidentInsuranceWeight;

    @ColumnInfo(name = "tuition_reimbursement_weight")
    public int tuitionReimbursementWeight;

}
