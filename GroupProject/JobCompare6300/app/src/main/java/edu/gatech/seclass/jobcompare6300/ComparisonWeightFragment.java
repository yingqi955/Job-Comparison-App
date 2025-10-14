package edu.gatech.seclass.jobcompare6300;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.slider.Slider;

public class ComparisonWeightFragment extends Fragment {
    private JobViewModel jobViewModel;

//    EditText cw_salary_weight;
//    EditText cw_bonus_weight;
//    EditText cw_match401k_weight;
//    EditText cw_internet_stipend_weight;
//    EditText cw_accident_insurance_weight;
//    EditText cw_tuition_reimbursement_weight;

    Button cw_cancel_button;
    Button cw_save_button;

    Slider cw_salary_weight_slide;
    Slider cw_bonus_weight_slide;
    Slider cw_match401k_weight_slide;
    Slider cw_internet_stipend_weight_slide;
    Slider cw_accident_insurance_weight_slide;
    Slider cw_tuition_reimbursement_weight_slide;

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

        cw_salary_weight_slide = view.findViewById(R.id.cw_salary_weight_slider);
//        cw_salary_weight = view.findViewById(R.id.cw_salary_weight_edittext);
//        cw_bonus_weight = view.findViewById(R.id.cw_bonus_weight_edittext);
        cw_bonus_weight_slide = view.findViewById(R.id.cw_bonus_weight_slider);
        cw_match401k_weight_slide = view.findViewById(R.id.cw_match401k_weight_slider);
        cw_internet_stipend_weight_slide = view.findViewById(R.id.cw_internet_stipend_weight_slider);
        cw_accident_insurance_weight_slide = view.findViewById(R.id.cw_accident_insurance_weight_slider);
        cw_tuition_reimbursement_weight_slide = view.findViewById(R.id.cw_tuition_reimbursement_weight_slider);

        cw_cancel_button = view.findViewById(R.id.cw_cancel_button);
        cw_save_button = view.findViewById(R.id.cw_save_button);

        //clear text fields or set to current weights
        jobViewModel.getCurrentWeights().observe(getViewLifecycleOwner(), weights -> {
            if(weights == null) {
                cw_save_button.setText("Save Weights");
            }
            else {
                cw_salary_weight_slide.setValue((float)weights.yearlySalaryWeight);
                cw_bonus_weight_slide.setValue((float)weights.yearlyBonusWeight);
                cw_match401k_weight_slide.setValue((float)weights.match401kWeight);
                cw_internet_stipend_weight_slide.setValue((float)weights.internetStipendWeight);
                cw_accident_insurance_weight_slide.setValue((float)weights.accidentInsuranceWeight);
                cw_tuition_reimbursement_weight_slide.setValue((float)weights.tuitionReimbursementWeight);

                cw_save_button.setText("Update Weights");
            }
        });

        // cancel button functionality
        cw_cancel_button.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Cancelled", Toast.LENGTH_SHORT).show();
            NavHostFragment.findNavController(this).popBackStack(R.id.mainMenuFragment, false); // return to main menu
        });


        //save button functionality
        cw_save_button.setOnClickListener(v -> {
            if(!validateWeightFields()) {
                Toast.makeText(requireContext(), "Weights must be 0-9", Toast.LENGTH_SHORT).show();
                return;
            }

            Weights weights = new Weights();
            weights.yearlySalaryWeight = (int) cw_salary_weight_slide.getValue();
            weights.yearlyBonusWeight = (int) cw_bonus_weight_slide.getValue();
            weights.match401kWeight = (int) cw_match401k_weight_slide.getValue();
            weights.internetStipendWeight = (int) cw_internet_stipend_weight_slide.getValue();
            weights.accidentInsuranceWeight = (int) cw_accident_insurance_weight_slide.getValue();
            weights.tuitionReimbursementWeight = (int) cw_tuition_reimbursement_weight_slide.getValue();

            jobViewModel.saveCurrentWeights(weights);
            Toast.makeText(requireContext(), "Weights saved", Toast.LENGTH_SHORT).show();
            NavHostFragment.findNavController(this).popBackStack(R.id.mainMenuFragment, false); // return to main menu

        });
        // Clearing the text fields or setting them to the current job
        // need to do this but I need to get current weights
        return view;
    }
    //no longer need to check weight values
    private boolean validateWeightFields(){
        return true;
    }
