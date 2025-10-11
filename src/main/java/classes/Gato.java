package classes;

public class Gato {
    private String nome;
    private int idade;
    private String raca;

    public Gato(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    public void mostrarDados () {
        System.out.println("Nome: " + nome + "\nIdade: " + idade + "\nRaca: " + raca);
    }
}
