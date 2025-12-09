package com.example.p2.DTO;  // Nota que ahora dice .DTO

import android.os.Parcel;
import android.os.Parcelable;

public class Datos implements Parcelable {
    private String nombre;
    private String correo;
    private String telefono;

    // Constructor Normal
    public Datos(String nombre, String correo, String telefono) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Constructor Parcelable (Debe leer en el mismo orden que se escribe)
    protected Datos(Parcel in) {
        nombre = in.readString();
        correo = in.readString();
        telefono = in.readString();
    }

    public static final Creator<Datos> CREATOR = new Creator<Datos>() {
        @Override
        public Datos createFromParcel(Parcel in) {
            return new Datos(in);
        }

        @Override
        public Datos[] newArray(int size) {
            return new Datos[size];
        }
    };

    // Getters
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(nombre);
        dest.writeString(correo);
        dest.writeString(telefono);
    }
}