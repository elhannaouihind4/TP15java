package ens.com;

public class TestLambda {
    public static void main(String[] args) {
        // Lambda pour l'addition
        Calculateur addition = (a, b) -> a + b;
        
        // Lambda pour la multiplication
        Calculateur multiplication = (a, b) -> a * b;
        
        System.out.println("Addition : " + addition.calculer(5, 3));
        System.out.println("Multiplication : " + multiplication.calculer(5, 3));
    }
}

