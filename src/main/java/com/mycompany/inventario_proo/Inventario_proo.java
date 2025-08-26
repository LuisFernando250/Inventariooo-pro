package com.mycompany.inventario_proo;

import java.util.ArrayList;
import java.util.Scanner;

public class Inventario_proo {

    private static String p;

    public static void main(String[] args) {
        int opcion = 0;
        ArrayList<Resultado> inventario = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        while (opcion != 5) {
            System.out.println("Menu:");
            System.out.println("Opcion 1: Agregar producto");
            System.out.println("Opcion 2: Eliminar producto");
            System.out.println("Opcion 3: Buscar producto");
            System.out.println("Opcion 4: Actualizar precio o cantidad de producto");
            System.out.println("Opcion 5: Salida");

            opcion = input.nextInt();
            input.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Escribe el nombre del producto que deseas agregar:");
                    String nombre = input.nextLine();

                    double precio = 0;
                    int cantidad = 0;
                    boolean error = false;

                    try {
                        System.out.println("Ingresa el precio:");
                        precio = input.nextDouble();
                    } catch (Exception e) {
                        System.out.println(e);
                        input.nextLine();
                    }

                    if (!error) {
                        try {
                            System.out.println("Ingresa la cantidad:");
                            cantidad = input.nextInt();
                            input.nextLine();
                        } catch (Exception e) {
                            System.out.println(e);
                            error = true;
                            input.nextLine();
                        }
                    }

                    if (!error) {
                        Resultado nuevo = new Resultado(nombre, precio, cantidad);
                        inventario.add(nuevo);
                        System.out.println("Producto agregado correctamente :)");
                        System.out.println("Producto: " + nombre);
                        System.out.println("Precio: $" + precio);
                        System.out.println("Cantidad: " + cantidad + " piezas");
                        break; // mismo lugar del break que en tu versión
                    }

                case 2: // eliminar producto
                    System.out.println("Escribe el nombre del producto que deseas eliminar:");
                    String nombreAEliminar = input.nextLine();
                    boolean hallado = false;

                    for (int i = 1; i < inventario.size(); i++) {
                        if (inventario.get(i).getNombre().equals(nombreAEliminar)) {
                            inventario.remove(i);
                            System.out.println("Se eliminó el producto correctamente :)");
                            System.out.println("Producto eliminado: " + nombreAEliminar);
                            hallado = true;
                            break;
                        }
                    }

                    if (!hallado) {
                        System.out.println("Error: no se encontró el producto");
                    }
                    break;

                case 3: // buscar producto
                    System.out.print("Ingresa el nombre del producto a buscar: ");
                    String nombreBusqueda = input.nextLine();

                    boolean encontrado = false;
                    for (Resultado R : inventario) {
                        if (R.getNombre().equals(nombreBusqueda)) {
                            System.out.println("Producto encontrado: " + p);
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Error, producto no encontrado");
                    }
                    break;

                case 4: // actualizar
                    System.out.print("Ingresa el nombre del producto que deseas actualizar: ");
                    String nombreActualizar = input.nextLine();

                    boolean actualizado = false;
                    for (Resultado R : inventario) {
                        if (R.getNombre().equals(nombreActualizar)) {
                            System.out.println("Producto actual: " + p);

                            System.out.println("¿Qué deseas actualizar?");
                            System.out.println("1. Precio");
                            System.out.println("2. Cantidad");
                            System.out.println("3. Ambos");

                            int opcionAct = input.nextInt();
                            input.nextLine();

                            switch (opcionAct) {
                                case 1:
                                    System.out.print("Nuevo precio: ");
                                    double nuevoPrecio = input.nextDouble();
                                    R.setPrecio(nuevoPrecio);
                                    break;

                                case 2:
                                    System.out.print("Nueva cantidad: ");
                                    int nuevaCantidad = input.nextInt();
                                    R.setCantidad(nuevaCantidad);
                                    break;

                                case 3:
                                    System.out.print("Nuevo precio: ");
                                    double nuevoPrecioAmbos = input.nextDouble();
                                    System.out.print("Nueva cantidad: ");
                                    int nuevaCantidadAmbos = input.nextInt();
                                    R.setPrecio(nuevoPrecioAmbos);
                                    R.setCantidad(nuevaCantidadAmbos);
                                    System.out.println("Producto actualizado correctamente");
                                    break;

                                default:
                                    System.out.println("Error, intenta nuevamente");
                            }
                            actualizado = true;
                            break;
                        }
                    }

                    if (!actualizado) {
                        System.out.println("Error, producto no encontrado");
                    }
                    break;

                case 5:
                    System.out.println("Nos vemos pronto :)");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }
}
