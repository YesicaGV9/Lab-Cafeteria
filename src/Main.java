//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        // Menu
        String[] nombres   = {"Café americano", "Capuchino", "Jugo naranja", "Tostada", "Brownie"};
        double[] precios   = {3500, 5000, 4000, 4500, 6000};
        char[]   categorias = {'B', 'B', 'F', 'C', 'P'};

        int[] pedidoProducto = {0, 2, 1, 4, 0, 3};
        int[] pedidoCantidad = {2, 1, 3, 1, 1, 2};

        // Tarea 4 apertura
        double montoApertura = 0;

        do {
            if (montoApertura <= 0) {
                System.out.println("Monto inválido. Ingrese un monto mayor a $0.");
            }
            montoApertura = 50000;
        } while (montoApertura <= 0);

        System.out.println("Caja abierta con: $" + montoApertura);
        System.out.println("==========================================");


        int    pedidosProcesados   = 0;
        double totalRecaudado      = 0;
        double mayorValor          = 0;
        int    numeroPedidorMayor  = 0;
        int    inventarioBrownie   = 10;

        // tareas 1 - 2 - 3
        for (int i = 0; i < pedidoProducto.length; i++) {

            int    indice   = pedidoProducto[i];
            int    cantidad = pedidoCantidad[i];
            String nombre   = nombres[indice];
            double precio   = precios[indice];
            char   cat      = categorias[indice];

            System.out.println("\nPedido #" + (i + 1));
            System.out.println("Producto : " + nombre);
            System.out.println("Cantidad : " + cantidad);

            // Tarea 3
            if (indice == 4) {
                if (inventarioBrownie < cantidad) {
                    System.out.println("Producto agotado. No se procesa este pedido.");
                    continue;
                }
                inventarioBrownie -= cantidad;
            }


            String descripcionCategoria;
            switch (cat) {
                case 'B': descripcionCategoria = "Bebida caliente"; break;
                case 'F': descripcionCategoria = "Bebida fría";     break;
                case 'C': descripcionCategoria = "Comida";          break;
                case 'P': descripcionCategoria = "Postre";          break;
                default:  descripcionCategoria = "Sin categoría";   break;
            }
            System.out.println("Categoría: " + descripcionCategoria);

            double subtotal = precio * cantidad;
            System.out.printf("Subtotal : $%.0f%n", subtotal);

            // Tarea 2
            boolean aplicaDescuento = subtotal > 12000;
            double  totalPedido     = subtotal;

            if (aplicaDescuento) {
                double descuento = subtotal * 0.10;
                totalPedido = subtotal - descuento;
                System.out.printf("Descuento: -$%.0f (10%%)%n", descuento);
            } else {
                System.out.println("Descuento: No aplica");
            }

            System.out.printf("Total    : $%.0f%n", totalPedido);


            pedidosProcesados++;
            totalRecaudado += totalPedido;

            if (totalPedido > mayorValor) {
                mayorValor          = totalPedido;
                numeroPedidorMayor  = i + 1;
            }
        }

        // Tarea 5 Reporte de cierre
        System.out.println("------------------------------------------------");
        System.out.println("Reporte de Cierre");
        System.out.println("------------------------------------------------------");
        System.out.println("Pedidos procesados : " + pedidosProcesados);
        System.out.printf( "Total recaudado    : $%.0f%n", totalRecaudado);
        System.out.println("Pedido con mayor valor : #" + numeroPedidorMayor + " ($" + (int) mayorValor + ")");
    }
}