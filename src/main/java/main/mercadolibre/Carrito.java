/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.mercadolibre;

/**
 *
 * @author BRANDON
 */


import java.util.ArrayList;
import java.util.List;

public class Carrito {
    // Atributos
    private int id;
    private List<Producto> listaProductos;
    private double total;

    // Constructor
    public Carrito(int id) {
        this.id = id;
        this.listaProductos = new ArrayList<>();
        this.total = 0.0;
    }

    // Métodos
    public void agregarProducto(Producto producto) {
        if (producto.getStock() > 0) {
            listaProductos.add(producto);
            producto.actualizarStock(-1);
            calcularTotal();
            System.out.println("Producto agregado al carrito: " + producto.getNombre());
        } else {
            System.out.println("No hay stock disponible para: " + producto.getNombre());
        }
    }

    public void eliminar(Producto producto) {
        if (listaProductos.remove(producto)) {
            producto.actualizarStock(1);
            calcularTotal();
            System.out.println("Producto eliminado del carrito: " + producto.getNombre());
        } else {
            System.out.println("El producto no está en el carrito.");
        }
    }

    public void vaciar() {
        for (Producto p : listaProductos) {
            p.actualizarStock(1);
        }
        listaProductos.clear();
        total = 0.0;
        System.out.println("El carrito ha sido vaciado.");
    }

    public double calcularTotal() {
        total = 0.0;
        for (Producto p : listaProductos) {
            total += p.getPrecio();
        }
        return total;
    }

    public void mostrarCarrito() {
        if (listaProductos.isEmpty()) {
            System.out.println("El carrito está vacío.");
        } else {
            System.out.println("=== CARRITO DE COMPRAS ===");
            for (Producto p : listaProductos) {
                System.out.println("  - " + p.getNombre() + " | $" + p.getPrecio());
            }
            System.out.printf("TOTAL: $%.2f%n", calcularTotal());
        }
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public List<Producto> getListaProductos() { return listaProductos; }

    public double getTotal() { return total; }
}