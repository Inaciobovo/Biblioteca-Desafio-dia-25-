package org.example;
import org.example.Service.LivroService;
import org.example.Service.LivroService.*;
import org.example.Model.Livro;

import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LivroService livroService = new LivroService();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("=========================\n" +
                    " == MENU DA BIBLIOTECA ==\n" +
                    "" +
                    "1 - Cadastrar livro\n" +
                    "2 - Listar livros\n" +
                    "3 - Buscar livro por ID\n" +
                    "4 - Remover livro\n" +
                    "0 - Sair\n" +
                    "=========================");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    livroService.cadastrarLivro();
                    System.out.println("Livro cadastrado com sucesso!");
                    break;

                case 2:
                    livroService.listarLivros();
                    System.out.println("Esses sao os livros atuais");
                    break;

                case 3:
                    livroService.bucarLivro();
                    break;

                case 4:
                    livroService.removerLivro();
                    System.out.println("Livro removido com sucesso!");
            }

        }
    }
}





