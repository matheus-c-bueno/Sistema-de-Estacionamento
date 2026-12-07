import java.awt.Font;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaEstacionamento extends JFrame {

    // Componentes da tela
    JLabel lblTitulo = new JLabel("Sistema de Estacionamento");
    JLabel lblNome = new JLabel("Nome: ");
    JTextField txtNome = new JTextField();
    JLabel lblVeiculo = new JLabel("Veículo: ");
    JTextField txtVeiculo = new JTextField();
    JLabel lblPatio = new JLabel("Pátio: ");
    JTextField txtPatio = new JTextField();
    JLabel lblEstacionamento = new JLabel("Estacionamento: ");
    JTextField txtEstacionamento = new JTextField();
    JLabel lblBuscar = new JLabel("Busca: ");
    JTextField txtBuscar = new JTextField();
    JButton btnSalvar = new JButton("Salvar");
    JButton btnAlterar = new JButton("Alterar");
    JButton btnExcluir = new JButton("Exlcuir");
    JButton btnLimpar = new JButton("Limpar");
    JButton btnBuscar = new JButton("Buscar");

    String[] colunas = {"ID", "Nome", "Veículo", "Pátio", "Estacionamento"};
    DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
        public boolean isCellEditable(int linha, int coluna) {
            return false; 
        }
    };

    JTable tabela = new JTable(modelo);
    JScrollPane rolagem = new JScrollPane(tabela);

    EstacionamentoDAO dao = new EstacionamentoDAO();
    int idSelecionado = 0;

    public TelaEstacionamento() {
        setTitle("Sistema Estacionamento");
        setSize(640, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));

        lblTitulo.setBounds(    20, 15, 590, 25);
        lblNome.setBounds(    20, 55,  90, 25);
        txtNome.setBounds(   110, 55, 180, 25);
        lblVeiculo.setBounds(330, 55,  80, 25);
        txtVeiculo.setBounds(400, 55, 180, 25);
        lblPatio.setBounds(     20, 90,  90, 25);
        txtPatio.setBounds(    110, 90, 180, 25);
        lblEstacionamento.setBounds(330, 90, 120, 25);
        txtEstacionamento.setBounds(450, 90, 130, 25);
        lblBuscar.setBounds(20, 390, 90, 25);
        txtBuscar.setBounds(110, 390, 340, 25);
        btnBuscar.setBounds(470, 386, 100, 30);
        btnSalvar.setBounds(20, 130, 100, 30);
        btnAlterar.setBounds(130, 130, 100, 30);
        btnExcluir.setBounds(240, 130, 100, 30);
        btnLimpar.setBounds(350, 130, 100, 30);
        rolagem.setBounds(20, 175, 580, 185);

        add(lblTitulo);
        add(lblNome);
        add(txtNome);
        add(lblVeiculo);
        add(txtVeiculo);
        add(lblPatio);
        add(txtPatio);
        add(lblEstacionamento);
        add(txtEstacionamento);
        add(lblBuscar);
        add(txtBuscar);
        add(btnBuscar);
        add(btnSalvar);
        add(btnAlterar);
        add(btnExcluir);
        add(btnLimpar);
        add(rolagem);

        tabela.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(120);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(120);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(70);

        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limpar());
        btnBuscar.addActionListener(e -> buscar());
        tabela.getSelectionModel().addListSelectionListener(e -> selecionar());

        carregarTabela();
    }

    private void carregarTabela() {
        try {
            modelo.setRowCount(0);
            List<Estacionamento> estacionamentos = dao.listar();
            for (Estacionamento e : estacionamentos) {
                modelo.addRow(new Object[] {
                    e.getId(), e.getNome(), e.getVeiculo(), e.getPatio(), e.getEstacionamento()
                });
            }
        } catch (SQLException erro) {
            mostrarErro(erro);
        }
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            idSelecionado = (int) modelo.getValueAt(linha, 0);
            txtNome.setText(modelo.getValueAt(linha, 1).toString());
            txtVeiculo.setText(modelo.getValueAt(linha, 2).toString());
            txtPatio.setText(modelo.getValueAt(linha, 3).toString());
            txtEstacionamento.setText(modelo.getValueAt(linha, 4).toString());
        }
    }

    private Estacionamento lerCampos() {
        try {
            String nome = txtNome.getText().trim();
            String veiculo = txtVeiculo.getText().trim();
            String patio = txtPatio.getText().trim();
            String estacionamento = txtEstacionamento.getText().trim();

            if(nome.isEmpty() || veiculo.isEmpty() || patio.isEmpty() || estacionamento.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todas as informações.");
                return null;
            }
            return new Estacionamento(idSelecionado, nome, veiculo, patio, estacionamento);
        } catch (NumberFormatException erro) { return null; }
    }

    private void salvar() {
        Estacionamento e = lerCampos();
        if (e == null) return;
        try {
            dao.inserir(e);
            carregarTabela();
            limpar();
        } catch (SQLException erro) {
            mostrarErro(erro);
        }
    }

    private void alterar() {
        if (idSelecionado == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro de estacionamento na tela.");
            return;
        }

        Estacionamento e = lerCampos();
        if (e == null) return;
        try {
            dao.atualizar(e);
            carregarTabela();
            limpar();
        } catch (SQLException erro) {
            mostrarErro(erro);
        }
    }

    private void excluir() {
        if (idSelecionado == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro de estacionamento na tela.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Exluir este registro?", 
            "Confirmar", JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            try {
                dao.excluir(idSelecionado);
                carregarTabela();
                limpar();

            } catch (SQLException erro) {
                mostrarErro(erro);
            }
        }
    }

    private void buscar() {
        String trecho = txtBuscar.getText().trim();

        try {
            modelo.setRowCount(0);
            List<Estacionamento> estacionamentos = dao.buscar(trecho);

            if (estacionamentos == null || estacionamentos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum registro encontrado");
                return;
            }

            for (Estacionamento e : estacionamentos) {
                modelo.addRow(new Object[] {
                    e.getId(), e.getNome(), e.getVeiculo(), e.getPatio(), e.getEstacionamento()
                });
            }
        } catch (SQLException erro) {
            mostrarErro(erro);
        }
        
    }

    private void limpar() {
        idSelecionado = 0;
        txtNome.setText("");
        txtVeiculo.setText("");
        txtPatio.setText("");
        txtEstacionamento.setText("");
        txtBuscar.setText("");
        tabela.clearSelection();
        carregarTabela();
    }

    private void mostrarErro(SQLException erro) {
        JOptionPane.showMessageDialog(this, "Erro no banco de dados: \n" + erro.getMessage());
    }

    public static void main(String args[]) {
        TelaEstacionamento tela = new TelaEstacionamento();
        tela.setVisible(true);
    }

}
