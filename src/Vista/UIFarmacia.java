package Vista;

import Controlador.ControladorFarmacia;
import Excepciones.FarmaciaException;
import Modelo.Tipo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UIFarmacia {
    private static UIFarmacia instancia;
    ControladorFarmacia controlador = ControladorFarmacia.getInstancia();

    private final Scanner sc = new Scanner(System.in);

    private UIFarmacia() {
    }

    public static UIFarmacia getInstancia() {
        if (instancia == null) {
            instancia = new UIFarmacia();
        }
        return instancia;
    }

    public void menu() {
        int opcion = 0;

        do {
            System.out.println("=========================================");
            System.out.println("      ...::: Menú principal :::...");
            System.out.println();
            System.out.println("  1. Leer desde Archivo");
            System.out.println("  2. Guardar un Archivo");
            System.out.println("  3. Crear un Laboratorio");
            System.out.println("  4. Crear un Medicamento");
            System.out.println("  5. Crear un Cliente");
            System.out.println("  6. Ingresar compra de un Cliente");
            System.out.println("  7. Listar Laboratorios");
            System.out.println("  8. Listar Medicamentos");
            System.out.println("  9. Listar Clientes");
            System.out.println(" 10. Salir");
            System.out.println();
            System.out.println("-----------------------------------------");
            System.out.print("...::: Ingrese su opción: ");
            try {
                opcion = sc.nextInt();
                sc.nextLine();

                while (opcion < 1 || opcion > 10) {
                    System.out.println(":::: La Opcion debe ser entre 1 y 10");
                    System.out.print("...::: Ingrese su opción: ");
                    opcion = sc.nextInt();
                    sc.nextLine();
                }

                switch (opcion) {
                    case 1:
                        try {
                            controlador.readDatosSistema();
                            System.out.println();
                            System.out.println("  ...:::: Datos leidos exitosamente ::::....");
                        } catch (FarmaciaException e) {
                            System.out.println();
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2:
                        try {
                            controlador.saveDatosSistema();
                            System.out.println();
                            System.out.println("  ...:::: Datos guardados exitosamente ::::....");
                        } catch (FarmaciaException e) {
                            System.out.println();
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3: creaLaboratorio();
                        break;
                    case 4: creaMedicamento();
                        break;
                    case 5: creaCliente();
                        break;
                    case 6: ingresacompraCliente();
                        break;
                    case 7: listaLaboratorios();
                        break;
                    case 8: listaMedicamentos();
                        break;
                    case 9: listaClientes();
                        break;
                    case 10:
                        System.out.println(":::: Cerrando el menu, ¡Hasta pronto!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println();
                System.out.println(":::: Opcion ingresada no valida");
                sc.nextLine();
            }
        } while (opcion != 10);
    }

    private void creaLaboratorio() {
        try {
            System.out.println("   ...:::: Creando un nuevo Laboratorio ::::....");
            System.out.println();

            System.out.print("                Nombre : ");
            String nombre = sc.nextLine();

            System.out.print("  Telefono [911112222] : ");
            String fono = sc.nextLine();

            if (fono.length() != 9) {
                throw new FarmaciaException(":::: Numero de Telefono no Valido");
            }

            System.out.print("                 Calle : ");
            String calle = sc.nextLine();

            System.out.print("                Numero : ");
            int numero = sc.nextInt();
            sc.nextLine();

            String direccion = calle + " " + numero;
            String telefono = "+56" + fono;

            controlador.addLaboratorio(nombre, telefono, direccion);

            System.out.println();
            System.out.println(" ...:::: Laboratorio guardado exitosamente ::::.... ");
        } catch (FarmaciaException e) {
            System.out.println();
            System.out.println(e.getMessage());
        }
    }

    private void creaMedicamento() {
        try {
            System.out.println("   ...:::: Creando un nuevo Medicamento ::::....");
            System.out.println();

            System.out.print("                 Nombre : ");
            String nombre = sc.nextLine();

            System.out.println("  :::: PRESENTACION ");
            System.out.println("           Comprimido [1]");
            System.out.println("              Capsula [2]");
            System.out.println("                Polvo [3]");
            System.out.println("                Gotas [4]");
            System.out.println();
            System.out.print("    Ingrese su eleccion : ");
            int tipo = sc.nextInt();
            Tipo presentacion;

            if (tipo < 1 || tipo > 4) {
                throw new FarmaciaException(":::: La opcion solo puede ser entre 1 y 4");
            }

            if (tipo == 1) {
                presentacion = Tipo.COMPRIMIDO;
            } else if (tipo == 2) {
                presentacion = Tipo.CAPSULA;
            } else if (tipo == 3) {
                presentacion = Tipo.POLVO;
            } else {
                presentacion = Tipo.GOTAS;
            }

            System.out.print("                 Precio : ");
            int precio = sc.nextInt();
            sc.nextLine();

            System.out.print("            Laboratorio : ");
            String lab = sc.nextLine();

            controlador.addMedicamento(nombre, presentacion, precio, lab);

            System.out.println();
            System.out.println(" ...:::: Medicamento guardado exitosamente ::::.... ");
        } catch (FarmaciaException e) {
            System.out.println();
            System.out.println(e.getMessage());
        }
    }

    public void creaCliente() {
        try {
            System.out.println("   ...:::: Creando un nuevo Cliente ::::....");
            System.out.println();

            System.out.print("       R.U.T [11222333-9] : ");
            String rut = sc.nextLine();

            if ((rut.length() != 10) && (!rut.contains("-"))) {
                throw new FarmaciaException(":::: R.U.T no Valido");
            }

            System.out.print("                  Nombres : ");
            String nombres = sc.nextLine();

            System.out.print("         Apellido paterno : ");
            String paterno = sc.nextLine();

            System.out.print("         Apellido materno : ");
            String materno = sc.nextLine();

            System.out.print("                    Email : ");
            String email = sc.nextLine();

            String nombreCompleto = nombres + " " + paterno + " " + materno;

            controlador.addCliente(rut, nombreCompleto, email);

            System.out.println();
            System.out.println(" ...:::: Cliente guardado exitosamente ::::.... ");
        } catch (FarmaciaException e) {
            System.out.println();
            System.out.println(e.getMessage());
        }

    }

    public void ingresacompraCliente() {
        try {
            System.out.println("     ...:::: Comprando un Medicamento ::::....");
            System.out.println();

            System.out.print(" R.U.T Cliente [11222333-9] : ");
            String rut = sc.nextLine();

            System.out.println("   :::: DATOS DEL MEDICAMENTO");
            System.out.println();
            System.out.print("                     Nombre : ");
            String nombre = sc.nextLine();

            System.out.println("  :::: PRESENTACION ");
            System.out.println("             Comprimido [1]");
            System.out.println("                Capsula [2]");
            System.out.println("                  Polvo [3]");
            System.out.println("                  Gotas [4]");
            System.out.println();
            System.out.print("       Ingrese su eleccion : ");
            int tipo = sc.nextInt();
            Tipo presentacion;

            if (tipo < 1 || tipo > 4) {
                throw new FarmaciaException(":::: La opcion solo puede ser entre 1 y 4");
            }

            if (tipo == 1) {
                presentacion = Tipo.COMPRIMIDO;
            } else if (tipo == 2) {
                presentacion = Tipo.CAPSULA;
            } else if (tipo == 3) {
                presentacion = Tipo.POLVO;
            } else {
                presentacion = Tipo.GOTAS;
            }

            controlador.addCompraCliente(rut, nombre, presentacion);

            System.out.println();
            System.out.println("   ...:::: Compra realizada exitosamente ::::.... ");
        } catch (FarmaciaException e) {
            System.out.println();
            System.out.println(e.getMessage());
        }
    }

    private void listaLaboratorios() {
        System.out.println("       ...:::: Listado de Laboratorios ::::....");
        System.out.println();

        String[][] laboratorios = controlador.listLaboratorios();

        if (laboratorios.length == 0) {
            System.out.println(":::: No se ha registrado ningun Laboratorio");
            System.out.println();
            return;
        }

        System.out.println("*--------------------------------*--------------*----------------------------*-------------------*");
        System.out.println("| NOMBRE LABORATORIO             | TELEFONO     | DIRECCION                  | NRO. MEDICAMENTOS |");

        for (String[] l : laboratorios) {
            String lab = l[0].toUpperCase();
            if (lab.length() > 30) {
                lab = lab.substring(0, 27) + "...";
            }

            System.out.println("*--------------------------------*--------------*----------------------------*-------------------*");
            System.out.printf("| %-30s | %-12s | %-26s | %-17s |\n",
                    lab,
                    l[1],
                    l[2].toUpperCase(),
                    l[3]
            );
        }
        System.out.println("*--------------------------------*--------------*----------------------------*-------------------*");
        System.out.println();
    }

    private void listaMedicamentos() {
        System.out.println("       ...:::: Listado de Medicamentos ::::....");
        System.out.println();

        String[][] medicamentos = controlador.listMedicamentos();

        if (medicamentos.length == 0) {
            System.out.println(":::: No se ha registrado ningun Medicamento");
            System.out.println();
            return;
        }

        System.out.println("*--------------------*--------------*----------*--------------------------------*");
        System.out.println("| NOMBRE MEDICAMENTO | PRESENTACION | PRECIO   | NOMBRE LABORATORIO             |");

        for (String[] m : medicamentos) {
            String lab = m[3].toUpperCase();
            if (lab.length() > 30) {
                lab = lab.substring(0, 27) + "...";
            }
            String med = m[0].toUpperCase();
            if (med.length() > 18) {
                med = med.substring(0, 15) + "...";
            }

            System.out.println("*--------------------*--------------*----------*--------------------------------*");
            System.out.printf("| %-18s | %-12s | $%-7s | %-30s |\n",
                    med,
                    m[1].toUpperCase(),
                    m[2],
                    lab
            );
        }
        System.out.println("*--------------------*--------------*----------*--------------------------------*");
        System.out.println();
    }

    public void listaClientes() {
        System.out.println("       ...:::: Listado de Clientes ::::....");
        System.out.println();

        String[][] clientes = controlador.listClientes();

        if (clientes.length == 0) {
            System.out.println(":::: No se ha registrado ningun Cliente");
            System.out.println();
            return;
        }


        System.out.println("*--------------*--------------------------------*--------------------------------*-------------------*");
        System.out.println("| RUT          | NOMBRE                         | EMAIL                          | NRO. MEDICAMENTOS |");

        for (String[] c : clientes) {
            String cliente = c[1].toUpperCase();
            if (cliente.length() > 30) {
                cliente = cliente.substring(0, 27) + "...";
            }
            String mail = c[2].toUpperCase();
            if (mail.length() > 30) {
                mail = mail.substring(0, 27) + "...";
            }

            System.out.println("*--------------*--------------------------------*--------------------------------*-------------------*");
            System.out.printf("| %-12s | %-30s | %-30s | %-17s |\n",
                    c[0],
                    cliente,
                    mail,
                    c[3]
            );
        }
        System.out.println("*--------------*--------------------------------*--------------------------------*-------------------*");
        System.out.println();
    }
}
