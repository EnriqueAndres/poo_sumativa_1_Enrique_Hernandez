package app;
import java.util.ArrayList;

import app.Model.*;;

public class Main{
    public static void main(String[] args) {
        
        ArrayList<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new PedidoComida(1, "Calle 123", 3, "Pizza"));

        pedidos.add(new PedidoEncomienda(2, "Avenida 456", 7, "Paquete"));

        pedidos.add(new PedidoExpress(3, "Calle 789", 4.9, "Documento"));

        for (Pedido pedido : pedidos) {
            pedido.mostrarResumen();
            pedido.calcularTiempoEntrega();
            System.out.println("-------------------------");
        }
    
    }
}