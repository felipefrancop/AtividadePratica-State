/**
 * Estado: Cancelado
 * O pedido foi cancelado.
 */
public class CanceladoState implements State {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Não é possível pagar um pedido cancelado!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Não é possível enviar um pedido cancelado!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Não é possível entregar um pedido cancelado!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Este pedido já foi cancelado!");
    }
    
    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
}

