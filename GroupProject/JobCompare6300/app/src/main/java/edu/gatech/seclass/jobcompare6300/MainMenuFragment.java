package edu.gatech.seclass.jobcompare6300;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class MainMenuFragment extends Fragment {

    Button mm_current_job_button;
    Button mm_job_offer_button;
    Button mm_comparison_weights_button;

    public MainMenuFragment() {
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
        View view = inflater.inflate(R.layout.fragment_main_menu, container, false);

        mm_current_job_button = view.findViewById(R.id.mm_current_job_button);
        mm_job_offer_button = view.findViewById(R.id.mm_job_offer_button);
        mm_comparison_weights_button = view.findViewById(R.id.mm_comparison_weights_button);



        mm_current_job_button.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_mainMenuFragment_to_currentJobFragment);
        });

        mm_comparison_weights_button.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_mainMenuFragment_to_comparisonWeightFragment);
        });


        mm_job_offer_button.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_mainMenuFragment_to_jobOfferFragment);
        });


        return view;
    }
}