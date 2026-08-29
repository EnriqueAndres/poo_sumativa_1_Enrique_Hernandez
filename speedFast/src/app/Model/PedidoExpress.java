package app.Model;

public class PedidoExpress extends Pedido{
    public PedidoExpress(int idPedido, String direccionEntrega, double distanciaKm, String express) {
        super(idPedido, direccionEntrega, distanciaKm);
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
}
