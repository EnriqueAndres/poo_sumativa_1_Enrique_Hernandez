package app;
import java.util.ArrayList;

import app.Model.*;
import app.Interfaces.Despachable;

public class Main{
    public static void main(String[] args) {
        
        PedidoHistorial historial = new PedidoHistorial();

        PedidoComida pedido1 = new PedidoComida(1, "Calle 123", 8);

        pedido1.mostrarResumen();
        pedido1.calcularTiempoEntrega();
        pedido1.asignarRepartidor();
        pedido1.asignarRepartidor("Enrique");
        pedido1.despachar();
        historial.registro(pedido1.getIdPedido());
        

        pedido1.cancelar();

        System.out.println("---------------------------");

        PedidoComida pedido2 = new PedidoComida(2, "Calle flor 34", 4);

        pedido2.mostrarResumen();
        pedido2.calcularTiempoEntrega();
        pedido2.asignarRepartidor();
        pedido2.asignarRepartidor("");
        pedido2.despachar();
        historial.registro(2);
     
        System.out.println("Historial");
        for (String i : historial.verHistorial()){
            
            System.err.println("- Pedido " + i);
        }
    }
}