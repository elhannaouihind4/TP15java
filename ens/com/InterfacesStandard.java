package ens.com;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class InterfacesStandard {
    public static void main(String[] args) {
        // Predicate : Test si un nombre est pair
        Predicate<Integer> estPair = n -> n % 2 == 0;
        System.out.println("8 est pair ? " + estPair.test(8));
        
        // Function : Double un nombre
        Function<Integer, Integer> doubler = n -> n * 2;
        System.out.println("Double de 6 : " + doubler.apply(6));
        
        // Consumer : Affiche un message
        Consumer<String> afficher = msg -> System.out.println("Message : " + msg);
        afficher.accept("programmation");
    }
}
