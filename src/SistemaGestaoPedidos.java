/**
 * Classe principal para demonstrar o uso do sistema de gestão de pedidos.
 */
public class SistemaGestaoPedidos {
    
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestão de Pedidos Online ===\n");
        
        // Criar um novo pedido
        Order pedido1 = new Order(1001, "Notebook Dell Inspiron 15");
        pedido1.exibirStatus();
        
        // Fluxo normal de um pedido
        System.out.println("\n--- Fluxo Normal de um Pedido ---");
        pedido1.pagar();
        pedido1.exibirStatus();
        
        pedido1.enviar();
        pedido1.exibirStatus();
        
        pedido1.entregar();
        pedido1.exibirStatus();
        
        // Tentativas de ações inválidas
        System.out.println("\n--- Tentativas de Ações Inválidas ---");
        pedido1.pagar(); // Tentar pagar um pedido já entregue
        pedido1.enviar(); // Tentar enviar um pedido já entregue
        
        // Pedido cancelado
        System.out.println("\n--- Pedido Cancelado ---");
        Order pedido2 = new Order(1002, "Mouse Logitech MX Master 3");
        pedido2.exibirStatus();
        
        pedido2.cancelar();
        pedido2.exibirStatus();
        
        // Tentativas de ações em pedido cancelado
        System.out.println("\n--- Tentativas de Ações em Pedido Cancelado ---");
        pedido2.pagar(); // Tentar pagar um pedido cancelado
        pedido2.enviar(); // Tentar enviar um pedido cancelado
        
        // Tentativas de ações inválidas no estado Novo
        System.out.println("\n--- Tentativas de Ações Inválidas no Estado Novo ---");
        Order pedido3 = new Order(1003, "Teclado Mecânico RGB");
        pedido3.exibirStatus();
        
        pedido3.enviar(); // Tentar enviar sem pagar
        pedido3.entregar(); // Tentar entregar sem enviar
    }
}

