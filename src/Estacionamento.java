public class Estacionamento {
    private int id;
    private String nome;
    private String veiculo;
    private String patio;
    private String estacionamento;

    public Estacionamento(int id, String nome, String veiculo, String patio, String estacionamento) {
        this.id = id;
        this.nome = nome;
        this.veiculo = veiculo;
        this.patio = patio;
        this.estacionamento = estacionamento;
    }

    // getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getVeiculo() { return veiculo; }
    public String getPatio() { return patio; }
    public String getEstacionamento() { return estacionamento; }

    // setters
    public void setNome(String nome) { this.nome = nome; }
    public void setVeiculo(String veiculo) { this.veiculo = veiculo; }
    public void setPatio(String patio) { this.patio = patio; }
    public void setEstacionamento(String estacionamento) { this.estacionamento = estacionamento; }
}
