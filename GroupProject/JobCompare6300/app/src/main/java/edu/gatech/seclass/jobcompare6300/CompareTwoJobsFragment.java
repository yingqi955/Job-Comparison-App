package edu.gatech.seclass.jobcompare6300;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class CompareTwoJobsFragment extends Fragment {

    private static final String ARG_JOB_ID_LEFT = "jobIDLeft";
    private static final String ARG_JOB_ID_RIGHT = "JobIDRight";
    private static final String ARG_SOURCE_FRAGMENT = "sourceFragment";

    private Long jobIDLeft;
    private Long jobIDRight;
    private String sourceFragment;



    private JobViewModel jobViewModel;

    TextView cmpTblHeaderLeft;
    TextView cmpTblTitleLeft;
    TextView cmpTblCompanyLeft;
    TextView cmpTblLocationLeft;
    TextView cmpTblAysLeft;
    TextView cmpTblAybLeft;
    TextView cmpTbl401kLeft;
    TextView cmpTblIsLeft;
    TextView cmpTblAiLeft;
    TextView cmpTblTrLeft;
    TextView cmpTblJsLeft;

    TextView cmpTblHeaderRight;
    TextView cmpTblTitleRight;
    TextView cmpTblCompanyRight;
    TextView cmpTblLocationRight;
    TextView cmpTblAysRight;
    TextView cmpTblAybRight;
    TextView cmpTbl401kRight;
    TextView cmpTblIsRight;
    TextView cmpTblAiRight;
    TextView cmpTblTrRight;
    TextView cmpTblJsRight;



    public CompareTwoJobsFragment() {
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
        View v = inflater.inflate(R.layout.fragment_compare_two_jobs, container, false);

        cmpTblHeaderLeft = v.findViewById(R.id.cmp_tbl_header_left);
        cmpTblTitleLeft = v.findViewById(R.id.cmp_tbl_title_left);
        cmpTblCompanyLeft = v.findViewById(R.id.cmp_tbl_company_left);
        cmpTblLocationLeft = v.findViewById(R.id.cmp_tbl_location_left);
        cmpTblAysLeft = v.findViewById(R.id.cmp_tbl_ays_left);
        cmpTblAybLeft = v.findViewById(R.id.cmp_tbl_ayb_left);
        cmpTbl401kLeft = v.findViewById(R.id.cmp_tbl_401k_left);
        cmpTblIsLeft = v.findViewById(R.id.cmp_tbl_is_left);
        cmpTblAiLeft = v.findViewById(R.id.cmp_tbl_ai_left);
        cmpTblTrLeft = v.findViewById(R.id.cmp_tbl_tr_left);
        cmpTblJsLeft = v.findViewById(R.id.cmp_tbl_js_left);

        cmpTblHeaderRight = v.findViewById(R.id.cmp_tbl_header_right);
        cmpTblTitleRight = v.findViewById(R.id.cmp_tbl_title_right);
        cmpTblCompanyRight = v.findViewById(R.id.cmp_tbl_company_right);
        cmpTblLocationRight = v.findViewById(R.id.cmp_tbl_location_right);
        cmpTblAysRight = v.findViewById(R.id.cmp_tbl_ays_right);
        cmpTblAybRight = v.findViewById(R.id.cmp_tbl_ayb_right);
        cmpTbl401kRight = v.findViewById(R.id.cmp_tbl_401k_right);
        cmpTblIsRight = v.findViewById(R.id.cmp_tbl_is_right);
        cmpTblAiRight = v.findViewById(R.id.cmp_tbl_ai_right);
        cmpTblTrRight = v.findViewById(R.id.cmp_tbl_tr_right);
        cmpTblJsRight = v.findViewById(R.id.cmp_tbl_js_right);

        return  v;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        jobViewModel = new ViewModelProvider(this).get(JobViewModel.class);

        CompareTwoJobsFragmentArgs args = CompareTwoJobsFragmentArgs.fromBundle(getArguments());
        jobIDLeft = args.getJobIdLeft();
        jobIDRight = args.getJobIdRight();
        sourceFragment = args.getSourceFragment();

        if(jobIDLeft != null && jobIDRight != null && sourceFragment != null) {
            // TODO
            if(sourceFragment.equals("jobOfferFragment")) {
                //TODO use viewmodel
                cmpTblHeaderLeft.setText("Current Job");
                cmpTblHeaderRight.setText("Last Saved Job Offer");

                cmpTblTitleLeft.setText(String.valueOf(jobIDLeft));
                cmpTblTitleRight.setText(String.valueOf(jobIDRight));

            }
            else {
                //TODO
            }
        }
    }
}