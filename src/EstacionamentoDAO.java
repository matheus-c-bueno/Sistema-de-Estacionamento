import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstacionamentoDAO {
    
    public void inserir(Estacionamento e) throws SQLException {
        String sql = "INSERT INTO estacionamento (nome, veiculo, patio, estacionamento) VALUES ( ?, ?, ?, ?)";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, e.getNome());
                ps.setString(2, e.getVeiculo());
                ps.setString(3, e.getPatio());
                ps.setString(4, e.getEstacionamento());
                ps.executeUpdate();
            }
    }

    public List<Estacionamento> listar() throws SQLException {
        String sql = "SELECT id, nome, veiculo, patio, estacionamento FROM estacionamento ORDER BY id";
        List<Estacionamento> lista = new ArrayList<>();
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                Estacionamento e = new Estacionamento(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("veiculo"),
                    rs.getString("patio"),
                    rs.getString("estacionamento"));
                lista.add(e);
                }
            }
        return lista;
    }

    public int atualizar(Estacionamento e) throws SQLException {
        String sql = "UPDATE estacionamento SET nome = ?, veiculo = ?, patio = ?, estacionamento = ? WHERE id = ?";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, e.getNome());
                ps.setString(2, e.getVeiculo());
                ps.setString(3, e.getPatio());
                ps.setString(4, e.getEstacionamento());
                ps.setInt(5, e.getId());
                return ps.executeUpdate();
            }
    }

    public int excluir(int id) throws SQLException {
        String sql = "DELETE FROM estacionamento WHERE id = ?";
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate();
            }
    }

    public List<Estacionamento> buscar(String trecho) throws SQLException {
        String sql = "SELECT id, nome, veiculo, patio, estacionamento FROM estacionamento WHERE nome LIKE ? OR veiculo LIKE ? OR patio LIKE ? OR estacionamento LIKE ?";
        List<Estacionamento> estacionamentos = new ArrayList<>();

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, "%" + trecho + "%");
                ps.setString(2, "%" + trecho + "%");
                ps.setString(3, "%" + trecho + "%");
                ps.setString(4, "%" + trecho + "%");

                try (ResultSet rs = ps.executeQuery()) {
                    while(rs.next()) {
                        Estacionamento e = new Estacionamento (
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("veiculo"),
                            rs.getString("patio"),
                            rs.getString("estacionamento"));
                        estacionamentos.add(e);
                    }
                }
            }
        if (estacionamentos.isEmpty()) {
            return null;
        }
        return estacionamentos;
    }
}
