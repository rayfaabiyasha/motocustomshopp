package com.example.motocustomshop;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ResultActivityTest {

    @Test
    public void testDisplayDataFromIntent() {
        // Create Intent with data
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, ResultActivity.class);
        intent.putExtra("NAMA", "Budi");
        intent.putExtra("NAMA_MOTOR", "Custom Bobber");
        intent.putExtra("IS_KREDIT", true);
        intent.putExtra("ASURANSI", true);

        // Launch Activity with specific Intent
        try (var scenario = androidx.test.core.app.ActivityScenario.launch(intent)) {
            // Check Name
            onView(withId(R.id.resultNama)).check(matches(withText(containsString("Budi"))));

            // Check Motor
            onView(withId(R.id.resultMotor)).check(matches(withText(containsString("Custom Bobber"))));

            // Check Credit Detail
            onView(withId(R.id.resultDetailKredit)).check(matches(isDisplayed()));
            onView(withId(R.id.resultDetailKredit)).check(matches(withText(containsString("Kredit"))));

            // Check Price (Bobber 55jt + Asuransi 1jt = 56jt)
            onView(withId(R.id.resultHarga)).check(matches(withText(containsString("56.000.000"))));
        }
    }

    @Test
    public void testDisplayData_CashNoInsurance() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, ResultActivity.class);
        intent.putExtra("NAMA", "Alvin");
        intent.putExtra("NAMA_MOTOR", "Custom Cafe Racer");
        intent.putExtra("IS_KREDIT", false);
        intent.putExtra("ASURANSI", false);

        try (var scenario = androidx.test.core.app.ActivityScenario.launch(intent)) {
            onView(withId(R.id.resultNama)).check(matches(withText(containsString("Alvin"))));
            onView(withId(R.id.resultMotor)).check(matches(withText(containsString("Custom Cafe Racer"))));
            
            // Check Price (Cafe Racer 45jt, no insurance)
            onView(withId(R.id.resultHarga)).check(matches(withText(containsString("45.000.000"))));
            
            // Check Cash text
            onView(withId(R.id.resultDetailKredit)).check(matches(withText(containsString("Cash / Tunai"))));
            
            // Insurance should be GONE
            onView(withId(R.id.resultDetailAsuransi)).check(matches(not(isDisplayed())));
        }
    }

    @Test
    public void testBackButton_FinishesActivity() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, ResultActivity.class);
        
        try (var scenario = androidx.test.core.app.ActivityScenario.launch(intent)) {
            onView(withId(R.id.btnBackMain)).perform(click());
            
            // Verify activity is finished
            assertTrue(scenario.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.DESTROYED));
        }
    }
}
