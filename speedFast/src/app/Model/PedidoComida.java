package app.Model;

import app.Interfaces.Cancelable;
import app.Interfaces.Despachable;


public class PedidoComida extends Pedido implements Despachable, Cancelable{

    private String repartidor;

    public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
        this.repartidor = "Sin repartidor";
    }

    //getter
    public String getRepartidor(){
        return this.repartidor;
    }


    @Override
    public double calcularTiempoEntrega() {
        double tiempoInicial = 15;
        double tiempoPorKm = 2;
        double tiempoTotal = tiempoInicial + (tiempoPorKm * getDistanciaKm());
        
        System.out.println("Tiempo estimado de entrega: " + tiempoTotal + " minutos");
        return tiempoTotal;
    }

    @Override
    public void asignarRepartidor(){
        System.out.println("Repartidor asignado: ");
    }

    public void asignarRepartidor(String repartidor){
        if (repartidor != null && !repartidor.isEmpty()){
            this.repartidor = repartidor;
        }else{
            this.repartidor = "Anonimo";
        }
        
    }

    
    @Override
    public void mostrarResumen() {
        System.out.println("PedidoComida #" + getIdPedido());
        super.mostrarResumen();
    }

    @Override
    public void despachar(){
        System.out.println("Pedido Comida despachado correctamente");
    }

    @Override
    public void cancelar() {
        System.out.println("Cancelando pedido comida #"+ getIdPedido() + "...");
    }
}
