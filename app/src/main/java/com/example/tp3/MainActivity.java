package com.example.tp3.vue;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tp3.R;
import com.example.tp3.controleur.Controle;

public class MainActivity extends AppCompatActivity {

    private EditText et_poids;
    private EditText et_taille;
    private EditText et_age;
    private RadioButton rb_homme;
    private ImageView iv_profil;
    private TextView lblIMG;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
    }

    private void init() {
        et_poids = findViewById(R.id.etpoid);
        et_taille = findViewById(R.id.ettaille);
        et_age = findViewById(R.id.etage);
        rb_homme = findViewById(R.id.rbhome);
        iv_profil = findViewById(R.id.iv_profil);
        lblIMG = findViewById(R.id.lblIMG);

        ecoutCalc();
    }

    private void ecoutCalc() {
        findViewById(R.id.bt_calc).setOnClickListener(v -> {

            String poidsStr = et_poids.getText().toString().trim();
            String tailleStr = et_taille.getText().toString().trim();
            String ageStr = et_age.getText().toString().trim();

            if (poidsStr.isEmpty() || tailleStr.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(MainActivity.this, "Entrer les données correctes", Toast.LENGTH_SHORT).show();
                return;
            }

            int poids = Integer.parseInt(poidsStr);
            int taille = Integer.parseInt(tailleStr);
            int age = Integer.parseInt(ageStr);

            if (poids == 0 || taille == 0 || age == 0) {
                Toast.makeText(MainActivity.this, "Entrer les données correctes", Toast.LENGTH_SHORT).show();
                return;
            }

            Controle ctr = Controle.getInstance();
            int sx = rb_homme.isChecked() ? 1 : 0;

            ctr.creer_profil(poids, taille, age, sx);

            String str = ctr.getMessage() + " " + String.format("%.2f", ctr.getIMG());

            if (ctr.getMessage().equals("Normale")) {
                iv_profil.setImageResource(R.mipmap.ic_launcher);
                lblIMG.setTextColor(Color.GREEN);
            } else if (ctr.getMessage().equals("Trop migre")) {
                iv_profil.setImageResource(R.mipmap.ic_launcher);
                lblIMG.setTextColor(Color.rgb(222, 169, 13));
            } else {
                iv_profil.setImageResource(R.mipmap.ic_launcher);
                lblIMG.setTextColor(Color.RED);
            }

            Toast.makeText(MainActivity.this, str, Toast.LENGTH_LONG).show();
            lblIMG.setText(str);
        });
    }
}