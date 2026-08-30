package app.Model;

import app.Interfaces.Cancelable;
import app.Interfaces.Despachable;

public class PedidoExpress extends Pedido implements Despachable, Cancelable{

    private String repartidor;

    public PedidoExpress(int idPedido, String direccionEntrega, double distanciaKm, String express) {
        super(idPedido, direccionEntrega, distanciaKm);
        this.repartidor = "Sin repartidor";
    }

    @Override
    public double calcularTiempoEntrega() {
        double tiempoInicial = 10;
        double tiempoTotal = 0;

        if (getDistanciaKm() > 5) {
            tiempoTotal = tiempoInicial + 5;
        } else {
            tiempoTotal = tiempoInicial;
        }
        System.out.println("Tiempo estimado de entrega: " + tiempoTotal + " minutos");
        return tiempoTotal;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("PedidoExpress #" + getIdPedido());
        super.mostrarResumen();
    }

    @Override
    public void asignarRepartidor(){
        System.out.println("Buscando repartidor para entrega pedido express...");
    }

    public void asignarRepartidor(String repartidor){
        if (repartidor != null && !repartidor.isEmpty()){
            this.repartidor = repartidor;
        }else{
            this.repartidor = "Anonimo";
        }
    }

    @Override
    public void despachar(){
        System.out.println("Pedido express despachado correctamente");
    }

    @Override
    public void cancelar(){
        System.out.println("Cancelando pedido express #" + getIdPedido() +"...");
    }
}
