package com.example.motocustomshop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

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

@RunWith(RobolectricTestRunner.class)
public class DetailActivityUnitTest {

    @Test
    public void testDisplayCafeRacer_ShowsCorrectPriceAndDesc() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Cafe Racer");

        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class, intent)) {
            controller.setup();
            DetailActivity activity = controller.get();

            TextView txtTitle = activity.findViewById(R.id.txtTitle);
            TextView txtPrice = activity.findViewById(R.id.txtPrice);
            TextView txtDesc = activity.findViewById(R.id.txtDescription);

            assertEquals("Custom Cafe Racer", txtTitle.getText().toString());
            assertTrue("Price should be 45jt", txtPrice.getText().toString().contains("45.000.000"));
            assertTrue("Desc should mention setang jepit", txtDesc.getText().toString().contains("setang jepit"));
        }
    }

    @Test
    public void testDisplayBobber_ShowsCorrectPriceAndDesc() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Bobber");

        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class, intent)) {
            controller.setup();
            DetailActivity activity = controller.get();

            TextView txtPrice = activity.findViewById(R.id.txtPrice);
            TextView txtDesc = activity.findViewById(R.id.txtDescription);

            assertTrue("Price should be 55jt", txtPrice.getText().toString().contains("55.000.000"));
            assertTrue("Desc should mention membuang apa yang tidak perlu", txtDesc.getText().toString().contains("membuang apa yang tidak perlu"));
        }
    }

    @Test
    public void testDisplayScrambler_ShowsCorrectPriceAndDesc() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Scrambler");

        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class, intent)) {
            controller.setup();
            DetailActivity activity = controller.get();

            TextView txtPrice = activity.findViewById(R.id.txtPrice);
            assertTrue(txtPrice.getText().toString().contains("40.000.000"));
        }
    }

    @Test
    public void testBackButton_FinishesActivity() {
        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class)) {
            controller.setup();
            DetailActivity activity = controller.get();

            View btnBack = activity.findViewById(R.id.btnBack);
            btnBack.performClick();

            assertTrue("Activity should be finishing", activity.isFinishing());
        }
    }

    @Test
    public void testDisplayChopper_ShowsCorrectPriceAndDesc() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Chopper");

        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class, intent)) {
            controller.setup();
            DetailActivity activity = controller.get();

            TextView txtPrice = activity.findViewById(R.id.txtPrice);
            TextView txtDesc = activity.findViewById(R.id.txtDescription);

            assertTrue("Price should be 50jt", txtPrice.getText().toString().contains("50.000.000"));
            assertTrue("Desc should mention garpu depan", txtDesc.getText().toString().contains("garpu depan"));
        }
    }

    @Test
    public void testDisplayMoped_ShowsCorrectPriceAndDesc() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Moped");

        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class, intent)) {
            controller.setup();
            DetailActivity activity = controller.get();

            TextView txtPrice = activity.findViewById(R.id.txtPrice);
            TextView txtDesc = activity.findViewById(R.id.txtDescription);

            assertTrue("Price should be 25jt", txtPrice.getText().toString().contains("25.000.000"));
            assertTrue("Desc should mention Street Cub", txtDesc.getText().toString().contains("Street Cub"));
        }
    }

    @Test
    public void testNullIntentData_DoesNotCrash() {
        // Test with no extras
        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class)) {
            controller.setup();
            DetailActivity activity = controller.get();
            
            TextView txtTitle = activity.findViewById(R.id.txtTitle);
            // Should be empty or default if no data passed
            assertNotNull(txtTitle);
        }
    }

    /**
     * NOTE: This test is expected to FAIL if R.id.btnLihatDetail or R.id.fragment_container 
     * are missing from activity_detail.xml.
     */
    @Test
    public void testLihatDetailButton_LoadsSuccesFragmentAndHidesUI() {
        Intent intent = new Intent();
        intent.putExtra("NAMA_MOTOR", "Custom Moped");

        try (ActivityController<DetailActivity> controller = Robolectric.buildActivity(DetailActivity.class, intent)) {
            controller.setup();
            DetailActivity activity = controller.get();

            Button btnLihatDetail = activity.findViewById(R.id.btnLihatDetail);
            View cardHeader = activity.findViewById(R.id.cardHeader);
            Button btnBack = activity.findViewById(R.id.btnBack);
            
            assertNotNull("Button btnLihatDetail must exist in XML", btnLihatDetail);
            
            btnLihatDetail.performClick();

            // 1. Verify that SuccesFragmen is attached
            Fragment fragment = activity.getSupportFragmentManager().findFragmentById(R.id.fragment_container);
            assertTrue("SuccesFragmen should be displayed", fragment instanceof SuccesFragmen);

            // 2. Verify visibility of UI elements after click
            assertEquals("Button Lihat Detail should be GONE", View.GONE, btnLihatDetail.getVisibility());
            assertEquals("Button Back should be GONE", View.GONE, btnBack.getVisibility());
            if (cardHeader != null) {
                assertEquals("Card Header should be GONE", View.GONE, cardHeader.getVisibility());
            }
        }
    }
}
