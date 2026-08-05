package com.mycompany.funcaorecursiva;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {

    private static ArrayList<Integer> primos = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        int n = getNum();

        try {
            System.out.println("Recursiva:");
            for (int i = 0; i <= n; i++) {
                System.out.print("fib(" + i + ") = " + fibonacciRecursiva(i) + "; ");
            }

            System.out.println("\n\nLinear:");
            for (int i = 0; i <= n; i++) {
                System.out.print("fib(" + i + ") = " + fibonacciLinear(i) + "; ");
            }

            System.out.println("\n\nN° Primo Recursiva:");
            numPrimoRecursiva(n);
            System.out.println("P(" + n + "):" + primos);
            primos.clear();

            System.out.println("\nN° Primo Linear:");
            numPrimoLinear(n);
            System.out.println("P(" + n + "):" + primos);
            primos.clear();
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }

    private static int getNum() throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            try {
                System.out.print("Informe um n°: ");
                int num = Integer.parseInt(bf.readLine());
                if (num <= 1) {
                    System.out.println("N° deve ser maior que 1");
                    continue;
                }
                return num;

            } catch (NumberFormatException e) {
                System.out.println("N° inválido");
            }
        }
    }

    private static int fibonacciRecursiva(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Número inválido");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int anteriorMenor = n - 2;
        int anteriorMaior = n - 1;
        return fibonacciRecursiva(anteriorMenor) + fibonacciRecursiva(anteriorMaior);
    }

    private static int fibonacciLinear(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Número inválido");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int anterior1 = 0;
        int anterior2 = 1;
        for (int i = 2; i <= n; i++) {
            int soma = anterior1 + anterior2;
            anterior1 = anterior2;
            anterior2 = soma;
        }
        return anterior2;
    }

    private static void numPrimoRecursiva(int n) {
        boolean primo = true;
        if (n <= 1) {
            throw new IllegalArgumentException("Número inválido");
        }
        if (n == 2) {
            primos.add(n);
            return;
        }

        numPrimoRecursiva(n - 1);
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                primo = false;
            }
        }
        if (primo) {
            primos.add(n);
        }
    }

    private static void numPrimoLinear(int n) {
        if (n <= 1) {
            throw new IllegalArgumentException("Número inválido");
        }

        for (int anteriorDeN = 2; anteriorDeN <= n; anteriorDeN++) {
            boolean primo = true;
            for (int i = 2; i < anteriorDeN; i++) {
                if (anteriorDeN % i == 0) {
                    primo = false;
                }
            }

            if (primo) {
                primos.add(anteriorDeN);
            }
        }
    }
}
