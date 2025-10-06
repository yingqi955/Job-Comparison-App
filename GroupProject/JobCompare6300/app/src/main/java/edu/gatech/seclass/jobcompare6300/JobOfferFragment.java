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

public class JobOfferFragment extends Fragment {
    private JobViewModel jobViewModel;

    EditText jo_title;
    EditText jo_company;
    EditText jo_city;
    EditText jo_state;
    EditText jo_col_index;
    EditText jo_yearly_salary;
    EditText jo_yearly_bonus;
    EditText jo_401k_match;
    EditText jo_internet_stipend;
    EditText jo_accident_insurance;
    EditText jo_tuition_reimbursement;

    Button jo_cancel_button;
    Button jo_add_button;
    Button jo_compare_button;

    public JobOfferFragment() {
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
        View view = inflater.inflate(R.layout.fragment_job_offer, container, false);

        jobViewModel = new ViewModelProvider(requireActivity()).get(JobViewModel.class);

        jo_title = view.findViewById(R.id.jo_title_edittext);
        jo_company = view.findViewById(R.id.jo_company_edittext);
        jo_city = view.findViewById(R.id.jo_city_edittext);
        jo_state = view.findViewById(R.id.jo_state_edittext);
        jo_col_index = view.findViewById(R.id.jo_col_index_edittext);
        jo_yearly_salary = view.findViewById(R.id.jo_yearly_salary_edittext);
        jo_yearly_bonus = view.findViewById(R.id.jo_yearly_bonus_edittext);
        jo_401k_match = view.findViewById(R.id.jo_401kmatch_edittext);
        jo_internet_stipend = view.findViewById(R.id.jo_internet_stipend_edittext);
        jo_accident_insurance = view.findViewById(R.id.jo_accident_insurance_edittext);
        jo_tuition_reimbursement = view.findViewById(R.id.jo_tuition_reimbursement_edittext);


        jo_cancel_button = view.findViewById(R.id.jo_cancel_button);
        jo_add_button = view.findViewById(R.id.jo_add_button);
        jo_compare_button = view.findViewById(R.id.jo_compare_button);

        // Clearing the text fields
        clearFormFields();


        // Enabling/Disabling the compare button based on whether there is a current job and at least one job offer
        jo_compare_button.setEnabled(false);

        jobViewModel.canCompare().observe(getViewLifecycleOwner(), enabled -> {
            jo_compare_button.setEnabled(Boolean.TRUE.equals(enabled));
        });


        // Adding Add Job Offer button functionality
        jo_add_button.setOnClickListener(v -> {
            if(!validateFormFields()) {
                Toast.makeText(requireContext(), "Please enter correct information", Toast.LENGTH_SHORT).show();
                return;
            }

            Job job = new Job();
            job.title = jo_title.getText().toString();
            job.company = jo_company.getText().toString();
            job.city = jo_city.getText().toString();
            job.state = jo_state.getText().toString();
            job.costOfLivingIndex = Integer.parseInt(jo_col_index.getText().toString());
            job.yearlySalary = Double.parseDouble(jo_yearly_salary.getText().toString());
            job.yearlyBonus = Double.parseDouble(jo_yearly_bonus.getText().toString());
            job.match401k = Double.parseDouble(jo_401k_match.getText().toString());
            job.internetStipend = Double.parseDouble(jo_internet_stipend.getText().toString());
            job.accidentInsurance = Double.parseDouble(jo_accident_insurance.getText().toString());
            job.tuitionReimbursement = Double.parseDouble(jo_tuition_reimbursement.getText().toString());

            jobViewModel.insertJob(job);
            Toast.makeText(requireContext(), "Added Job Offer", Toast.LENGTH_SHORT).show();
//            requireActivity().getOnBackPressedDispatcher().onBackPressed(); //TODO

        });

        // Adding Cancel button functionality
        jo_cancel_button.setOnClickListener(v -> {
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
        jo_title.setText("");
        jo_company.setText("");
        jo_city.setText("");
        jo_state.setText("");
        jo_col_index.setText("");
        jo_yearly_salary.setText("");
        jo_yearly_bonus.setText("");
        jo_401k_match.setText("");
        jo_internet_stipend.setText("");
        jo_accident_insurance.setText("");
        jo_tuition_reimbursement.setText("");
    }

    private boolean validateFormFields() {
        String title = jo_title.getText().toString();
        String company = jo_company.getText().toString();
        boolean noErrorFlag = true;
        if(title.isEmpty()) {
            jo_title.setError("Title is required");
            noErrorFlag = false;
        }
        if(company.isEmpty()) {
            jo_company.setError("Company is required");
            noErrorFlag = false;
        }
        return noErrorFlag;
    }
}