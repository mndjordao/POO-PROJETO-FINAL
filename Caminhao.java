public class Caminhao extends Veiculo{
    private String tipoCarroceria; // bau, sider, graneleiro, caçamba 
    private String tipoCaminhao; // vuc, toco, truck, bitruck
    private String  tipoCabine;  // simples, leito
    private int cargaAtual; // toneladas do caminhao sem carga
    private int capacidadeCarga;    // toneladas suportadas

    public Caminhao(String marca, String modelo, int ano, String cor, double preco,
        String tipoCarroceria, String tipoCaminhao, String tipoCabine, int cargaAtual, int capacidadeCarga) {

        super(marca, modelo, ano, cor, preco);
        this.tipoCarroceria = tipoCarroceria;
        this.tipoCaminhao = tipoCaminhao;
        this.tipoCabine = tipoCabine;
        this.cargaAtual = cargaAtual;
        this.capacidadeCarga = capacidadeCarga;
    }

public void carregar(int peso) throws SobreCargaException {
    if (this.cargaAtual + peso > this.capacidadeCarga) {
        throw new SobreCargaException(
            "Não é possível carregar. O peso excede a capacidade máxima (" + this.capacidadeCarga + "t). " +
            "Carga atual: " + this.cargaAtual + "t, Tentativa de adicionar: " + peso + "t."
        );
    } 
    
    this.cargaAtual += peso;
    System.out.println(peso + " toneladas carregadas. Carga atual: " + this.cargaAtual + " toneladas.");
}

    // Getters e Setters
    public String getTipoCarroceria() {
        return tipoCarroceria;
    }
    public String getTipoCaminhao() {
        return tipoCaminhao;
    }
    public String getTipoCabine() {
        return tipoCabine;
    }
    public int getCargaAtual() {
        return cargaAtual;
    }
    public int getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setTipoCarroceria(String tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }
    public void setTipoCaminhao(String tipoCaminhao) {
        this.tipoCaminhao = tipoCaminhao;
    }
    public void setTipoCabine(String tipoCabine) {
        this.tipoCabine = tipoCabine;
    }
    public void setCargaAtual(int cargaAtual) {
        this.cargaAtual = cargaAtual;
    }
    public void setCapacidadeCarga(int capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }


    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tipo de carroceria "+tipoCarroceria);
        System.out.println("Tipo de caminhão "+tipoCaminhao);
        System.out.println("Tipo de cabine "+tipoCabine);
        System.out.println("Capacidade de carga "+capacidadeCarga);

    }
}