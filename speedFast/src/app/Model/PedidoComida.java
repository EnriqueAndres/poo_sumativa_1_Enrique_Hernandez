package app.Model;

public class PedidoComida extends Pedido{

     public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm, String comida) {
        super(idPedido, direccionEntrega, distanciaKm);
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
    public void mostrarResumen() {
        System.out.println("PedidoComida #" + getIdPedido());
        super.mostrarResumen();
    
    }
}
