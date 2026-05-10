package ejercicio_arreglos.ejercicio2.interfaz;

import ejercicio_arreglos.ejercicio2.negocio.ProductoDigital;

import java.util.Scanner;

public class MainProductoDigital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre;
        double precio;
        int stock, opc;

        final int MAX = 5;
        ProductoDigital productos[] = new ProductoDigital[MAX];
        int indice = 0;

        do {
            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1: {
                    if (indice < MAX) {
                        System.out.print("Ingrese el nombre del producto: ");
                        nombre = sc.nextLine();
                        System.out.print("Ingrese el precio: ");
                        precio = Double.parseDouble(sc.nextLine());
                        System.out.print("Ingrese el stock: ");
                        stock = Integer.parseInt(sc.nextLine());
                        productos[indice++] = new ProductoDigital(nombre, precio, stock);
                    } else {
                        System.out.println("No existe espacio para más productos");
                    }
                } break;
                case 2: {
                    if (indice > 0) {
                        System.out.print("Ingrese el nombre del producto: ");
                        nombre = sc.nextLine();
                        boolean encontro = false;
                        for (int i = 0; i < indice; i++) {
                            if (productos[i].getNombre().equals(nombre)) {
                                productos[i].mostrarInfo();
                                encontro = true;
                                break;
                            }
                        }
                        if (!encontro) {
                            System.out.println("El producto no existe");
                        }
                    } else {
                        System.out.println("No existe ningún producto registrado");
                    }
                } break;
                case 3: {
                    if (indice > 0) {
                        System.out.print("Ingrese el nombre del producto: ");
                        nombre = sc.nextLine();
                        boolean encontro = false;
                        for (int i = 0; i < indice; i++) {
                            if (productos[i].getNombre().equals(nombre)) {
                                System.out.print("Ingrese el nuevo precio: ");
                                precio = Double.parseDouble(sc.nextLine());
                                productos[i].setPrecio(precio);
                                System.out.println("Precio actualizado.");
                                encontro = true;
                                break;
                            }
                        }
                        if (!encontro) {
                            System.out.println("El producto no existe");
                        }
                    } else {
                        System.out.println("No existe ningún producto registrado");
                    }
                } break;
                case 4: {
                    if (indice > 0) {
                        System.out.print("Ingrese el nombre del producto: ");
                        nombre = sc.nextLine();
                        boolean encontro = false;
                        for (int i = 0; i < indice; i++) {
                            if (productos[i].getNombre().equals(nombre)) {
                                System.out.print("Ingrese el nuevo stock: ");
                                stock = Integer.parseInt(sc.nextLine());
                                productos[i].setStock(stock);
                                System.out.println("Stock actualizado.");
                                encontro = true;
                                break;
                            }
                        }
                        if (!encontro) {
                            System.out.println("El producto no existe");
                        }
                    } else {
                        System.out.println("No existe ningún producto registrado");
                    }
                } break;
                case 5: {
                    System.out.println("Gracias por utilizar nuestra tienda");
                } break;
                default:
                    System.out.println("No es una opción válida");
            }
        } while (opc != 5);
    }

    public static void menu() {
        System.out.println("*********Tienda Online*********");
        System.out.println("1. Agregar producto");
        System.out.println("2. Mostrar producto");
        System.out.println("3. Actualizar precio");
        System.out.println("4. Actualizar stock");
        System.out.println("5. Salir");
        System.out.print("Ingrese una opción: ");
    }
}
