import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MenuEstacionamento {
    
    static Scanner teclado = new Scanner(System.in);
    static EstacionamentoDAO dao = new EstacionamentoDAO();

    public static void main(String args[]) {
        int opcao;

        do {
            System.out.println();
            System.out.println("=== SISTEMA DE ESTACIONAMENTO ===");
            System.out.println("1 - Cadastrar   2 - Listar   3 - Alterar   4 - Excluir   5 - Buscar   0 - Sair");
            opcao = lerInteiro("Opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        alterar();
                        break;
                    case 4:
                        excluir();
                        break;
                    case 5:
                        buscar();
                        break;
                    case 0:
                        System.out.println("Fim do programa.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                } 
            } catch (SQLException erro) {
                System.out.println("Erro no banco de dados: " + erro.getMessage());
            }
        } while (opcao != 0);
    }

    static void cadastrar() throws SQLException {
        String nome = lerTexto("Nome: ");
        String veiculo = lerTexto("Veículo: ");
        String patio = lerTexto("Pátio: ");
        String estacionamento = lerTexto("Estacionamento: ");

        Estacionamento e = new Estacionamento (0, nome, veiculo, patio, estacionamento);
        dao.inserir(e);
        System.out.println("Estacionamento registrado!");
    }

    static void listar() throws SQLException {
        List<Estacionamento> estacionamentos = dao.listar();
        System.out.printf("%-4s %-9s %-28s %10s %8s%n", 
                "ID", "Nome", "Veículo", "Pátio", "Estacionamento");
        for (Estacionamento e : estacionamentos) {
            System.out.printf("%-4s %-9s %-28s %10s %8s%n", 
                    e.getId(), e.getNome(), e.getVeiculo(), e.getPatio(), e.getEstacionamento());
        }
    }

    static void alterar() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String nome = lerTexto("Novo Nome: ");
        String veiculo = lerTexto("Novo Veículo: ");
        String patio = lerTexto("Novo Pátio: ");
        String estacionamento = lerTexto("Novo Estacionamento: ");

        Estacionamento e = new Estacionamento(id, nome, veiculo, patio, estacionamento);
        if (dao.atualizar(e) > 0) {
            System.out.println("Estacionamento Alterado!");
        } else {
            System.out.println("Nenhum estacionamento com o ID " + id + ".");
        }
    }

    static void excluir() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String resposta = lerTexto("Confirma a exclusão (S/N)? ");
        if (resposta.equalsIgnoreCase("S")) {
            if (dao.excluir(id) > 0) {
                System.out.println("Estacionamento excluído.");
            } else {
                System.out.println("Nenhum estacionamento com o ID " + id + ".");
            }
        }
    }

    static void buscar() throws SQLException {
        String trecho = lerTexto("Busca: ");
        List<Estacionamento> estacionamentos = dao.buscar(trecho);

        if (estacionamentos == null) {
            System.out.println("Estacionamento não encontrado.");
            return;
        }
        
        System.out.printf("%-4s %-9s %-28s %10s %8s%n", 
                "ID", "Nome", "Veículo", "Pátio", "Estacionamento");
        for (Estacionamento e : estacionamentos) {
            System.out.printf("%-4s %-9s %-28s %10s %8s%n", 
                    e.getId(), e.getNome(), e.getVeiculo(), e.getPatio(), e.getEstacionamento());
        }
    }

    static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return teclado.nextLine().trim();
    }

    static int lerInteiro(String pergunta) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(pergunta));
            } catch (NumberFormatException erro ) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }
}
