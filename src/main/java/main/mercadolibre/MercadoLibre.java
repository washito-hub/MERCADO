/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.mercadolibre;

public class MercadoLibre {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   SIMULADOR DE MERCADO LIBRE - POO    ");
        System.out.println("========================================\n");

        // ── 1. Crear Proveedor ────────────────────────────────────────────────
        System.out.println("--- [1] REGISTRO DE PROVEEDOR ---");
        Proveedor proveedor1 = new Proveedor(
                1, "TecnoShop MX", "tecno@shop.mx",
                "pass123", "Av. Reforma 500, CDMX", "5551234567"
        );
        System.out.println("Proveedor creado: " + proveedor1);

        // ── 2. Crear Productos ────────────────────────────────────────────────
        System.out.println("\n--- [2] PUBLICACIÓN DE PRODUCTOS ---");
        Producto p1 = new Producto(101, "Laptop Lenovo IdeaPad", 12500.00, 10, "Electrónica", "laptop.jpg");
        Producto p2 = new Producto(102, "Mouse Inalámbrico Logitech", 350.00, 50, "Periféricos", "mouse.jpg");
        Producto p3 = new Producto(103, "Teclado Mecánico RGB", 899.00, 20, "Periféricos", "teclado.jpg");
        Producto p4 = new Producto(104, "Monitor 24\" Full HD", 4200.00, 8, "Electrónica", "monitor.jpg");

        proveedor1.vender(p1);
        proveedor1.vender(p2);
        proveedor1.vender(p3);
        proveedor1.vender(p4);

        System.out.println();
        proveedor1.mostrarProductos();

        // ── 3. Registrar Usuario ─────────────────────────────────────────────
        System.out.println("\n--- [3] REGISTRO DE USUARIO ---");
        Usuario usuario1 = Usuario.registrarse(
                201, "Ana García", "ana@gmail.com",
                "ana2024", "Calle Olivos 12, Veracruz", "2291234567"
        );
        System.out.println("Usuario creado: " + usuario1);

        // ── 4. Iniciar Sesión ─────────────────────────────────────────────────
        System.out.println("\n--- [4] INICIO DE SESIÓN ---");
        usuario1.iniciarSesion("ana@gmail.com", "ana2024");

        // ── 5. Operaciones con el Carrito ─────────────────────────────────────
        System.out.println("\n--- [5] CARRITO DE COMPRAS ---");
        Carrito carrito = new Carrito(1);

        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);
        carrito.agregarProducto(p3);

        System.out.println();
        carrito.mostrarCarrito();

        // ── 6. Eliminar un producto ───────────────────────────────────────────
        System.out.println("\n--- [6] ELIMINAR PRODUCTO DEL CARRITO ---");
        carrito.eliminar(p2);
        carrito.mostrarCarrito();

        // ── 7. Actualizar precio y stock de un producto ───────────────────────
        System.out.println("\n--- [7] ACTUALIZAR PRECIO Y STOCK ---");
        p1.actualizarPrecio(11999.00);
        p3.actualizarStock(5);

        // ── 8. Confirmar envío ────────────────────────────────────────────────
        System.out.println("\n--- [8] CONFIRMAR PEDIDO Y ENVÍO ---");
        proveedor1.enviar(carrito);

        // ── 9. Vaciar carrito y cerrar sesión ─────────────────────────────────
        System.out.println("\n--- [9] VACIAR CARRITO ---");
        carrito.vaciar();
        carrito.mostrarCarrito();

        System.out.println("\n--- [10] CERRAR SESIÓN ---");
        usuario1.cerrarSesion();

        System.out.println("\n========================================");
        System.out.println("     FIN DE LA SIMULACIÓN");
        System.out.println("========================================");
    }
}