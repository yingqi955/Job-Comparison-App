package edu.gatech.seclass.jobcompare6300;

//copy and paste from A4

import androidx.fragment.app.testing.FragmentScenario;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class MainMenuFragmentTest {
//    private MainMenuFragment menuFragment;
//    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    @Test
    public void test(){
        FragmentScenario<MainMenuFragment> scenario = FragmentScenario.launchInContainer(MainMenuFragment.class);




    }
}
