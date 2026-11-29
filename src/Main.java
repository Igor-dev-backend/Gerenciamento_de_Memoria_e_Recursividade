import java.util.HashMap;
import java.util.Map;
public class Main {
    static class Caixa {
        int valor;
        Caixa(int valor) {
            this.valor = valor;
        }
    }
    static int fatorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * fatorial(n - 1);
    }
    static int fatorialComRastro(int n, int nivel) {
        String espaco = "  ".repeat(nivel);
        System.out.println(espaco + "-> fatorial(" + n + ") entrou na pilha");
        if (n <= 1) {
            System.out.println(espaco + "<- caso base! devolve 1");
            return 1;
        }
        int resultado = n * fatorialComRastro(n - 1, nivel + 1);
        System.out.println(espaco + "<- fatorial(" + n + ") devolve " + resultado);
        return resultado;
    }
    static void mexerNoPrimitivo(int numero) {
        numero = 99;
    }
    static void mexerNoObjeto(Caixa caixa) {
        caixa.valor = 99;
    }
    static int profundidade = 0;
    static void semCasoBase() {
        profundidade++;
        semCasoBase();
    }
    static long chamadas = 0;
    static long fibLento(int n) {
        chamadas++;
        if (n < 2) {
            return n;
        }
        return fibLento(n - 1) + fibLento(n - 2);
    }
    static long fibRapido(int n, Map<Integer, Long> guardados) {
        chamadas++;
        if (n < 2) {
            return n;
        }
        if (guardados.containsKey(n)) {
            return guardados.get(n);
        }
        long resultado = fibRapido(n - 1, guardados) + fibRapido(n - 2, guardados);
        guardados.put(n, resultado);
        return resultado;
    }
    public static void main(String[] args) {
        System.out.println("=== 1. Fatorial recursivo ===");
        System.out.println("fatorial(5) = " + fatorial(5));
        System.out.println("\n=== 2. Vendo a pilha trabalhar ===");
        fatorialComRastro(4, 0);
        System.out.println("\n=== 3. Stack vs Heap ===");
        int numero = 10;
        Caixa caixa = new Caixa(10);
        mexerNoPrimitivo(numero);
        mexerNoObjeto(caixa);
        System.out.println("numero depois: " + numero);
        System.out.println("caixa.valor depois: " + caixa.valor);
        System.out.println("\n=== 4. Estourando a pilha ===");
        try {
            semCasoBase();
        } catch (StackOverflowError erro) {
            System.out.println("Pilha estourou com " + profundidade + " chamadas!");
        }
        System.out.println("\n=== 5. Recursão lenta vs rápida ===");
        chamadas = 0;
        long lento = fibLento(30);
        System.out.println("fibLento(30) = " + lento + " | chamadas: " + chamadas);
        chamadas = 0;
        long rapido = fibRapido(30, new HashMap<>());
        System.out.println("fibRapido(30) = " + rapido + " | chamadas: " + chamadas);
    }
}