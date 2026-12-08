
package ens.com;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ComptageTodo {

    public static void main(String[] args) {

        try (Stream<Path> fichiers = Files.list(Path.of("src"))) {

            long totalTodo = fichiers
                .filter(p -> p.toString().endsWith(".java"))
                .flatMapToLong(p -> {

                    try (Stream<String> lignes = Files.lines(p)) {

                        return Stream.of(
                            lignes.filter(l -> l.contains("TODO")).count()
                        ).mapToLong(Long::longValue);

                    } catch (IOException e) {

                        return Stream.of(0L).mapToLong(Long::longValue);
                    }
                })
                .sum();

            System.out.println("Total de TODO : " + totalTodo);

        } catch (IOException e) {

            System.err.println("Erreur : " + e.getMessage());
        }
    }
}
