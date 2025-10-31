# Sistema de Gestão de Pedidos Online - Padrão State

Este projeto implementa um sistema de gestão de pedidos online utilizando o **Padrão de Projeto State** (Design Pattern State).

## Estrutura do Projeto

```
Atividade pratica -State/
├── src/              # Código fonte (.java)
│   ├── State.java
│   ├── Order.java
│   ├── NovoState.java
│   ├── PagoState.java
│   ├── EnviadoState.java
│   ├── EntregueState.java
│   ├── CanceladoState.java
│   └── SistemaGestaoPedidos.java
├── bin/              # Arquivos compilados (.class)
│   └── *.class
└── README.md
```

### Classes Principais

- **`src/State.java`**: Interface que define os métodos que cada estado deve implementar (`pagar()`, `enviar()`, `entregar()`, `cancelar()`)

- **`src/Order.java`**: Classe Context que mantém a referência ao estado atual e delega as operações para o objeto de estado

### Estados Implementados

1. **`NovoState.java`**: Estado inicial do pedido (criado mas não pago)
   - Permite: pagar, cancelar
   - Bloqueia: enviar, entregar

2. **`PagoState.java`**: Pagamento confirmado, aguardando envio
   - Permite: enviar, cancelar
   - Bloqueia: pagar novamente, entregar

3. **`EnviadoState.java`**: Pedido despachado para o cliente
   - Permite: entregar
   - Bloqueia: pagar, enviar novamente, cancelar

4. **`EntregueState.java`**: Pedido recebido pelo cliente (estado final)
   - Bloqueia: todas as ações (estado final)

5. **`CanceladoState.java`**: Pedido cancelado (estado final)
   - Bloqueia: todas as ações (estado final)

### Classe de Demonstração

- **`src/SistemaGestaoPedidos.java`**: Classe principal com exemplos de uso do sistema

## Fluxo de Estados

```
[Novo] → pagar() → [Pago] → enviar() → [Enviado] → entregar() → [Entregue]
   ↓                                                    ↓
cancelar()                                           (estado final)
   ↓
[Cancelado]
(estado final)
```

## Como Compilar e Executar

### Compilação

Compile todos os arquivos `.java` da pasta `src` e salve os arquivos `.class` na pasta `bin`:

**No Windows (PowerShell ou CMD):**
```bash
javac -d bin src\*.java
```

**No Linux/Mac:**
```bash
javac -d bin src/*.java
```

### Execução

Execute o programa a partir da pasta raiz do projeto:

**No Windows (PowerShell ou CMD):**
```bash
java -cp bin SistemaGestaoPedidos
```

**No Linux/Mac:**
```bash
java -cp bin SistemaGestaoPedidos
```

**Alternativa:** Você também pode navegar até a pasta `bin` e executar diretamente:
```bash
cd bin
java SistemaGestaoPedidos
```

## Características do Padrão State

- **Encapsulamento**: Cada estado encapsula seu próprio comportamento
- **Polimorfismo**: Diferentes estados podem ter comportamentos diferentes para as mesmas operações
- **Extensibilidade**: Fácil adicionar novos estados sem modificar o código existente
- **Manutenibilidade**: Código organizado e fácil de manter

## Exemplo de Uso

```java
// Criar um novo pedido
Order pedido = new Order(1001, "Produto XYZ");
pedido.exibirStatus(); // Estado: Novo

// Processar o pedido
pedido.pagar();        // Estado: Pago
pedido.enviar();       // Estado: Enviado
pedido.entregar();     // Estado: Entregue

// Tentativas inválidas são bloqueadas
pedido.pagar();        // Erro: pedido já entregue
```

