package com.example.motocustomshop;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    TextView txtTitle, txtPrice, txtDesc;
    Button btnBack, btnLihatDetail;
    androidx.cardview.widget.CardView cardHeader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);


        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView txtTitle = findViewById(R.id.txtTitle);
        TextView txtPrice = findViewById(R.id.txtPrice);
        TextView txtDesc = findViewById(R.id.txtDescription);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnLihatDetail = findViewById(R.id.btnLihatDetail);
        CardView cardHeader = findViewById(R.id.cardHeader);

        // 2. Tangkap data dari Intent
        String namaMotor = getIntent().getStringExtra("NAMA_MOTOR");
        int idGambarMotor = getIntent().getIntExtra("GAMBAR_MOTOR", 0);


        txtTitle.setText(namaMotor);
        if (idGambarMotor != 0) {
            imgDetail.setImageResource(idGambarMotor);
        }

        // 4. Logika Harga
        if (namaMotor != null) {
            if (namaMotor.contains("Custom Cafe Racer")) {
                txtPrice.setText("Rp 45.000.000");
            } else if (namaMotor.contains("Custom Bobber")) {
                txtPrice.setText("Rp 55.000.000");
            } else if (namaMotor.contains("Custom Chopper")) {
                txtPrice.setText("Rp 50.000.000");
            } else if (namaMotor.contains("Custom Scrambler")) {
                txtPrice.setText("Rp 40.000.000");
            } else if (namaMotor.contains("Custom Moped")) {
                txtPrice.setText("Rp 25.000.000");
            }
        }


        String kontenDetail = "";
        if (namaMotor != null) {
            if (namaMotor.equalsIgnoreCase("Custom Cafe Racer")) {
                kontenDetail = "Motor ini didesain untuk kecepatan dan pengendalian jarak pendek. Ciri khas utamanya adalah setang jepit (clip-on) yang rendah, tangki bensin yang memanjang, dan jok tunggal dengan \"buntut tawon\" di belakangnya.\n" +
                        "\n" +
                        "Karakter: Ergonomi membungkuk, agresif, dan bernuansa balap klasik Inggris tahun 60-an.\n" +
                        "\n" +
                        "Cocok untuk: Penggemar kecepatan dan tampilan sporty retro.";
            } else if (namaMotor.equalsIgnoreCase("Custom Bobber")) {
                kontenDetail = "Bobber berfokus pada prinsip \"membuang apa yang tidak perlu\". Biasanya sepatbor depan dilepas, dan sepatbor belakang dipotong pendek (bobbed). Ban yang digunakan cenderung berprofil tebal (ban donat).\n" +
                        "\n" +
                        "Karakter: Minimalis, padat, dan terlihat \"kekar\". Posisi berkendara cenderung santai namun tetap gagah.\n" +
                        "\n" +
                        "Cocok untuk: Kamu yang suka tampilan simpel, bersih, dan berwibawa.";
            } else if (namaMotor.equalsIgnoreCase("Custom Chopper")) {
                kontenDetail = "IIni adalah kasta tertinggi dalam hal modifikasi ekstrem. Ciri utamanya adalah garpu depan (fork) yang sangat panjang dan sudut kemiringan yang landai. Setangnya seringkali tinggi (ape hangers) dan sasisnya dimodifikasi total.\n" +
                        "\n" +
                        "Karakter: Sangat mencolok, posisi duduk sangat rendah, dan sasis yang panjang.\n" +
                        "\n" +
                        "Cocok untuk: Menjadi pusat perhatian di jalan raya.";
            } else if (namaMotor.equalsIgnoreCase("Custom Scrambler")) {
                kontenDetail = "Scrambler adalah motor jalan raya yang dimodifikasi agar bisa melibas medan semi off-road. Cirinya adalah knalpot yang letaknya tinggi di samping, stang lebar, dan ban berpola kotak-kotak (dual purpose).\n" +
                        "\n" +
                        "Karakter: Tangguh, serbaguna, dan siap diajak berpetualang ke mana saja (aspal maupun tanah).\n" +
                        "\n" +
                        "Cocok untuk: Jiwa petualang yang suka tantangan di berbagai medan.";
            } else if (namaMotor.equalsIgnoreCase("Custom Moped")) {
                kontenDetail = "Aslinya adalah motor kecil dengan pedal atau mesin berkapasitas rendah. Dalam dunia custom, moped sering dimodifikasi dengan gaya Street Cub yang ramping tanpa bodi plastik, namun tetap mempertahankan kemudahan penggunaan sehari-hari.\n" +
                        "\n" +
                        "Karakter: Ringan, lincah, irit, namun tetap terlihat gaya dengan sentuhan custom pada kaki-kaki.\n" +
                        "\n" +
                        "Cocok untuk: Penggunaan harian di perkotaan yang padat.";

            }
        }


        txtDesc.setText(kontenDetail);


        btnBack.setOnClickListener(v -> finish());


        btnLihatDetail.setOnClickListener(v -> {

            SuccesFragmen succesFragmen = new SuccesFragmen();

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, succesFragmen)
                    .addToBackStack(null)
                    .commit();


            if (cardHeader != null) cardHeader.setVisibility(View.GONE);
            btnLihatDetail.setVisibility(View.GONE);
            btnBack.setVisibility(View.GONE);
        });
    }
}
