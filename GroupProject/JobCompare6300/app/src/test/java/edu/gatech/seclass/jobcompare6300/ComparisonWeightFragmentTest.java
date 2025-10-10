package edu.gatech.seclass.jobcompare6300;


import androidx.fragment.app.testing.FragmentScenario;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import android.widget.EditText;
import static org.junit.Assert.*;
import android.widget.Button;



@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class ComparisonWeightFragmentTest {

    //all weights must be 0-9 inclusive
    public static class FragmentTestActivity extends androidx.fragment.app.FragmentActivity {}

    @Test
    public void test_salaryWeight_int(){
        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        String input = "4";
        int min = 0;
        int max = 9;
        EditText textView = fragment.getView().findViewById(R.id.cw_salary_weight_edittext);
        textView.setText(input);
        try{
            int input_val = Integer.parseInt(textView.getText().toString());
            assertTrue("Input must be within range 0-9", input_val >= min && input_val <=max);

        }catch(NumberFormatException e){
            fail("Input must be an integer 0-9");
        }}


    @Test
    public void test_bonusWeight_int(){
        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        String input = "0";
        int min = 0;
        int max = 9;
        EditText textView = fragment.getView().findViewById(R.id.cw_bonus_weight_edittext);
        textView.setText(input);
        try{
            int input_val = Integer.parseInt(textView.getText().toString());
            assertTrue("Input must be within range 0-9", input_val >= min && input_val <=max);

        }catch(NumberFormatException e){
            fail("Input must be an integer 0-9");
        }}

    @Test
    public void test_match401kWeight_int(){
        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        String input = "9";
        int min = 0;
        int max = 9;
        EditText textView = fragment.getView().findViewById(R.id.cw_match401k_weight_edittext);
        textView.setText(input);
        try{
            int input_val = Integer.parseInt(textView.getText().toString());
            assertTrue("Input must be within range 0-9", input_val >= min && input_val <=max);

        }catch(NumberFormatException e){
            fail("Input must be an integer 0-9");
        }}

    @Test
    public void test_internetStipendWeight_int(){
        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        String input = "3";
        int min = 0;
        int max = 9;
        EditText textView = fragment.getView().findViewById(R.id.cw_internet_stipend_weight_edittext);
        textView.setText(input);
        try{
            int input_val = Integer.parseInt(textView.getText().toString());
            assertTrue("Input must be within range 0-9", input_val >= min && input_val <=max);

        }catch(NumberFormatException e){
            fail("Input must be an integer 0-9");
        }}

    @Test
    public void test_accidentInsuranceWeight_int(){
        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        String input = "7";
        int min = 0;
        int max = 9;
        EditText textView = fragment.getView().findViewById(R.id.cw_accident_insurance_weight_edittext);
        textView.setText(input);
        try{
            int input_val = Integer.parseInt(textView.getText().toString());
            assertTrue("Input must be within range 0-9", input_val >= min && input_val <=max);

        }catch(NumberFormatException e){
            fail("Input must be an integer 0-9");
        }}

    @Test
    public void test_tuitionReimbursement_int(){
        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        String input = "8";
        int min = 0;
        int max = 9;
        EditText textView = fragment.getView().findViewById(R.id.cw_tuition_reimbursement_weight_edittext);
        textView.setText(input);
        try{
            int input_val = Integer.parseInt(textView.getText().toString());
            assertTrue("Input must be within range 0-9", input_val >= min && input_val <=max);

        }catch(NumberFormatException e){
            fail("Input must be an integer 0-9");
        }}

    @Test
    public void test_salaryWeight_negative(){

        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        Button save = fragment.getView().findViewById(R.id.cw_save_button);

        String input = "-4";
        EditText textView = fragment.getView().findViewById(R.id.cw_salary_weight_edittext);
        textView.setText(input);

//        int input_val = Integer.parseInt(textView.getText().toString());
        save.performClick();

        assertEquals("Salary weight must be between 0 and 9", textView.getError().toString());


        }

    @Test
    public void test_salaryWeight_largeNumber(){

        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        Button save = fragment.getView().findViewById(R.id.cw_save_button);

        String input = "57";
        EditText textView = fragment.getView().findViewById(R.id.cw_salary_weight_edittext);
        textView.setText(input);

//        int input_val = Integer.parseInt(textView.getText().toString());
        save.performClick();

        assertEquals("Salary weight must be between 0 and 9", textView.getError().toString());


    }

    @Test
    public void test_salaryWeight_nonInteger(){

        FragmentTestActivity activity = Robolectric.buildActivity(FragmentTestActivity.class).create().start().resume().get();
        ComparisonWeightFragment fragment = new ComparisonWeightFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        EditText textView = fragment.getView().findViewById(R.id.cw_salary_weight_edittext);
        Button save = fragment.getView().findViewById(R.id.cw_save_button);

        String input = "Seven";
        textView.setText(input);

//        int input_val = Integer.parseInt(textView.getText().toString());
        save.performClick();
        CharSequence error = textView.getError();
        assertNotNull("Error is not set", error);
        assertEquals("Must be an integer 0-9", error.toString());


    }



}

