package com.example.p2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.p2.DTO.Datos;
public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtCorreo, txtTelefono;
    Button btnLanzar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias a la interfaz
        txtNombre = findViewById(R.id.txtNombre);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtTelefono = findViewById(R.id.txtTelefono);
        btnLanzar = findViewById(R.id.btnLanzar);

        btnLanzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enviarDatos();
            }
        });
    }

    private void enviarDatos() {
        // Crear el objeto con los datos capturados
        Datos info = new Datos(
                txtNombre.getText().toString(),
                txtCorreo.getText().toString(),
                txtTelefono.getText().toString()
        );

        Intent intent = new Intent(this, Pantalla2.class);
        intent.putExtra("paqueteDatos", info);
        startActivity(intent);
    }
}