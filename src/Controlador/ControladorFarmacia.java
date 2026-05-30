package Controlador;

import Excepciones.FarmaciaException;
import Modelo.*;
import Persistencia.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.zip.DataFormatException;

public class ControladorFarmacia {
    private static ControladorFarmacia instancia = null;
    ArrayList<Cliente> clientes;
    ArrayList<Medicamento> medicamentos;
    ArrayList<Laboratorio> laboratorios;

    private ControladorFarmacia() {
        clientes = new ArrayList<>();
        medicamentos = new ArrayList<>();
        laboratorios = new ArrayList<>();
    }

    public static ControladorFarmacia getInstancia() {
        if (instancia == null) {
            instancia = new ControladorFarmacia();
        }
        return instancia;
    }

    public void addLaboratorio(String nom, String fono, String dir) throws FarmaciaException {
        Optional<Laboratorio> buscarLaboratorio = findLaboratorio(nom);

        if (buscarLaboratorio.isPresent()) {
            throw new FarmaciaException(":::: Ya existe un Laboratorio con ese Nombre");
        }

        Laboratorio nuevo = new Laboratorio(nom, fono, dir);

        laboratorios.add(nuevo);
    }

    public void addMedicamento(String nom, Tipo pres, int precio, String nomLab) throws FarmaciaException {
        Optional<Medicamento> buscarMedicamento = findMedicamento(nom, pres);
        Optional<Laboratorio> buscarLaboratorio = findLaboratorio(nomLab);

        if (buscarMedicamento.isPresent()) {
            throw new FarmaciaException(":::: Ya existe un Medicamento con ese Nombre");
        }

        if (buscarLaboratorio.isEmpty()) {
            throw new FarmaciaException(":::: No se ha encontrado un Laboratorio con ese Nombre");
        }

        Laboratorio laboratorio = buscarLaboratorio.get();

        Medicamento nuevo = new Medicamento(nom, pres, precio, buscarLaboratorio.get());

        medicamentos.add(nuevo);
        laboratorio.addMedicamento(nuevo);
    }

    public void addCliente(String rut, String nom, String email) throws FarmaciaException {
        Optional<Cliente> buscarCliente = findCliente(rut);

        if (buscarCliente.isPresent()) {
            throw new FarmaciaException(":::: Ya existe un Cliente con el Rut ingresado");
        }

        Cliente nuevo = new Cliente(rut, nom, email);

        clientes.add(nuevo);
    }

    public void addCompraCliente(String rut, String nomMedicamento, Tipo pres) {
        Optional<Cliente> buscarCliente = findCliente(rut);
        Optional<Medicamento> buscarMedicamento = findMedicamento(nomMedicamento, pres);

        if (buscarCliente.isPresent()) {
            if (buscarMedicamento.isPresent()) {
                buscarCliente.get().addMedicamento(buscarMedicamento.get());
            } else {
                throw new FarmaciaException(":::: Se encontro el Cliente pero no el Medicamento indicado");
            }
        } else {
            throw new FarmaciaException(":::: No se encontro el Cliente con el R.U.T indicado");
        }
    }

    public String[][] listLaboratorios() {
        ArrayList<String[]> lista = new ArrayList<>();

        for (Laboratorio l : laboratorios) {
            String[] row = {
                    l.getNombre(),
                    l.getTelefono(),
                    l.getDireccion(),
                    String.valueOf(l.getMedicamentos().length)
            };
            lista.add(row);
        }

        return lista.toArray(new String[0][0]);
    }

    public String[][] listMedicamentos() {
        ArrayList<String[]> lista = new ArrayList<>();

        for (Medicamento m : medicamentos) {
            String[] row = {
                    m.getNombre(),
                    String.valueOf(m.getPresentacion()),
                    String.valueOf(m.getPrecio()),
                    m.getLaboratorio().getNombre()
            };
            lista.add(row);
        }

        return lista.toArray(new String[0][0]);
    }

    public String[][] listClientes() {
        ArrayList<String[]> lista = new ArrayList<>();

        for (Cliente c : clientes) {
            String[] row = {
                    c.getRut(),
                    c.getNombre(),
                    c.getEmail(),
                    String.valueOf(c.getMedicamentos().length)
            };
            lista.add(row);
        }

        return lista.toArray(new String[0][0]);
    }

    public void readDatosSistema() {
        laboratorios.clear();
        clientes.clear();
        Laboratorio[] laboratoriosArr;
        Medicamento[] medicamentosArr;
        Cliente[] clientesArr;

        try {
            laboratoriosArr = IOFarmacia.getInstance().readLaboratorios();
        } catch (IOException | ClassNotFoundException e) {
            throw new FarmaciaException(":::: No es posible leer el Archivo de Laboratorios");
        }

        for (Laboratorio l : laboratoriosArr) {
            laboratorios.add(l);
            medicamentosArr = l.getMedicamentos();
            for (Medicamento m : medicamentosArr) {
                medicamentos.add(m);
                clientesArr = m.getClientes();
                for (Cliente c : clientesArr) {
                    if (findCliente(c.getRut()).isEmpty()) {
                        clientes.add(c);
                    }
                }
            }
        }
        try {
            clientesArr = IOFarmacia.getInstance().readClientes();
            for (Cliente c : clientesArr) {
                clientes.add(c);
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new FarmaciaException(":::: No es posible leer el Archivo de Clientes");
        }
    }

    public void saveDatosSistema() {
        try {
            IOFarmacia.getInstance().writeLaboratorios(laboratorios.toArray(new Laboratorio[0]));
        } catch (DataFormatException e) {
            throw new FarmaciaException(":::: No es posible Guardar los Laboratorios");
        }

        try {
            ArrayList<Cliente> clientesSinPlan = new ArrayList<>();
            for (Cliente c : clientes) {
                if (c.getMedicamentos().length == 0) {
                    clientesSinPlan.add(c);
                }
            }
            IOFarmacia.getInstance().writeClientes(clientesSinPlan.toArray(new Cliente[0]));
        } catch (DataFormatException e) {
            throw new FarmaciaException(":::: No es posible Guardar los Clientes");
        }
    }


    // BUSCADORES


    private Optional<Laboratorio> findLaboratorio(String nombre) {
        for (Laboratorio l : laboratorios) {
            if (l.getNombre().equalsIgnoreCase(nombre)) {
                return Optional.of(l);
            }
        }
        return Optional.empty();
    }

    private Optional<Medicamento> findMedicamento(String nombre, Tipo presentacion) {
        for (Medicamento m : medicamentos) {
            if (m.getNombre().equalsIgnoreCase(nombre) && m.getPresentacion().equals(presentacion)) {
                return Optional.of(m);
            }
        }

        return Optional.empty();
    }

    private Optional<Cliente> findCliente(String rut) {
        for (Cliente c : clientes) {
            if (c.getRut().equalsIgnoreCase(rut)) {
                return Optional.of(c);
            }
        }

        return Optional.empty();
    }
}
