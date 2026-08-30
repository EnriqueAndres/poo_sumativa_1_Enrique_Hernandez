package app.Model;

import app.Interfaces.Rastreable;
import java.util.List;
import java.util.ArrayList;

public class PedidoHistorial implements Rastreable {
  
    private List<String> registros = new ArrayList<>();

    public void registro(int idPedido){
        String idCambio = String.valueOf(idPedido);
        registros.add(idCambio);
    }

    @Override
    public List<String> verHistorial(){
        return new ArrayList<>(this.registros);
    }
}
