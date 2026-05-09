public class Animal{   
    private String Nome;
    private float comprimento;
    private int numerodepatas;
    private String cor;
    private String ambiente;
    private float velocidadeMedia;
    public Animal(){
    }
    public Animal(String nome, float comprimento, int numerodepatas, String cor, String ambiente,
            float velocidadeMedia) {
        Nome = nome;
        this.comprimento = comprimento;
        this.numerodepatas = numerodepatas;
        this.cor = cor;
        this.ambiente = ambiente;
        this.velocidadeMedia = velocidadeMedia;
    }
    public String getNome() {
        return Nome;
    }
    public void setNome(String nome) {
        Nome = nome;
    }
    public float getComprimento() {
        return comprimento;
    }
    public void setComprimento(float comprimento) {
        this.comprimento = comprimento;
    }
    public int getNumerodepatas() {
        return numerodepatas;
    }
    public void setNumerodepatas(int numerodepatas) {
        this.numerodepatas = numerodepatas;
    }
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }
    public String getAmbiente() {
        return ambiente;
    }
    public void setAmbiente(String ambiente) {
        this.ambiente = ambiente;
    }
    public float getVelocidadeMedia() {
        return velocidadeMedia;
    }
    public void setVelocidadeMedia(float velocidadeMedia) {
        this.velocidadeMedia = velocidadeMedia;
    }
    public void dados(){
        System.out.println("Relatorio Animal");

    }
    
}
