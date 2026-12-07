import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {
   public static void main(String[] args) {
      try (Connection conexao = Conexao.getConexao()) {
         System.out.println("Conectado ao banco estacionamento_banco!");
      } catch (SQLException erro) {
         System.out.println("Falha na conexão: " + erro.getMessage());
      }
   }
}