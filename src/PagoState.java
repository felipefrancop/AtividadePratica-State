/**
 * Estado: Pago
 * O pagamento foi confirmado e o pedido está aguardando envio.
 */
public class PagoState implements State {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Este pedido já foi pago!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Pedido despachado. Movido para estado: Enviado");
        order.setEstado(new EnviadoState());
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Não é possível entregar um pedido que ainda não foi enviado!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado. Reembolso será processado.");
        order.setEstado(new CanceladoState());
    }
    
    @Override
    public String getNomeEstado() {
        return "Pago";
    }
}

