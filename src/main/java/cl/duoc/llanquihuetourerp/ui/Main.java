package cl.duoc.llanquihuetourerp.ui;

import cl.duoc.llanquihuetourerp.model.*;

public class Main {
    public static void main(String[] args) {

        // Pruebas
        Direccion direccion = new Direccion(
                "Las Petunias",
                763,
                "F",
                Comunas.NUNOA
        );
        System.out.println(direccion);

        Rut rut = new Rut(
                12345678,
                '5'
        );
        System.out.println(rut);

        Empleado empleado = new Empleado(
                "Alfredo",
                "González",
                new Rut(12345678, '5'),
                new Direccion("Las Azucenas", 455, "", Comunas.ALGARROBO),
                680_000);
        System.out.println(empleado);

        Tarjeta tarjeta = new Tarjeta(
                4096_7384_9918_3878L,
                TipoTarjeta.CREDITO);
        System.out.println(tarjeta);

        Cliente cliente = new Cliente(
                "Graciela",
                "Benítez",
                new Rut(12345678, '5'),
                new Direccion("Las Azucenas", 455, "", Comunas.ALGARROBO),
                new Tarjeta(5467_7658_3464_9887L, TipoTarjeta.PREPAGO));
        System.out.println(cliente);

        OrdenDeCompra ordenDeCompra = new OrdenDeCompra(
                new Rut(12345678, '5'),
                699_000,
                45);
        System.out.println(ordenDeCompra);

        Proveedor proveedor = new Proveedor(
                "Jaime",
                "Palacios",
                new Rut(12345678, '5'),
                new Direccion("Los Chinches", 231, "", Comunas.ANCUD),
                4);
        System.out.println(proveedor);

        Producto producto = new Producto(
                "FB-243",
                "Tour Lacustre Ranco",
                199990);
        System.out.println(producto);
        System.out.println("Mostrar datos y registrar:");
        System.out.println(producto.mostrarDatos());
        System.out.println(producto.registrar());
        System.out.println(cliente.mostrarDatos());
        System.out.println(cliente.registrar());
        System.out.println(proveedor.mostrarDatos());
        System.out.println(proveedor.registrar());
        System.out.println(empleado.mostrarDatos());
        System.out.println(empleado.registrar());
        System.out.println(ordenDeCompra.mostrarDatos());
        System.out.println(ordenDeCompra.registrar());
        System.out.println(tarjeta.mostrarDatos());
        System.out.println(tarjeta.registrar());
    }
}