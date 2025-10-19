package facade;

import model.*;

public class ComboFacade {
    private Combo combo;

    /**
     * Cria um combo baseado no código fornecido
     * @param codigo número do combo (1, 2 ou 3)
     */
    public void criarCombo(int codigo) {
        switch (codigo) {
            case 1:
                // TODO: Criar Combo Master
                // Big Cheddar (R$ 18.00) + Coca-Cola (R$ 8.00) + Sundae (R$ 9.90)

                combo = new Combo(
                  new Burger("Big Cheddar", 18.00),
                  new Bebida("Coca-Cola", 8.00),
                  new Sobremesa("Sundae", 9.90)
                );
                break;
            case 2:
                // TODO: Criar Super Combo
                // Mega Bacon (R$ 16.00) + Guaraná (R$ 7.50) + Torta de Maçã (R$ 9.00)
                combo = new Combo(
                        new Burger("Mega Bacon", 16.00),
                        new Bebida("Guarana", 7.50),
                        new Sobremesa("Torta de Maca", 9.00)
                );
                break;
            case 3:
                // TODO: Criar Combo Kids
                // Mini Burger (R$ 12.00) + Suco Laranja (R$ 6.00) + Sorvete (R$ 4.90)
                combo = new Combo(
                        new Burger("Mini Burger", 12.00),
                        new Bebida("Suco Laranja", 6.00),
                        new Sobremesa("Sorvete", 4.90)
                );
                break;
            default:
                System.out.println("Código de combo inválido!");
                break;
        }
    }

    /**
     * Exibe todos os itens do combo
     */
    public void exibirItens() {
        if (combo == null) {
            System.out.println("Nenhum combo criado ainda!");
            return;
        }

        System.out.println("\n=== Detalhes do Pedido ===");
        // TODO: Exibir burger
        exibirItem("Burger", combo.getBurger());
        // TODO: Exibir bebida
        exibirItem("Bebida", combo.getBebida());
        // TODO: Exibir sobremesa
        exibirItem("Sobremesa", combo.getSobremesa());
        System.out.println("==========================");
    }
    public void exibirItem(String tipo, ItemCombo item){
        System.out.printf("%-12s: %s - R$ %.2f%n", tipo, item.getNome(), item.getPreco());
    }

    /**
     * Retorna o preço total do combo
     * @return preço total
     */
    public double getPrecoTotal() {
        // TODO: Retornar o preço total do combo
        // Dica: use combo.getPrecoTotal()
        return combo.getPrecoTotal(); // SUBSTITUIR
    }
}
