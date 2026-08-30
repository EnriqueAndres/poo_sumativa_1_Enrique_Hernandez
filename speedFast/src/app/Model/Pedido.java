package app.Model;

public abstract class Pedido {

    private int idPedido;
    private String direccionEntrega;
    private double distanciaKm;

    public Pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
    }
    //getters
    public int getIdPedido() {
        return idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    //metodo
    public void mostrarResumen(){
        System.out.println("Dirección de Entrega: " + direccionEntrega + ", Distancia: " + distanciaKm + " km");
    }

    public void asignarRepartidor(){}

    public void asignarRepartidor(String nombre){
        System.out.println(nombre);
    }

    //metodo abstracto
    public abstract double calcularTiempoEntrega();

    
}
