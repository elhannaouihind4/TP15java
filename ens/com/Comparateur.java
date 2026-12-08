package ens.com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Personne {
    private String nom;
    private int age;
    
    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    
    public String getNom() { return nom; }
    public int getAge() { return age; }
    
    @Override
    public String toString() {
        return nom + " (" + age + ")";
    }
}

public class Comparateur {
    public static void main(String[] args) {
        List<Personne> personnes = Arrays.asList(
            new Personne("Hind", 20),
            new Personne("Reda", 25),
            new Personne("Youssef", 33)
        );
        
        // Trier par âge, puis par nom
        Comparator<Personne> comparateur = Comparator
            .comparingInt(Personne::getAge)
            .thenComparing(Personne::getNom);
        
        personnes.sort(comparateur);
        System.out.println(personnes);
    }
}