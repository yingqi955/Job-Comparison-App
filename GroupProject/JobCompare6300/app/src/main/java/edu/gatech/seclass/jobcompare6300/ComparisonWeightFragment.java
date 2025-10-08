package edu.gatech.seclass.jobcompare6300;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ComparisonWeightFragment extends Fragment {
    private JobViewModel jobViewModel;

    EditText cw_salary_weight;
    EditText cw_bonus_weight;
    EditText cw_match401k_weight;
    EditText cw_internet_stipend_weight;
    EditText cw_accident_insurance_weight;
    EditText cw_tuition_reimbursement_weight;

    Button cw_cancel_button;
    Button cw_save_button;

    public ComparisonWeightFragment() {
        //empty constructor
    }
    @Override //restores the UI state if the activity is recreated.
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment- converts xml to view
        View view = inflater.inflate(R.layout.fragment_comparison_weight, container, false);
        // viewmodel is tied to the activity, gets the instance of jobviewmodel, can update UI when data changes
        jobViewModel = new ViewModelProvider(requireActivity()).get(JobViewModel.class);

        cw_salary_weight = view.findViewById(R.id.cw_salary_weight_edittext);
        cw_bonus_weight = view.findViewById(R.id.cw_bonus_weight_edittext);
        cw_match401k_weight = view.findViewById(R.id.cw_match401k_weight_edittext);
        cw_internet_stipend_weight = view.findViewById(R.id.cw_internet_stipend_weight_edittext);
        cw_accident_insurance_weight = view.findViewById(R.id.cw_accident_insurance_weight_edittext);
        cw_tuition_reimbursement_weight = view.findViewById(R.id.cw_tuition_reimbursement_weight_edittext);

        cw_cancel_button = view.findViewById(R.id.cw_cancel_button);
        cw_save_button = view.findViewById(R.id.cw_save_button);

        // Clearing the text fields or setting them to the current job
        // need to do this but I need to get current weights
        jobViewModel.getCurrentWeights().observe(getViewLifecycleOwner(), weights -> {
            if(weights == null) {
                clearFormFields();
            }
            else {
                cj_title.setText(job.title);
                cj_company.setText(job.company);
                cj_city.setText(job.city);
                cj_state.setText(job.state);
                cj_col_index.setText(String.valueOf(job.costOfLivingIndex));
                cj_yearly_salary.setText(String.valueOf(job.yearlySalary));
                cj_yearly_bonus.setText(String.valueOf(job.yearlyBonus));
                cj_401k_match.setText(String.valueOf(job.match401k));
                cj_internet_stipend.setText(String.valueOf(job.internetStipend));
                cj_accident_insurance.setText(String.valueOf(job.accidentInsurance));
                cj_tuition_reimbursement.setText(String.valueOf(job.tuitionReimbursement));
            }
    }



    