package Modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

public class Medicamento implements Serializable {
    private String nombre;
    private Tipo presentacion;
    private int precio;

    private final Laboratorio laboratorio;
    private final ArrayList<Cliente> clientes;

    public Medicamento(String nom, Tipo pres, int precio, Laboratorio lab) {
        this.nombre = nom;
        this.presentacion = pres;
        this.precio = precio;
        this.laboratorio = lab;
        clientes = new ArrayList<>();
    }

    public Tipo getPresentacion() {
        return presentacion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    public Cliente[] getClientes() {
        return clientes.toArray(new Cliente[0]);
    }

    public void addCliente(Cliente cliente) {
        if (!clientes.contains(cliente)) {
            clientes.add(cliente);
        }
    }
}
