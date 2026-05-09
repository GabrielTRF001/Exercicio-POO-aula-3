package Extra;

public class Peixe extends Animal {

    private String caracteristica;

    public Peixe(String nome, float comprimento, int numerodepatas,
                  String cor, String ambiente, float velocidadeMedia,
                  String caracteristica) {

        super(nome, comprimento, numerodepatas, cor, ambiente, velocidadeMedia);

        this.caracteristica = caracteristica;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    public void dadosPeixe() {
        dados(); // chama o método da classe Animal
        System.out.println("Caracteristica: " + caracteristica);
    }
}
