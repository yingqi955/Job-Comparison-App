package edu.gatech.seclass.jobcompare6300;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import android.view.View;
import android.widget.EditText;
import static org.junit.Assert.*;
import android.widget.Button;


@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class JobOfferFragmentTest {
    public static class FragmentTestActivity extends androidx.fragment.app.FragmentActivity {}


    @Before
    public void setUp(){}
    JobOfferFragmentTest.FragmentTestActivity activity = Robolectric.buildActivity(JobOfferFragmentTest.FragmentTestActivity.class).create().start().resume().get();
    JobOfferFragment fragment = new JobOfferFragment();

    @Test
    public void test_title_nonEmpty(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_title_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Company1");
        add.performClick();

        assertNull("Title is required", textView.getError());
    }
    @Test
    public void test_title_empty(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_title_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("");
        add.performClick();

        assertEquals("Title is required", textView.getError());
    }

    //col index
    @Test
    public void col_index_correctInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_col_index_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("50");
        add.performClick();

        assertNull("", textView.getError());
    }

    @Test
    public void col_index_negativeInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_col_index_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-5");
        add.performClick();

        assertEquals("Cost of living index must be a positive integer (>= 1)", textView.getError());
    }
    @Test
    public void col_index_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_col_index_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Hello");
        add.performClick();

        assertEquals("Cost of living index must be a number", textView.getError().toString());

    }


//yearly salary test
    @Test
    public void yearly_salary_correctInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_yearly_salary_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("100000");
        add.performClick();

        assertNull("", textView.getError());

    }

    @Test
    public void yearly_salary_negativeInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_yearly_salary_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-50000");
        add.performClick();

        assertEquals("Yearly salary must be greater than 0", textView.getError());
//
    }
    @Test
    public void yearly_salary_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_yearly_salary_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Weezer");
        add.performClick();

        assertEquals("Yearly salary must be a number", textView.getError().toString());

    }

    //yearly bonus tests
    @Test
    public void yearly_bonus_correctInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_yearly_bonus_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("1000");
        add.performClick();

        assertNull("", textView.getError());

    }
    @Test
    public void yearly_bonus_negativeInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_yearly_bonus_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-5000");
        add.performClick();

        assertEquals("Yearly bonus must be greater than or equal to 0", textView.getError());

    }
    @Test
    public void yearly_bonus_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_yearly_bonus_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Queen");
        add.performClick();

        assertEquals("Yearly bonus must be a number", textView.getError().toString());

    }

    //match401k tests
    @Test
    public void match401k_correctInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_401kmatch_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("2");
        add.performClick();

        assertNull("", textView.getError());

    }
    @Test
    public void match401k_negativeInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_401kmatch_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-5");
        add.performClick();

        assertEquals("401K match must be between 0 and 6", textView.getError());

    }
    @Test
    public void match401k_largeInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_401kmatch_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("7");
        add.performClick();

        assertEquals("401K match must be between 0 and 6", textView.getError());

    }

    @Test
    public void match401k_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_401kmatch_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Abba");
        add.performClick();

        assertEquals("401K match must be a number", textView.getError().toString());

    }

    //internet stipend tests
    @Test
    public void internetStipend_correctInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_internet_stipend_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("100");
        add.performClick();

        assertNull("", textView.getError());

    }
    @Test
    public void internetStipend_negativeInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_internet_stipend_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-300");
        add.performClick();

        assertEquals("Internet stipend must be between 0 and 360", textView.getError());

    }
    @Test
    public void internetStipend_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_internet_stipend_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Ace of Base");
        add.performClick();

        assertEquals("Internet stipend must be a number", textView.getError().toString());

    }
    @Test
    public void internetStipend_outOfRange(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_internet_stipend_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("365");
        add.performClick();

        assertEquals("Internet stipend must be between 0 and 360", textView.getError().toString());

    }
    //Accident insurance tests
    @Test
    public void accidentInsurance_correctInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_accident_insurance_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("10000");
        add.performClick();

        assertNull("", textView.getError());

    }
    @Test
    public void accidentInsurance_negativeInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_accident_insurance_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-30000");
        add.performClick();

        assertEquals("Accident insurance must be between 0 and 50000", textView.getError());

    }
    @Test
    public void accidentInsurance_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_accident_insurance_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Pink Floyd");
        add.performClick();

        assertEquals("Accident insurance must be a number", textView.getError().toString());

    }
    @Test
    public void accidentInsurance_outOfRange(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_accident_insurance_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("60000");
        add.performClick();

        assertEquals("Accident insurance must be between 0 and 50000", textView.getError().toString());

    }

