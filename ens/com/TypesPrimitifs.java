package ens.com;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

public class TypesPrimitifs {
    public static void main(String[] args) {
        // IntPredicate : Test si un int est positif
        IntPredicate estPositif = n -> n > 0;
        System.out.println("7 est positif ? " + estPositif.test(7));
        System.out.println("-9 est positif ? " + estPositif.test(-9));
        
        // IntUnaryOperator : Incrémente un int
        IntUnaryOperator incrementer = n -> n + 1;
        System.out.println("Incrément de 45 : " + incrementer.applyAsInt(45));
    }
}