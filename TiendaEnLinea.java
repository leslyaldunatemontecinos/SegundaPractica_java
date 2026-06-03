public class TiendaEnLinea {
    public static void main(String[] args) {
        // VARIABLES DE LA TIENDA
        // Mensajes de la aplicación
        String mensajeBienvenida = "Bienvenido a nuestra tienda en línea, ";
        String mensajeConfirmacion = ", tu pedido ha sido confirmado";
        String mensajeRechazo = ", lamentablemente el artículo seleccionado está agotado";
        String mensajeMostrarTotal = "El total de tu compra es: $";

        // Variables de productos (agrega las tuyas a continuación)
        double precioLibro = 15.99;
        double precioCamiseta = 25.50;
        // 1. Nuevos productos agregados
        double precioPantalon = 25.99;
        double precioZapatos = 49.50;

        // Variables de clientes (agrega las tuyas a continuación)
        String cliente1 = "Ana";
        // 2. Nuevos clientes agregados
        String cliente2 = "Alex";
        String cliente3 = "Miguel";

        // Estado de pedidos (agrega las tuyas a continuación)
        boolean pedidoConfirmadoCliente1 = true; // Ana
        // 3. Estado de pedidos nuevos Alex y Miguel
        boolean pedidoConfirmadoCliente2 = true;
        boolean pedidoConfirmadoCliente3 = false; // para ver la disponibilidad

        // INTERACCIÓN DE LA APLICACIÓN
        System.out.println(mensajeBienvenida + cliente1); // Muestra "Bienvenido a nuestra tienda en línea, Ana"

        System.out.println("----------------------------");

        // 4. Interaccion Ana: Pidio un pantalon
        // Evaluamos el estado de su pedido con IF
        if (pedidoConfirmadoCliente1) {
            System.out.println(cliente1 + mensajeConfirmacion);
            System.out.println(mensajeMostrarTotal + String.format("%.2f", precioPantalon));
        } else {
            System.out.println(cliente1 + mensajeRechazo);
        }
        System.out.println("---------------------------");

        // 5. Interaccion Miguel: Pidio unos zapatos y un libro
        // Evaluamos el estado de su pedido con IF
        if (pedidoConfirmadoCliente3) {
            System.out.println(cliente3 + mensajeConfirmacion);
            double totalMiguel = precioPantalon + precioLibro;
            System.out.println(mensajeMostrarTotal + String.format("%.2f", totalMiguel));
        } else {
            System.out.println(cliente3 + mensajeRechazo);
        }
        System.out.println("----------------------");

        // 6. Interaccion Alex: Pidio 2 pares de zapatos, una camiseta y unos pantalones
        // if
        if (pedidoConfirmadoCliente2) {
            System.out.println(cliente2 + mensajeConfirmacion);
            double totalAlex = (precioZapatos * 2) + precioCamiseta + (precioPantalon * 2);
            System.out.println(mensajeMostrarTotal + String.format("%.2f", totalAlex));
        } else {
            System.out.println(cliente2 + mensajeRechazo);
        }
        System.out.println("------------------");

        // 7. Error de Miguel: le cobraron unos pantalones y una camiseta.
        // Imprimir un mensaje con su nuevo total calculando la diferencia entre el
        // pedido con error con su pedido actual.
        // Suponemos que su pedido correcto era un libro (15.99, pero cobraron mal

        double pedidoConError = precioLibro + precioPantalon + precioCamiseta;
        double pedidoActualCorrecto = precioLibro;
        // Calculamos la diferencia
        double diferencia = pedidoConError - pedidoActualCorrecto;

        // ** Aquí irán las declaraciones de impresión relacionadas con la interacción
        // del cliente ** //

        System.out.println("Notificacion para " + cliente3 + " : Hubo un error en tu cuenta.");
        System.out.println("Se te habia cobrado: $" + String.format("%.2f", pedidoConError));
        System.out.println("Tu nuevo total es: $" + String.format("%.2f", pedidoActualCorrecto));
        System.out.println("Se te reembolsara una diferencia de: $" + String.format("%.2f", diferencia));
    }
}