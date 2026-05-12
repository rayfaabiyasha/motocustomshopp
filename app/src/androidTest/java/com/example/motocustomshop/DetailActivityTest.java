package com.example.motocustomshop;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.containsString;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class DetailActivityTest {

    @Test
    public void testDisplayCafeRacer() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, DetailActivity.class);
        intent.putExtra("NAMA_MOTOR", "Custom Cafe Racer");
        // Using a placeholder image ID if necessary, or 0
        intent.putExtra("GAMBAR_MOTOR", 0);

        try (var scenario = androidx.test.core.app.ActivityScenario.launch(intent)) {
            // Check Title
            onView(withId(R.id.txtTitle)).check(matches(withText("Custom Cafe Racer")));

            // Check Price
            onView(withId(R.id.txtPrice)).check(matches(withText(containsString("45.000.000"))));

            // Check Description snippet
            onView(withId(R.id.txtDescription)).check(matches(withText(containsString("setang jepit"))));
        }
    }

    @Test
    public void testDisplayBobber() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, DetailActivity.class);
        intent.putExtra("NAMA_MOTOR", "Custom Bobber");
        intent.putExtra("GAMBAR_MOTOR", 0);

        try (var scenario = androidx.test.core.app.ActivityScenario.launch(intent)) {
            // Check Title
            onView(withId(R.id.txtTitle)).check(matches(withText("Custom Bobber")));

            // Check Price
            onView(withId(R.id.txtPrice)).check(matches(withText(containsString("55.000.000"))));

            // Check Description snippet
            onView(withId(R.id.txtDescription)).check(matches(withText(containsString("membuang apa yang tidak perlu"))));
        }
    }

    @Test
    public void testBackButtonFinishesActivity() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, DetailActivity.class);
        
        try (var scenario = androidx.test.core.app.ActivityScenario.launch(intent)) {
            onView(withId(R.id.btnBack)).perform(click());
            
            // Verify activity is finished
            assertTrue(scenario.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.DESTROYED));
        }
    }
}
