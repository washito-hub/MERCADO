/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.mercadolibre;

/**
 *
 * @author BRANDON
 */


public class Producto {
    // Atributos
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;
    private String imagen;

    // Constructor
    public Producto(int id, String nombre, double precio, int stock, String categoria, String imagen) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.imagen = imagen;
    }

    // Métodos
    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precio = nuevoPrecio;
            System.out.println("Precio actualizado a: $" + nuevoPrecio);
        } else {
            System.out.println("El precio debe ser mayor a 0.");
        }
    }

    public void actualizarStock(int cantidad) {
        if (this.stock + cantidad >= 0) {
            this.stock += cantidad;
            System.out.println("Stock actualizado. Stock actual: " + this.stock);
        } else {
            System.out.println("Stock insuficiente.");
        }
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Precio: $%.2f | Stock: %d | Categoría: %s",
                id, nombre, precio, stock, categoria);
    }
}