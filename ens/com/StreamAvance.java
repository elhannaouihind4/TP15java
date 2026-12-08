package ens.com;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAvance {
    public static void main(String[] args) {
        List<String> mots = Arrays.asList("java", "python", "java", "c", "python", "java");
        
        // Compter les occurrences de chaque mot
        Map<String, Long> comptage = mots.stream()
            .collect(Collectors.groupingBy(m -> m, Collectors.counting()));
        
        System.out.println("Comptage : " + comptage);
        
        // Somme des longueurs des mots
        int sommeLongueurs = mots.stream()
            .mapToInt(String::length)
            .sum();
        
        System.out.println("Somme des longueurs : " + sommeLongueurs);
    }
}
