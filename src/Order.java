/**
 * Classe Order (Context) que mantém uma referência ao estado atual
 * e delega as operações para o objeto de estado atual.
 */
public class Order {
    private State estado;
    private int id;
    private String descricao;
    
    /**
     * Construtor que cria um pedido no estado inicial (Novo).
     */
    public Order(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
        this.estado = new NovoState();
    }
    
    /**
     * Define o estado atual do pedido.
     * @param estado O novo estado do pedido.
     */
    public void setEstado(State estado) {
        this.estado = estado;
    }
    
    /**
     * Retorna o estado atual do pedido.
     * @return O estado atual.
     */
    public State getEstado() {
        return estado;
    }
    
    /**
     * Registra o pagamento do pedido.
     */
    public void pagar() {
        System.out.println("\n[Pedido #" + id + "] Tentando pagar...");
        estado.pagar(this);
    }
    
    /**
     * Despacha o pedido para o cliente.
     */
    public void enviar() {
        System.out.println("\n[Pedido #" + id + "] Tentando enviar...");
        estado.enviar(this);
    }
    
    /**
     * Confirma a entrega do pedido ao cliente.
     */
    public void entregar() {
        System.out.println("\n[Pedido #" + id + "] Tentando entregar...");
        estado.entregar(this);
    }
    
    /**
     * Cancela o pedido.
     */
    public void cancelar() {
        System.out.println("\n[Pedido #" + id + "] Tentando cancelar...");
        estado.cancelar(this);
    }
    
    /**
     * Exibe informações sobre o pedido.
     */
    public void exibirStatus() {
        System.out.println("Pedido #" + id + " - " + descricao);
        System.out.println("Estado atual: " + estado.getNomeEstado());
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public String getDescricao() {
        return descricao;
    }
}

