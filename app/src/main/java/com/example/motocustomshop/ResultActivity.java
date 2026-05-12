package com.example.motocustomshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {


    TextView resNama, resMotor, resHarga, resDetailKredit, resDetailAsuransi;
    Button btnLihatDetail, btnBack;
    View cardHeader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resNama = findViewById(R.id.resultNama);
        resMotor = findViewById(R.id.resultMotor);
        resHarga = findViewById(R.id.resultHarga);
        resDetailKredit = findViewById(R.id.resultDetailKredit);
        resDetailAsuransi = findViewById(R.id.resultDetailAsuransi);
        btnLihatDetail = findViewById(R.id.btnLihatDetail); // ID sesuai XML terbarumu
        btnBack = findViewById(R.id.btnBackMain);
        cardHeader = findViewById(R.id.cardViewHeader);


        String nama = getIntent().getStringExtra("NAMA");
        String motor = getIntent().getStringExtra("NAMA_MOTOR");
        boolean isKredit = getIntent().getBooleanExtra("IS_KREDIT", false);
        boolean pakeAsuransi = getIntent().getBooleanExtra("ASURANSI", false);


        long hargaBase = MotorHelper.getMotorPrice(motor);


        long biayaAsuransi = 0;
        if (pakeAsuransi) {
            biayaAsuransi = 1000000;
            hargaBase += biayaAsuransi;
            resDetailAsuransi.setText("Proteksi: Asuransi All Risk Aktif");
        } else {
            resDetailAsuransi.setText("Proteksi: Tanpa Asuransi");
        }


        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));


        resNama.setText("Customer: " + (nama != null ? nama : "-"));
        resMotor.setText("Unit: " + (motor != null ? motor : "-"));
        resHarga.setText("Total Tagihan: " + nf.format(hargaBase));


        if (isKredit) {
            long cicilan = (long) ((hargaBase * 1.1) / 12);
            resDetailKredit.setText("Metode: Kredit (12 Bulan)\nCicilan: " + nf.format(cicilan) + "/bulan");
        } else {
            resDetailKredit.setText("Metode: Cash / Tunai");
        }


        btnLihatDetail.setOnClickListener(v -> {

            String namaMotor = getIntent().getStringExtra("NAMA_MOTOR");


            Intent intentKeDetail = new Intent(ResultActivity.this, DetailActivity.class);


            intentKeDetail.putExtra("NAMA_MOTOR", namaMotor);
            intentKeDetail.putExtra("HARGA_MOTOR", resHarga.getText().toString());
            intentKeDetail.putExtra("GAMBAR_MOTOR", MotorHelper.getMotorImageId(namaMotor));

            startActivity(intentKeDetail);
        });


        boolean langsungBukaExclusive = getIntent().getBooleanExtra("OPEN_EXCLUSIVE", false);

        if (langsungBukaExclusive) {

            HomeFragment homeFragment = new HomeFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, homeFragment)
                    .commit();


            if (btnLihatDetail != null) {
                btnLihatDetail.setVisibility(View.GONE);
            }

            if (cardHeader != null) {
                cardHeader.setVisibility(View.GONE);



            }
        }
        }
    }
