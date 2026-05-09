package Extra;

public class Peixe extends Animal{
    private String caracteristica;

    public Peixe(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }
     public void dadosPeixe(){
        System.out.println("Relatorio Animal");

    }
}
