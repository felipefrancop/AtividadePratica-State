/**
 * Estado: Entregue
 * O pedido foi recebido pelo cliente.
 */
public class EntregueState implements State {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Este pedido já foi entregue!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Este pedido já foi entregue!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Este pedido já foi entregue!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Não é possível cancelar um pedido que já foi entregue!");
    }
    
    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}

