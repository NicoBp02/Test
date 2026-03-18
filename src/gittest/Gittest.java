/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gittest;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Gittest {
  public static void main(String[] args) {
        List<Productos> lstProductos = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        String nombre;
        int precio;
        int cantidad = 0;
        String codigo;
        int opcion;
        do {
            System.out.println("----------------------------------------");
            System.out.println("BIENVENIDO A SU TIENDA VIRTUAL DE CONFIANZA ");
            System.out.println("QUE DESEA REALIZAR?");
            System.out.println("1- Registrar nuevos productos");
            System.out.println("2- Listar productos disponibles");
            System.out.println("3- Buscar producto (codigo)");
            System.out.println("4- Vender producto");
            System.out.println("5- Reabastecer prodcuto");
            System.out.println("6- Mostrar producto mas costoso y mas economico");
            System.out.println("7- Salir del sistema");
            opcion = teclado.nextInt();
            switch (opcion) {
                case 1: {
                    System.out.println("-----------------------------");
                    System.out.println("REGISTRAR NUEVOS PRODUCTOS");
                    System.out.println("Ingrese nombre");
                    nombre = teclado.next();
                    System.out.println("Ingrese precio");
                    precio = teclado.nextInt();
                    System.out.println("Ingrese cantidad");
                    cantidad = teclado.nextInt();
                    System.out.println("Ingrese Codigo");
                    codigo = teclado.next();
                    Productos p1 = new Productos(nombre, precio, cantidad, codigo);
                    lstProductos.add(p1);
                    break;
                }
                case 2: {
                    System.out.println("-----------------------------");
                    System.out.println("La lista de productos es: ");
                    for (Productos p : lstProductos) {
                        System.out.println(p);
                    }
                    break;
                }
                case 3: {
                    System.out.println("-----------------------------");
                    System.out.println("Que producto desea buscar?");
                    System.out.print("Ingrese codigo: ");
                    String cod = teclado.next();
                    boolean encontrado = false;

                    for (Productos p : lstProductos) {
                        if (cod.equals(p.getCodigo())) {
                            System.out.println("Producto encontrado: " + p);
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("No existe un producto con ese codigo.");
                    }
                    break;
                }
                case 4: {
                    System.out.println("Ingrese producto a vender");
                    String cod = teclado.next();
                    boolean encontrado = false;
                    for (Productos p : lstProductos) {
                        if (p.getCodigo().equalsIgnoreCase(cod)) {
                            System.out.println("Ingrese la cantidad a vender");
                            int cant = teclado.nextInt();
                            teclado.nextLine();
                            p.vender(cant);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Producto no encontrado");
                    }
                    break;
                }
                case 5: {
                    System.out.println("--------------------------------------");
                    System.out.println("Ingrese codigo del producto a reabastecer");
                    String cod = teclado.next();
                    boolean encontrado = false;
                    for (Productos p : lstProductos) {
                        if (p.getCodigo().equalsIgnoreCase(cod)) {
                            System.out.println("Ingrese la cantidad a reabastecer");
                            int cant = teclado.nextInt();
                            teclado.nextLine();
                            p.reabastecer(cant);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Producto no encontrado");
                    }
                    break;

                }

                case 6: {
                    System.out.println("-------------------------------");
                    if (lstProductos.isEmpty()) {
                        System.out.println("No hay productos registrados");
                    } else {
                        Productos costoso = lstProductos.get(0);
                        Productos economico = lstProductos.get(0);
                        for (Productos p : lstProductos) {
                            if (p.getPrecio() > costoso.getPrecio()) {
                                costoso = p;
                            }
                            if (p.getPrecio() < economico.getPrecio()) {
                                economico = p;
                            }
                        }
                        System.out.println("Producto mas costoso " + costoso);
                        System.out.println("Porducto mas economico " + economico);
                    }
                    break;
                }
                case 7: {
                    System.out.println("---------------------------------");
                    System.out.println("Saliendo del sistema...   ");
                    break;
                }
                default:
                    System.out.println("---------------------");
                    System.out.println("opcion invalida");
            }

        } while (opcion != 7);
    }
}

