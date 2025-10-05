package mx.edu.tesoem.isc.tsdmh_7s22_252_gmma_p1p1;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.app.AlertDialog;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText editTextNombre;
    Button btnSaludar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNombre = findViewById(R.id.editTextNombre);
        btnSaludar = findViewById(R.id.btnSaludar);

        btnSaludar.setOnClickListener(v -> {
            String nombre = editTextNombre.getText().toString().trim();
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Saludo")
                    .setMessage("Hola " + nombre)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}
