package Extra;
public class TesteAnimal {
    public static void main(String[] args) {
        Mamifero Camelo = new Mamifero("Camelo", 300, 4, "Amarelo", "Deserto", 16, "Resistente a altas temperaturas");
        Camelo.dadosMamifero();
        Camelo.dados();
       // Mamifero Camelo = new Mamifero()
        //Camelo.dadosMamifero();
        Peixe tubarao =  new Peixe("Tubarão Martelo", 300, 0, "Cinza", "Aquatico", 30, "Carnivoro");
        tubarao.dadosPeixe();
        tubarao.dados();
    }
    
    
}
