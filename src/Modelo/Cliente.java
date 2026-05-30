package Modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Cliente implements Serializable {
    private String rut;
    private String nombre;
    private String email;

    private final ArrayList<Medicamento> medicamentos;

    public Cliente(String rut, String nombre, String email) {
        this.rut = rut;
        this.nombre = nombre;
        this.email = email;
        medicamentos = new ArrayList<>();
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public void addMedicamento(Medicamento med) {
        if (!medicamentos.contains(med)) {
            medicamentos.add(med);
            med.addCliente(this);
        }
    }

    public Medicamento[] getMedicamentos() {
        return medicamentos.toArray(new Medicamento[0]);
    }
}
