/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.mercadolibre;

/**
 *
 * @author BRANDON
 */


public class Usuario {
    // Atributos
    private int id;
    private String nombre;
    private String correo;
    private String contraseña;
    private String direccion;
    private String telefono;

    // Constructor
    public Usuario(int id, String nombre, String correo, String contraseña, String direccion, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Métodos
    public boolean iniciarSesion(String correo, String contraseña) {
        if (this.correo.equals(correo) && this.contraseña.equals(contraseña)) {
            System.out.println("Sesión iniciada correctamente. Bienvenido, " + this.nombre + "!");
            return true;
        } else {
            System.out.println("Correo o contraseña incorrectos.");
            return false;
        }
    }

    public static Usuario registrarse(int id, String nombre, String correo, String contraseña, String direccion, String telefono) {
        Usuario nuevoUsuario = new Usuario(id, nombre, correo, contraseña, direccion, telefono);
        System.out.println("Usuario registrado exitosamente: " + nombre);
        return nuevoUsuario;
    }

    public void cerrarSesion() {
        System.out.println("Sesión cerrada. Hasta luego, " + this.nombre + "!");
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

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

    @Override
    public String toString() {
        return String.format("Usuario[%d]: %s | Correo: %s | Tel: %s | Dir: %s",
                id, nombre, correo, telefono, direccion);
    }
}