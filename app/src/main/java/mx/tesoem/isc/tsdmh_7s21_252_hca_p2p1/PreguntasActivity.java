package mx.tesoem.isc.tsdmh_7s21_252_hca_p2p1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PreguntasActivity extends AppCompatActivity {
    RadioButton p1r1, p2r1, p3r1, p4r1, p5r1, p6r1, p7r1, p8r1,  // Questions 1-8
            p9r1, p10r1, p11r1, p12r1, p13r1, p14r1, p15r1, p16r1, p17r1, p18r1, p19r1, p20r1; // Questions 9-20
    Button btnFinalizar;
    int puntaje = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

                // Initialize RadioButtons for questions 1-20
                p1r1 = findViewById(R.id.p1_radioButton1);
                p2r1 = findViewById(R.id.p2_radioButton1);
                p3r1 = findViewById(R.id.p3_radioButton1);
                p4r1 = findViewById(R.id.p4_radioButton1);
                p5r1 = findViewById(R.id.p5_radioButton1);
                p6r1 = findViewById(R.id.p6_radioButton1);
                p7r1 = findViewById(R.id.p7_radioButton1);
                p8r1 = findViewById(R.id.p8_radioButton1);

                p9r1 = findViewById(R.id.p9_radioButton1);
                p10r1 = findViewById(R.id.p10_radioButton1);
                p11r1 = findViewById(R.id.p11_radioButton1);
                p12r1 = findViewById(R.id.p12_radioButton1);
                p13r1 = findViewById(R.id.p13_radioButton1);
                p14r1 = findViewById(R.id.p14_radioButton1);
                p15r1 = findViewById(R.id.p15_radioButton1);
                p16r1 = findViewById(R.id.p16_radioButton1);
                p17r1 = findViewById(R.id.p17_radioButton1);
                p18r1 = findViewById(R.id.p18_radioButton1);
                p19r1 = findViewById(R.id.p19_radioButton1);
                p20r1 = findViewById(R.id.p20_radioButton1);

                btnFinalizar = findViewById(R.id.btn_finalizar); // Make sure this button is in your layout

                // Set OnClickListeners for the correct answers (questions 1-8)
                p1r1.setOnClickListener(v -> darPunto());
                p2r1.setOnClickListener(v -> darPunto());
                p3r1.setOnClickListener(v -> darPunto());
                p4r1.setOnClickListener(v -> darPunto());
                p5r1.setOnClickListener(v -> darPunto());
                p6r1.setOnClickListener(v -> darPunto());
                p7r1.setOnClickListener(v -> darPunto());
                p8r1.setOnClickListener(v -> darPunto());

                // Set OnClickListeners for the correct answers (questions 9-20)
                p9r1.setOnClickListener(v -> darPunto());
                p10r1.setOnClickListener(v -> darPunto());
                p11r1.setOnClickListener(v -> darPunto());
                p12r1.setOnClickListener(v -> darPunto());
                p13r1.setOnClickListener(v -> darPunto());
                p14r1.setOnClickListener(v -> darPunto());
                p15r1.setOnClickListener(v -> darPunto());
                p16r1.setOnClickListener(v -> darPunto());
                p17r1.setOnClickListener(v -> darPunto());
                p18r1.setOnClickListener(v -> darPunto());
                p19r1.setOnClickListener(v -> darPunto());
                p20r1.setOnClickListener(v -> darPunto());

                btnFinalizar.setOnClickListener(v -> mostrarPuntajeFinal());
            }

            //Method to give points
            private void darPunto() {
                puntaje++;
            }

            // Method to display the final score
            public void mostrarPuntajeFinal() {
                Toast.makeText(this, "Puntaje Final: " + puntaje, Toast.LENGTH_LONG).show();

            }
        }