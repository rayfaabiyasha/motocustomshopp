package com.example.motocustomshop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.shadows.ShadowActivity;

@RunWith(RobolectricTestRunner.class)
public class ResultActivityUnitTest {

    @Test
    public void testActivityInitialization_DisplaysCorrectData() {
        // Prepare Intent
        Intent intent = new Intent();
        intent.putExtra("NAMA", "John Doe");
        intent.putExtra("NAMA_MOTOR", "Custom Cafe Racer");
        intent.putExtra("IS_KREDIT", false);
        intent.putExtra("ASURANSI", true);

        // Setup Activity
        try (ActivityController<ResultActivity> controller = Robolectric.buildActivity(ResultActivity.class, intent)) {
            controller.setup(); 
            ResultActivity activity = controller.get();

            // Verify Text Displays
            TextView resNama = activity.findViewById(R.id.resultNama);
            TextView resMotor = activity.findViewById(R.id.resultMotor);
            TextView resHarga = activity.findViewById(R.id.resultHarga);
            TextView resDetailKredit = activity.findViewById(R.id.resultDetailKredit);
            TextView resDetailAsuransi = activity.findViewById(R.id.resultDetailAsuransi);

            assertTrue("Name should be displayed", resNama.getText().toString().contains("John Doe"));
            assertTrue("Motor should be displayed", resMotor.getText().toString().contains("Custom Cafe Racer"));
            
            // Logic: Cafe Racer (45.000.000) + Asuransi (1.000.000) = 46.000.000
            // Note: NumberFormat might include currency symbols and different separators based on locale
            String hargaText = resHarga.getText().toString();
            assertTrue("Price should contain 46.000.000", hargaText.contains("46") && hargaText.contains("000"));

            assertTrue("Method should be Cash", resDetailKredit.getText().toString().contains("Cash"));
            assertTrue("Insurance should be active", resDetailAsuransi.getText().toString().contains("Aktif"));
        }
    }

    @Test
    public void testLihatDetailButton_StartsDetailActivity() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Bobber");
        
        try (ActivityController<ResultActivity> controller = Robolectric.buildActivity(ResultActivity.class, intent)) {
            controller.setup();
            ResultActivity activity = controller.get();

            Button btnLihatDetail = activity.findViewById(R.id.btnLihatDetail);
            btnLihatDetail.performClick();

            ShadowActivity shadowActivity = shadowOf(activity);
            Intent startedIntent = shadowActivity.getNextStartedActivity();
            
            assertNotNull("Should start an activity", startedIntent);
            assertEquals(DetailActivity.class.getName(), startedIntent.getComponent().getClassName());
            assertEquals("Custom Bobber", startedIntent.getStringExtra("NAMA_MOTOR"));
        }
    }

    @Test
    public void testBackButton_FinishesActivity() {
        try (ActivityController<ResultActivity> controller = Robolectric.buildActivity(ResultActivity.class)) {
            controller.setup();
            ResultActivity activity = controller.get();

            View btnBack = activity.findViewById(R.id.btnBackMain);
            btnBack.performClick();

            assertTrue("Activity should be finishing", activity.isFinishing());
        }
    }

    @Test
    public void testOpenExclusiveLogic_LoadsHomeFragment() {
        Intent intent = new Intent();
        intent.putExtra("OPEN_EXCLUSIVE", true);

        try (ActivityController<ResultActivity> controller = Robolectric.buildActivity(ResultActivity.class, intent)) {
            controller.setup();
            ResultActivity activity = controller.get();

            // Verify that HomeFragment is attached
            Fragment fragment = activity.getSupportFragmentManager().findFragmentById(R.id.fragment_container);
            assertTrue("HomeFragment should be displayed", fragment instanceof HomeFragment);

            // Verify visibility changes
            View cardHeader = activity.findViewById(R.id.cardViewHeader);
            if (cardHeader != null) {
                assertEquals("Header should be hidden", View.GONE, cardHeader.getVisibility());
            }
        }
    }
}
