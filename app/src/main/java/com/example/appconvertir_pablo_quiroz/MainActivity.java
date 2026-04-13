package com.example.appconvertir_pablo_quiroz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText numeroText = findViewById(R.id.et_numero_entrada);
        EditText baseText = findViewById(R.id.et_base_entrada);
        Button convertirBoton = findViewById(R.id.btn_convertir);
        TextView resultado = findViewById(R.id.tv_resultado_decimal);

        convertirBoton.setOnClickListener(v -> {
            String numStr = numeroText.getText().toString().trim();
            String baseStr = baseText.getText().toString().trim();

            if (numStr.isEmpty() || baseStr.isEmpty()) {
                resultado.setText("Error: Los campos no pueden estar vacíos");
                return;
            }

            try {
                int numero = Integer.parseInt(numStr);
                int base = Integer.parseInt(baseStr);

                if (base < 2 || base > 9) {
                    resultado.setText("Error: La base debe estar entre 2 y 9");
                    return;
                }

                int numeroTemporal = numero;
                boolean esValido = true;

                while (numeroTemporal > 0) {
                    int digito = numeroTemporal % 10;
                    if (digito >= base) {
                        esValido = false;
                        break;
                    }
                    numeroTemporal = numeroTemporal / 10;
                }

                if (!esValido) {
                    resultado.setText("Error: Dígitos inválidos para la base " + base);
                    return;
                }

                int valorDecimal = convertirADecimal(base, numero);
                resultado.setText("Resultado: " + valorDecimal);

            } catch (NumberFormatException e) {
                resultado.setText("Error: Entrada no válida o número muy grande");
            }
        });
    }

    public int convertirADecimal(int baseInicial, int numero) {
        int resultado = 0;
        int uni = 1;
        while(numero > 0) {
            int digito = numero % 10;
            numero = numero / 10;
            resultado = resultado + (digito * uni);
            uni = uni * baseInicial;
        }
        return resultado;
    }
}