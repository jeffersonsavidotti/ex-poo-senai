package org.example;
import classes.Cachorro;

public class Main {
    public static void main(String[] args) {
        Cachorro dog1 = new Cachorro();
        dog1.setNome("Dog 1");
        dog1.setIdade(10);
        dog1.setRaca("Golden");
        System.out.println(dog1.getNome() + "\n"+dog1.getIdade() + "\n"+dog1.getRaca());

    }
}