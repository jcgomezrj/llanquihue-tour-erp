package cl.duoc.llanquihuetourerp.ui;

import cl.duoc.llanquihuetourerp.model.Comunas;
import cl.duoc.llanquihuetourerp.model.Direccion;
import cl.duoc.llanquihuetourerp.model.Rut;

public class Main {
    public static void main(String[] args) {

        // Pruebas
        Direccion direccion = new Direccion(
                "Santa Julia",
                488,
                "A",
                Comunas.NUNOA
        );
        System.out.println(direccion);

        Rut rut = new Rut(
                16019943,
                '1'
        );
        System.out.println(rut);

    }
}
