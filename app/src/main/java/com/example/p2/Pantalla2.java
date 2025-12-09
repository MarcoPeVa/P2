package com.example.p2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.p2.DTO.Datos;

public class Pantalla2 extends AppCompatActivity {

    TextView lblNombre, lblCorreo, lblTelefono;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla2);

        lblNombre = findViewById(R.id.lblNombre2);
        lblCorreo = findViewById(R.id.lblCorreo2);
        lblTelefono = findViewById(R.id.lblTelefono2);

        // Recibimos el objeto Parcelable
        Datos datosRecibidos = getIntent().getParcelableExtra("paqueteDatos");

        if (datosRecibidos != null) {
            lblNombre.setText("Nombre: " + datosRecibidos.getNombre());
            lblCorreo.setText("Correo: " + datosRecibidos.getCorreo());
            lblTelefono.setText("Teléfono: " + datosRecibidos.getTelefono());
        }
    }
}