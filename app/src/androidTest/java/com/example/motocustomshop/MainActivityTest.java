package com.example.motocustomshop;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testEmptyNameShowsError() {
        // Leave name empty and click button
        onView(withId(R.id.btnPesanSekarang)).perform(click());

        // Check if error is shown on etNama
        onView(withId(R.id.etNama)).check(matches(hasErrorText("Nama harus diisi!")));
    }

    @Test
    public void testValidInputStartsResultActivity() {
        String testName = "John Doe";
        String selectedMotor = "Custom Cafe Racer";

        // Type name
        onView(withId(R.id.etNama)).perform(typeText(testName), closeSoftKeyboard());

        // Select motor from spinner
        onView(withId(R.id.spinnerMotor)).perform(click());
        // Perbaiki pencarian item di Spinner (biasanya string langsung jika pakai entries)
        onData(allOf(is(instanceOf(String.class)), is(selectedMotor))).perform(click());

        // Click button
        onView(withId(R.id.btnPesanSekarang)).perform(click());

        // Check if ResultActivity is displayed (checking for resultMotor text)
        onView(withId(R.id.resultMotor)).check(matches(isDisplayed()));
        onView(withId(R.id.resultMotor)).check(matches(withText("Unit: " + selectedMotor)));
    }
}
