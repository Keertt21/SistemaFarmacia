package Persistencia;

import Modelo.Cliente;
import Modelo.Laboratorio;

import java.io.*;
import java.util.zip.DataFormatException;

public class IOFarmacia {
    private static IOFarmacia instance;

    private IOFarmacia() {
    }

    public static IOFarmacia getInstance() {
        if (instance == null) {
            instance = new IOFarmacia();
        }
        return instance;
    }

    private static final String ARCHIVO_LABORATORIOS = "Laboratorios.obj";
    private static final String ARCHIVO_CLIENTES = "Clientes.obj";

    public Laboratorio[] readLaboratorios() throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_LABORATORIOS));
        Laboratorio[] laboratorios = new Laboratorio[0];
        while (true) {
            try {
                Laboratorio lab = (Laboratorio) ois.readObject();
                Laboratorio[] temp = new Laboratorio[laboratorios.length + 1];
                for (int i = 0; i < laboratorios.length; i++) {
                    temp[i] = laboratorios[i];
                }
                temp[laboratorios.length] = lab;
                laboratorios = temp;
            } catch (EOFException e) {
                break;
            }
        }
        ois.close();
        return laboratorios;
    }

    public Cliente[] readClientes() throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_CLIENTES));
        Cliente[] clientes = new Cliente[0];
        while (true) {
            try {
                Cliente cli = (Cliente) ois.readObject();
                Cliente[] temp = new Cliente[clientes.length + 1];
                for (int i = 0; i < clientes.length; i++) {
                    temp[i] = clientes[i];
                }
                temp[clientes.length] = cli;
                clientes = temp;
            } catch (EOFException e) {
                break;
            }
        }
        ois.close();
        return clientes;
    }


    public void writeLaboratorios(Laboratorio[] laboratorios) throws DataFormatException {
        ObjectOutputStream archivo = null;

        try {
            archivo = new ObjectOutputStream(new FileOutputStream(IOFarmacia.ARCHIVO_LABORATORIOS));
            for (Laboratorio l : laboratorios) {
                archivo.writeObject(l);
            }
        } catch (FileNotFoundException e) {
            throw new DataFormatException(":::: Problemas al intentar Abrir el Archivo");
        } catch (IOException e) {
            throw new DataFormatException(":::: Problemas al intentar Escribir en el Archivo");
        } finally {
            try {
                archivo.close();
            } catch (IOException e) {
                throw new DataFormatException(":::: Problemas al intentar Cerrar el Archivo");
            }
        }
    }

    public void writeClientes(Cliente[] clientes) throws DataFormatException {
        ObjectOutputStream archivo = null;

        try {
            archivo = new ObjectOutputStream(new FileOutputStream(ARCHIVO_CLIENTES));
            for (Cliente c : clientes) {
                archivo.writeObject(c);
            }
        } catch (FileNotFoundException e) {
            throw new DataFormatException(":::: Problemas al intentar Abrir el Archivo");
        } catch (IOException e) {
            throw new DataFormatException(":::: Problemas al intentar Escribir en el Archivo");
        } finally {
            try {
                archivo.close();
            } catch (IOException e) {
                throw new DataFormatException(":::: Problemas al intentar Cerrar el Archivo");
            }
        }
    }
}
