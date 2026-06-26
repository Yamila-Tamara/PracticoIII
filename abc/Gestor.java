package abc;

import java.util.Scanner;

public class Gestor {

    public static void main(String[] args) {

        Edificio[] inventario = new Edificio[10];
        Scanner entrada = new Scanner(System.in);
        int menuPrincipal;
        int menu2;
        int menu3;

        do {
            System.out.println("\n=====Bienvenido al gestor, selecione una opción: =====");
            System.out.println("1- Casa");
            System.out.println("2- Apartamento");
            System.out.println("3- Salir");
            menuPrincipal = entrada.nextInt();

            switch (menuPrincipal) {

            case 1:

                do {
                    System.out.println("\nSeleccione opción para Casa:");
                    System.out.println("1- Alta de información de Casa");
                    System.out.println("2- Listar información de Casa");
                    System.out.println("3- Salir");

                    menu2 = entrada.nextInt();

                    switch (menu2) {

                    case 1:
                        altaCasa(inventario, entrada);
                        break;

                    case 2:
                        listarCasa(inventario);
                        break;

                    case 3:
                        System.out.println("Saliendo.");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                    }

                } while (menu2 != 3);

                break;

            case 2:

                do {

                    System.out.println("\nSeleccione opción para Apartamento:");
                    System.out.println("1- Alta de información de Apartamento");
                    System.out.println("2- Listar información de Apartamento");
                    System.out.println("3- Salir");

                    menu3 = entrada.nextInt();

                    switch (menu3) {

                    case 1:
                        altaApartamento(inventario, entrada);
                        break;

                    case 2:
                        listarApartamento(inventario);
                        break;

                    case 3:
                        System.out.println("Saliendo.");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                    }

                } while (menu3 != 3);

                break;

            case 3:
                System.out.println("Saliendo.");
                break;

            default:
                System.out.println("Opción incorrecta.");

            }

        } while (menuPrincipal != 3);

    }
    public static void altaCasa(Edificio[] inventario, Scanner entrada) {

        System.out.print("Cantidad de pisos: ");
        int pisos = entrada.nextInt();

        entrada.nextLine();

        System.out.print("Habitaciones: ");
        String habitaciones = entrada.nextLine();

        System.out.print("¿Tiene jardín? (true/false): ");
        boolean jardin = entrada.nextBoolean();

        Casa casa = new Casa(pisos, habitaciones, jardin);

        for (int i = 0; i < inventario.length; i++) {

            if (inventario[i] == null) {

                inventario[i] = casa;
                System.out.println("Casa registrada correctamente.");
                return;

            }

        }

        System.out.println("Inventario lleno.");

    }
    public static void listarCasa(Edificio[] inventario) {

        boolean existe = false;

        for (int i = 0; i < inventario.length; i++) {

            if (inventario[i] instanceof Casa) {

                inventario[i].MostrarDatos();
                System.out.println("----------------------");
                existe = true;

            }

        }

        if (!existe) {
            System.out.println("No hay casas registradas.");
        }

    }

    public static void altaApartamento(Edificio[] inventario, Scanner entrada) {

        System.out.print("Número de piso: ");
        int piso = entrada.nextInt();

        System.out.print("¿Paga gastos comunes? (true/false): ");
        boolean gastos = entrada.nextBoolean();

        Apartamento apartamento = new Apartamento(piso, gastos);

        for (int i = 0; i < inventario.length; i++) {

            if (inventario[i] == null) {

                inventario[i] = apartamento;
                System.out.println("Apartamento registrado correctamente.");
                return;

            }

        }

        System.out.println("Inventario lleno.");

    }
    public static void listarApartamento(Edificio[] inventario) {

        boolean existe = false;

        for (int i = 0; i < inventario.length; i++) {

            if (inventario[i] instanceof Apartamento) {

                inventario[i].MostrarDatos();
                System.out.println("----------------------");
                existe = true;

            }

        }

        if (!existe) {
            System.out.println("No hay apartamentos registrados.");
        }

    }

}