//    private boolean validateWeightFields(){
//        boolean okFlag = true;
//        try{
//            int salaryWeight = Integer.parseInt(cw_salary_weight_slide.getValue());
//
//            if (salaryWeight < 0 || salaryWeight > 9) {
//                cw_salary_weight.setError("Salary weight must be between 0 and 9");
//                okFlag = false;
//            } else {
//                cw_salary_weight.setError(null);
//            }
//        }catch (NumberFormatException e) {
//            cw_salary_weight.setError("Must be an integer 0-9");
////        System.out.println("Must be an integer 0-9");
//        okFlag = false;
//        }
//        try{
//            int bonusWeight = Integer.parseInt(cw_bonus_weight.getText().toString().trim());
//
//            if (bonusWeight < 0 || bonusWeight > 9) {
//                cw_bonus_weight.setError("Bonus weight must be between 0 and 9");
//                okFlag = false;
//            } else {
//                cw_bonus_weight.setError(null);
//            }
//        }catch (NumberFormatException e) {
//            cw_bonus_weight.setError("Must be an integer 0-9");
////            System.out.println("Must be an integer 0-9");
//            okFlag = false;
//        }
//        try{
//            int match401kWeight = Integer.parseInt(cw_match401k_weight.getText().toString().trim());
//
//            if (match401kWeight < 0 || match401kWeight > 9) {
//                cw_match401k_weight.setError("401k weight must be between 0 and 9");
//                okFlag = false;
//            } else {
//                cw_match401k_weight.setError(null);
//            }
//            }catch (NumberFormatException e) {
//            cw_match401k_weight.setError("Must be an integer 0-9");
////            System.out.println("Must be an integer 0-9");
//            okFlag = false;
//        }
//        try{
//            int internetStipendWeight = Integer.parseInt(cw_internet_stipend_weight.getText().toString().trim());
//
//            if (internetStipendWeight < 0 || internetStipendWeight > 9) {
//                cw_internet_stipend_weight.setError("Internet stipend weight must be between 0 and 9");
//                okFlag = false;
//            } else {
//                cw_internet_stipend_weight.setError(null);
//            }
//        }catch (NumberFormatException e) {
////            System.out.println("Must be an integer 0-9");
//            cw_internet_stipend_weight.setError("Must be an integer 0-9");
//            okFlag = false;
//        }
//        try{
//            int accidentInsuranceWeight = Integer.parseInt(cw_accident_insurance_weight.getText().toString().trim());
//
//            if (accidentInsuranceWeight < 0 || accidentInsuranceWeight > 9) {
//                cw_accident_insurance_weight.setError("Accident insurance weight must be between 0 and 9");
//                okFlag = false;
//            } else {
//                cw_accident_insurance_weight.setError(null);
//            }
//        }catch (NumberFormatException e) {
////            System.out.println("Must be an integer 0-9");
//            cw_accident_insurance_weight.setError("Must be an integer 0-9");
//            okFlag = false;
//        }
//        try{
//            int tuitionReimbursementWeight = Integer.parseInt(cw_tuition_reimbursement_weight.getText().toString().trim());
//
//            if (tuitionReimbursementWeight < 0 || tuitionReimbursementWeight > 9) {
//                cw_tuition_reimbursement_weight.setError("Tuition reimbursement weight must be between 0 and 9");
//                okFlag = false;
//            } else {
//                cw_tuition_reimbursement_weight.setError(null);
//            }
//        }catch (NumberFormatException e) {
//            cw_tuition_reimbursement_weight.setError("Must be an integer 0-9");
////            System.out.println("Must be an integer 0-9");
//            okFlag = false;
//        }
//
//        return okFlag;
//    }
}
