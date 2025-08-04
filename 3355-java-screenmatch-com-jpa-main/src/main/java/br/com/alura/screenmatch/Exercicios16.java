package br.com.alura.screenmatch;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Exercicios16 {
    public static void main(String[] args) {

        List<String> stringList = Arrays.asList("10", "abc", "20", "30x");

        stringList.stream()
                .filter(s -> s.matches("[0-9]+"))
                .toList()
                .forEach(System.out::println);

        System.out.println(processaNumero(Optional.of(5))); // Saída: Optional[25]
        System.out.println(processaNumero(Optional.of(-3))); // Saída: Optional.empty
        System.out.println(processaNumero(Optional.empty())); // Saída: Optional.empty

        System.out.println(obterPrimeiroEUltimoNome("  João Carlos Silva   ")); // Saída: "João Silva"
        System.out.println(obterPrimeiroEUltimoNome("Maria   ")); // Saída: "Maria"

        System.out.println(ehPalindromo("socorram me subi no onibus em marrocos")); // Saída: true
        System.out.println(ehPalindromo("Java")); // Saída: false

        List<String> emails = Arrays.asList("TESTE@EXEMPLO.COM", "exemplo@Java.com ", "Usuario@teste.Com");
        System.out.println(converterEmails(emails));

        System.out.println(Mes.fevereiro.getDias()); // 28
        System.out.println(Mes.janeiro.getDias()); // 31


    }

    public static Optional<Integer> processaNumero(Optional<Integer> numero) {
        // Implementar aqui
        return numero
                .filter(n -> n > 0)
                .map(n -> n * n);
    }


    public static String obterPrimeiroEUltimoNome(String nomeCompleto) {
        // Implementar aqui
        String[] nomes = nomeCompleto.trim().split("\\s+");
        System.out.println(nomes[0]);
        if (nomes.length == 1){
            return "Apenas o Primeiro " + nomes[0];
        }else {
            int sobrenome = nomes.length -1;
            return "Primeiro e Ultimo " + nomes[0] + " " + nomes[sobrenome];
        }
    }

    public static boolean ehPalindromo(String palavra) {
        String palavra2 = palavra.trim().replace(" ", "");
        StringBuilder stringBuilder = new StringBuilder(palavra2);
        stringBuilder.reverse();
        String reverse = stringBuilder.toString();
        if (palavra2.equals(reverse)){
        return true;

        }
        return false;

    }

    public static List<String> converterEmails(List<String> emails) {
        // Implementar aqui
        return emails.stream()
                .map(e -> e.trim().toLowerCase())
                .collect(Collectors.toList());
    }

    public enum Mes {
        janeiro(31 ),
        fevereiro(28 ),
        março(31 );

        private final int dias;

        Mes(int dias) {
            this.dias = dias;
        }

        public int getDias(){
            return dias;
        }

    }
    public enum Moeda {
        DOLAR(5.10), EURO(5.50), REAL(1.0);

        private final double taxa;

        Moeda(double taxa) {
            this.taxa = taxa;
        }

        public double converterPara(double valorEmReais) {
            return valorEmReais / taxa;
        }
    }



}
