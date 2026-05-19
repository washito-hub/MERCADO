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

public class Proveedor {
    // Atributos
    private int proveedor;
    private String nombre;
    private String correo;
    private String contraseña;
    private String direccion;
    private String telefono;
    private List<Producto> productosPublicados;

    // Constructor
    public Proveedor(int proveedor, String nombre, String correo, String contraseña, String direccion, String telefono) {
        this.proveedor = proveedor;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.direccion = direccion;
        this.telefono = telefono;
        this.productosPublicados = new ArrayList<>();
    }

    // Métodos
    public boolean iniciarSesion(String correo, String contraseña) {
        if (this.correo.equals(correo) && this.contraseña.equals(contraseña)) {
            System.out.println("Proveedor autenticado: " + this.nombre);
            return true;
        } else {
            System.out.println("Credenciales incorrectas.");
            return false;
        }
    }

    public void vender(Producto producto) {
        productosPublicados.add(producto);
        System.out.println("Producto publicado para venta: " + producto.getNombre() + " por " + this.nombre);
    }

    public void enviar(Carrito carrito) {
        System.out.println("=== CONFIRMACIÓN DE ENVÍO ===");
        System.out.println("Proveedor: " + this.nombre);
        System.out.println("Dirección de envío: " + carrito.getListaProductos());
        System.out.printf("Total del pedido: $%.2f%n", carrito.getTotal());
        System.out.println("El pedido ha sido confirmado y será enviado pronto.");
    }

    public void mostrarProductos() {
        System.out.println("=== PRODUCTOS DE " + nombre.toUpperCase() + " ===");
        if (productosPublicados.isEmpty()) {
            System.out.println("No hay productos publicados.");
        } else {
            for (Producto p : productosPublicados) {
                System.out.println("  " + p);
            }
        }
    }

    // Getters y Setters
    public int getProveedor() { return proveedor; }
    public void setProveedor(int proveedor) { this.proveedor = proveedor; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContraseña() { return contraseña; }
    public void setContraseña(String contraseña) { this.contraseña = contraseña; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public List<Producto> getProductosPublicados() { return productosPublicados; }

    @Override
    public String toString() {
        return String.format("Proveedor[%d]: %s | Correo: %s | Tel: %s",
                proveedor, nombre, correo, telefono);
    }
}