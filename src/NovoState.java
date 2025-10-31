/**
 * Estado: Novo
 * O pedido foi criado, mas ainda não foi pago.
 */
public class NovoState implements State {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento registrado. Pedido movido para estado: Pago");
        order.setEstado(new PagoState());
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Não é possível enviar um pedido que ainda não foi pago!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Não é possível entregar um pedido que ainda não foi enviado!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado.");
        order.setEstado(new CanceladoState());
    }
    
    @Override
    public String getNomeEstado() {
        return "Novo";
    }
}

