package com.example.motocustomshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // DEKLARASI: Wajib ada agar tidak Force Close
    EditText etNama;
    Spinner spinnerMotor;
    RadioGroup rgPembayaran;
    RadioButton rbCredit;
    CheckBox cbAsuransi;
    Button btnPesan, btnExplore;;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etNama = findViewById(R.id.etNama);
        spinnerMotor = findViewById(R.id.spinnerMotor);
        rgPembayaran = findViewById(R.id.rgPembayaran);
        rbCredit = findViewById(R.id.rbCredit);
        cbAsuransi = findViewById(R.id.cbAsuransi);
        btnPesan = findViewById(R.id.btnPesanSekarang);
        btnExplore = findViewById(R.id.btnExplore);

        btnExplore.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);


            intent.putExtra("OPEN_EXCLUSIVE", true);

            startActivity(intent);
        });

        btnPesan.setOnClickListener(v -> {
            String nama = etNama.getText().toString();


            if (nama.isEmpty()) {
                etNama.setError("Nama harus diisi!");
                return;
            }

            String motor = spinnerMotor.getSelectedItem().toString();
            boolean isKredit = rbCredit.isChecked();
            boolean pakeAsuransi = cbAsuransi.isChecked();

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("NAMA", nama);
            intent.putExtra("NAMA_MOTOR", motor);
            intent.putExtra("IS_KREDIT", isKredit);
            intent.putExtra("ASURANSI", pakeAsuransi);
            startActivity(intent);
        });
    }
}