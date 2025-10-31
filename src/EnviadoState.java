/**
 * Estado: Enviado
 * O pedido foi despachado para o cliente.
 */
public class EnviadoState implements State {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Este pedido já foi pago e enviado!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Este pedido já foi enviado!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Entrega confirmada! Pedido movido para estado: Entregue");
        order.setEstado(new EntregueState());
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Não é possível cancelar um pedido que já foi enviado!");
    }
    
    @Override
    public String getNomeEstado() {
        return "Enviado";
    }
}

