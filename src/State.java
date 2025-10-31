/**
 * Interface State que define os métodos que cada estado deve implementar.
 * Cada estado pode realizar ações específicas e mudar o estado do pedido.
 */
public interface State {
    /**
     * Registra o pagamento do pedido.
     * @param order O pedido que está sendo pago.
     */
    void pagar(Order order);
    
    /**
     * Despacha o pedido para o cliente.
     * @param order O pedido que está sendo enviado.
     */
    void enviar(Order order);
    
    /**
     * Confirma a entrega do pedido ao cliente.
     * @param order O pedido que foi entregue.
     */
    void entregar(Order order);
    
    /**
     * Cancela o pedido.
     * @param order O pedido que está sendo cancelado.
     */
    void cancelar(Order order);
    
    /**
     * Retorna o nome do estado atual.
     * @return Nome do estado.
     */
    String getNomeEstado();
}

