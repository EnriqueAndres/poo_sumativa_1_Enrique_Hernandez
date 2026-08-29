
package app.Model;

/**
 * PedidoEncomienda
 */
public class PedidoEncomienda extends Pedido{

    public PedidoEncomienda(int idPedido, String direccionEntrega, double distanciaKm, String encomienda) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public double calcularTiempoEntrega() {
        double tiempoInicial = 20;
        double tiempoPorKm = 1.5;
        int tiempoTotal = (int) Math.ceil(tiempoInicial + (tiempoPorKm * getDistanciaKm()));
        
        System.out.println("Tiempo estimado de entrega: " + tiempoTotal + " minutos");
        return tiempoTotal;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("PedidoEncomienda #" + getIdPedido());
        super.mostrarResumen();
    }
}