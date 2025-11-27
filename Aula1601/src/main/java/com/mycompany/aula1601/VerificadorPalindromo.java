/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aula1601;

/**
 *
 * @author 1jean
 */
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.text.Normalizer;

public class VerificadorPalindromo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Verificador de Palíndromos (via Deque) ---");
        System.out.println("O programa aceita palavras, números, datas e frases.");
        System.out.print("Digite o texto para verificar: ");
        
        String input = scanner.nextLine();

        if (verificarPalindromo(input)) {
            System.out.println("✅ É UM PALÍNDROMO!");
        } else {
            System.out.println("❌ NÃO É UM PALÍNDROMO.");
        }

        scanner.close();
    }
    public static boolean verificarPalindromo(String textoOriginal) {
        String textoLimpo = limparTexto(textoOriginal);

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : textoLimpo.toCharArray()) {
            deque.add(c);
        }

        while (deque.size() > 1) {
            char inicio = deque.removeFirst();
            char fim = deque.removeLast();

            if (inicio != fim) {
                return false; 
            }
        }

        return true; 
    }

    private static String limparTexto(String texto) {
        String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);
        normalizado = normalizado.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
        return normalizado.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }
}
