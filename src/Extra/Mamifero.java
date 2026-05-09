package Extra;

public class Mamifero extends Animal {

    private String alimento;

    public Mamifero(String nome, float comprimento, int numerodepatas,
                    String cor, String ambiente, float velocidadeMedia,
                    String alimento) {

        super(nome, comprimento, numerodepatas, cor, ambiente, velocidadeMedia);

        this.alimento = alimento;
    }

    public String getAlimento() {
        return alimento;
    }

    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }

    public void dadosMamifero() {
        dados(); // método da classe Animal
        System.out.println("Alimento: " + alimento);
    }
}