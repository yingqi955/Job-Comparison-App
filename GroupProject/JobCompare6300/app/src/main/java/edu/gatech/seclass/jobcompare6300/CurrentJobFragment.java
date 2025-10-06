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

public class CurrentJobFragment extends Fragment {

    private JobViewModel jobViewModel;

    EditText cj_title;
    EditText cj_company;
    EditText cj_city;
    EditText cj_state;
    EditText cj_col_index;
    EditText cj_yearly_salary;
    EditText cj_yearly_bonus;
    EditText cj_401k_match;
    EditText cj_internet_stipend;
    EditText cj_accident_insurance;
    EditText cj_tuition_reimbursement;

    Button cj_cancel_button;
    Button cj_save_button;

    public CurrentJobFragment() {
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
        View view = inflater.inflate(R.layout.fragment_current_job, container, false);

        jobViewModel = new ViewModelProvider(requireActivity()).get(JobViewModel.class);

        cj_title = view.findViewById(R.id.cj_title_edittext);
        cj_company = view.findViewById(R.id.cj_company_edittext);
        cj_city = view.findViewById(R.id.cj_city_edittext);
        cj_state = view.findViewById(R.id.cj_state_edittext);
        cj_col_index = view.findViewById(R.id.cj_col_index_edittext);
        cj_yearly_salary = view.findViewById(R.id.cj_yearly_salary_edittext);
        cj_yearly_bonus = view.findViewById(R.id.cj_yearly_bonus_edittext);
        cj_401k_match = view.findViewById(R.id.cj_401kmatch_edittext);
        cj_internet_stipend = view.findViewById(R.id.cj_internet_stipend_edittext);
        cj_accident_insurance = view.findViewById(R.id.cj_accident_insurance_edittext);
        cj_tuition_reimbursement = view.findViewById(R.id.cj_tuition_reimbursement_edittext);

        cj_cancel_button = view.findViewById(R.id.cj_cancel_button);
        cj_save_button = view.findViewById(R.id.cj_save_button);

        // Clearing the text fields or setting them to the current job
        jobViewModel.getCurrentJob().observe(getViewLifecycleOwner(), job -> {
            if(job == null) {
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
        });

        // Adding save button functionality
        cj_save_button.setOnClickListener(v -> {
            if(!validateFormFields()) {
                Toast.makeText(requireContext(), "Please enter correct information", Toast.LENGTH_SHORT).show();
                return;
            }

            Job job = new Job();
            job.title = cj_title.getText().toString();
            job.company = cj_company.getText().toString();
            job.city= cj_city.getText().toString();
            job.state = cj_state.getText().toString();
            job.costOfLivingIndex = Integer.parseInt(cj_col_index.getText().toString());
            job.yearlySalary = Double.parseDouble(cj_yearly_salary.getText().toString());
            job.yearlyBonus = Double.parseDouble(cj_yearly_bonus.getText().toString());
            job.match401k = Double.parseDouble(cj_401k_match.getText().toString());
            job.internetStipend = Double.parseDouble(cj_internet_stipend.getText().toString());
            job.accidentInsurance = Double.parseDouble(cj_accident_insurance.getText().toString());
            job.tuitionReimbursement = Double.parseDouble(cj_tuition_reimbursement.getText().toString());

            jobViewModel.saveCurrentJob(job);
            Toast.makeText(requireContext(), "Current job saved", Toast.LENGTH_SHORT).show();
            requireActivity().getOnBackPressedDispatcher().onBackPressed(); // return to main menu

        });

        // Adding cancel button functionality
        cj_cancel_button.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Cancelled", Toast.LENGTH_SHORT).show();
            requireActivity().getOnBackPressedDispatcher().onBackPressed();
        });


        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    private void clearFormFields() {
        cj_title.setText("");
        cj_company.setText("");
        cj_city.setText("");
        cj_state.setText("");
        cj_col_index.setText("");
        cj_yearly_salary.setText("");
        cj_yearly_bonus.setText("");
        cj_401k_match.setText("");
        cj_internet_stipend.setText("");
        cj_accident_insurance.setText("");
        cj_tuition_reimbursement.setText("");
    }

    private boolean validateFormFields() {
        String title = cj_title.getText().toString();
        String company = cj_company.getText().toString();
        boolean noErrorFlag = true;
        if(title.isEmpty()) {
            cj_title.setError("Title is required");
            noErrorFlag = false;
        }
        if(company.isEmpty()) {
            cj_company.setError("Company is required");
            noErrorFlag = false;
        }
        return noErrorFlag;
    }
}