//tuition reimbursement tests
@Test
public void tuitionReimbursement_correctInput(){
    fillValidFields();
    EditText textView = fragment.getView().findViewById(R.id.jo_tuition_reimbursement_edittext);
    Button add = fragment.getView().findViewById(R.id.jo_add_button);

    textView.setText("10000");
    add.performClick();

    assertNull("", textView.getError());

}
    @Test
    public void tuitionReimbursement_negativeInput(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_tuition_reimbursement_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("-20000");
        add.performClick();

        assertEquals("Tuition reimbursement must be between 0 and 12000", textView.getError());

    }
    @Test
    public void tuitionReimbursement_nanInput(){

        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_tuition_reimbursement_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("Pink Floyd");
        add.performClick();

        assertEquals("Tuition reimbursement must be a number", textView.getError().toString());

    }
    @Test
    public void tuitionReimbursement_outOfRange(){
        fillValidFields();
        EditText textView = fragment.getView().findViewById(R.id.jo_tuition_reimbursement_edittext);
        Button add = fragment.getView().findViewById(R.id.jo_add_button);

        textView.setText("12500");
        add.performClick();

        assertEquals("Tuition reimbursement must be between 0 and 12000", textView.getError().toString());

    }

    //this is to automatically fill all the fields with valid inputs, so the test can run on
    // the field desired (and not return an error early). The field being tested will be replaced
    private void fillValidFields(){
        fragment = new JobOfferFragment();
        activity.getSupportFragmentManager().beginTransaction().add(fragment, null).commitNow();

        View view = fragment.getView();
        assertNotNull("fragment is null", view);

        //need to force layout so the variables remain set
        view.measure(
                View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(1920, View.MeasureSpec.AT_MOST)
        );
        view.layout(0,0,1080, 1920);
//        fragment.getView().findViewById(R.id.jo_add_button).setText("Software Engineer");
        EditText title = view.findViewById(R.id.jo_title_edittext);
        title.setText("Software Engineer");
        EditText company = view.findViewById(R.id.jo_company_edittext);
        company.setText("Bank");
        EditText city = view.findViewById(R.id.jo_city_edittext);
        city.setText("Atlanta");
        EditText state = view.findViewById(R.id.jo_state_edittext);
        state.setText("Georgia");
        EditText col_index = view.findViewById(R.id.jo_col_index_edittext);
        col_index.setText("125");
        EditText yearly_salary = view.findViewById(R.id.jo_yearly_salary_edittext);
        yearly_salary.setText("125000");
        EditText yearly_bonus = view.findViewById(R.id.jo_yearly_bonus_edittext);
        yearly_bonus.setText("10000");
        EditText match_401k = view.findViewById(R.id.jo_401kmatch_edittext);
        match_401k.setText("5");
        EditText internet_stipend = view.findViewById(R.id.jo_internet_stipend_edittext);
        internet_stipend.setText("100");
        EditText accident_insurance = view.findViewById(R.id.jo_accident_insurance_edittext);
        accident_insurance.setText("500");
        EditText tuition_reimbursement = view.findViewById(R.id.jo_tuition_reimbursement_edittext);
        tuition_reimbursement.setText("400");



    }
//    private void fillFieldsClickButton(String input, int field_id){
//        fillValidFields();
//        EditText textView = fragment.getView().findViewById(field_id);
//        Button add = fragment.getView().findViewById(R.id.jo_add_button);
//        textView.setText(input);
//        add.performClick();
//    }
}
