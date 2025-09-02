
package com.example.layoutss;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.DialogInterface;

public class MainActivity extends AppCompatActivity {
    private EditText editTextNombre, editTextApellido, editTextEdad;
    private Button buttonNombre, buttonApellido, buttonEdad, buttonRevisar;
    private RadioGroup radioGroupGenero;
    private Button buttonVolver1;

    private String nombre = "";
    private String apellido = "";
    private String edad = "";
    private String genero = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNombre = findViewById(R.id.editTextNombre);
        buttonNombre = findViewById(R.id.buttonNombre);
        editTextApellido = findViewById(R.id.editTextApellido);
        buttonApellido = findViewById(R.id.buttonApellido);
        editTextEdad = findViewById(R.id.editTextEdad);
        buttonEdad = findViewById(R.id.buttonEdad);
        radioGroupGenero = findViewById(R.id.radioGroupGenero);
        buttonRevisar = findViewById(R.id.buttonRevisar);
        buttonVolver1 = findViewById(R.id.buttonVolver1); // Asumiendo que el ID es buttonVolver1 en activity_main.xml

        buttonNombre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nombre = editTextNombre.getText().toString();
                if (!nombre.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Nombre: " + nombre, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Por favor, ingresa un nombre", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonApellido.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                apellido = editTextApellido.getText().toString();
                if (!apellido.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Apellido: " + apellido, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Por favor, ingresa un apellido", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonEdad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edad = editTextEdad.getText().toString();
                if (!edad.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Edad: " + edad, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Por favor, ingresa una edad", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonRevisar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroupGenero.getCheckedRadioButtonId();
                if (selectedId != -1) {
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    genero = selectedRadioButton.getText().toString();
                } else {
                    genero = "No especificado";
                }

                String resumen = "Resumen:\n" +
                        "Nombre: " + (nombre.isEmpty() ? "No ingresado" : nombre) + "\n" +
                        "Apellido: " + (apellido.isEmpty() ? "No ingresado" : apellido) + "\n" +
                        "Edad: " + (edad.isEmpty() ? "No ingresada" : edad) + "\n" +
                        "Género: " + genero;

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Resumen de Información");
                builder.setMessage(resumen);
                builder.setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

        buttonVolver1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // Cierra MainActivity
            }
        });
    }
}
