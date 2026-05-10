package ejercicio_arreglos.ejercicio1.interfaz;

import ejercicio_arreglos.ejercicio1.negocio.RegistroIP;

import java.util.Scanner;

public class MainRegistroIP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ip, hora, opcionPermiso;
        boolean permitida;
        int opc;

        final int MAX = 4;
        RegistroIP registros[] = new RegistroIP[MAX];

        // Llenar
        for (int i = 0; i < registros.length; i++) {
            System.out.println("--- Registro " + (i + 1) + " ---");
            System.out.print("Ingrese la dirección IP: ");
            ip = sc.nextLine();
            System.out.print("Ingrese la hora de acceso: ");
            hora = sc.nextLine();
            System.out.print("¿Está permitida? (s/n): ");
            opcionPermiso = sc.nextLine();
            permitida = opcionPermiso.equalsIgnoreCase("s");
            registros[i] = new RegistroIP(ip, hora, permitida);
        }

        do {
            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1: {
                    System.out.println("--- Todos los registros ---");
                    for (int i = 0; i < registros.length; i++) {
                        registros[i].mostrarEstado();
                        System.out.println();
                    }
                } break;
                case 2: {
                    System.out.println("--- IPs Permitidas ---");
                    for (int i = 0; i < registros.length; i++) {
                        if (registros[i].isPermitida()) {
                            registros[i].mostrarEstado();
                            System.out.println();
                        }
                    }
                } break;
                case 3: {
                    System.out.println("--- IPs Denegadas ---");
                    for (int i = 0; i < registros.length; i++) {
                        if (!registros[i].isPermitida()) {
                            registros[i].mostrarEstado();
                            System.out.println();
                        }
                    }
                } break;
                case 4: {
                    System.out.print("Ingrese la nueva hora para todos los registros: ");
                    hora = sc.nextLine();
                    for (int i = 0; i < registros.length; i++) {
                        registros[i].setHoraAcceso(hora);
                    }
                    System.out.println("Hora actualizada en todos los registros.");
                } break;
                case 5: {
                    System.out.println("Saliendo del sistema...");
                } break;
                default:
                    System.out.println("No es una opción válida");
            }
        } while (opc != 5);
    }

    public static void menu() {
        System.out.println("*********Sistema de Registro IP*********");
        System.out.println("1. Mostrar todos los registros");
        System.out.println("2. Mostrar IPs permitidas");
        System.out.println("3. Mostrar IPs denegadas");
        System.out.println("4. Actualizar hora de todos los registros");
        System.out.println("5. Salir");
        System.out.print("Ingrese una opción: ");
    }
}
