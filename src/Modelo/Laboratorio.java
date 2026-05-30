package Modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Laboratorio implements Serializable {
    private final String nombre;
    private String telefono;
    private String direccion;

    private final ArrayList<Medicamento> medicamentos;

    public Laboratorio(String nom, String fono, String dir) {
        this.nombre = nom;
        this.telefono = fono;
        this.direccion = dir;
        medicamentos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void addMedicamento(Medicamento med) {
        medicamentos.add(med);
    }

    public Medicamento[] getMedicamentos() {
        return medicamentos.toArray(new Medicamento[0]);
    }

    public int getNroMedicamentos() {
        return medicamentos.size();
    }
}
