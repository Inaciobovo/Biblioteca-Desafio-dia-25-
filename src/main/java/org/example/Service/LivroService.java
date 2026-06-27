package org.example.Service;
import org.example.Model.Livro;
import java.util.ArrayList;
import java.util.Scanner;

public class LivroService {

    Scanner sc = new Scanner(System.in);
    private ArrayList<Livro> livros = new ArrayList<>();

    public void cadastrarLivro(){

        Livro novoLivro = new Livro();
        System.out.println("=== Tela de cadastro de livros === ");

        System.out.println("Digite o titulo do livro: ");
        String titulo = sc.nextLine();

            if(titulo.trim().isEmpty()){
                System.out.println("O titulo do livro nao pode estar vazio e nao pode conter espacoes em branco");
            }
            novoLivro.setTitulo(titulo);

        System.out.println("Digite o autor do Livro: ");
        String autor = sc.nextLine();
            if(autor.trim().isEmpty()){
                System.out.println("O autor do livro nao pode estar vazio e nao pode conter espacoes em branco");
            }
            novoLivro.setAutor(autor);

        System.out.println("Digite o ano do livro: ");
        int ano = sc.nextInt();
            if(ano < 1000 || ano > 2026){
                System.out.println("O ano deve ser uma data valida!");
            }
            novoLivro.setAno(ano);

            livros.add(novoLivro);
    }

    public void listarLivros(){
        System.out.println("Tela de listar livros");
        for(Livro livro: livros) {
            System.out.println(livro);
        }
    }

    public void bucarLivro(){
        System.out.println("=== CONSULTA DE LIVROS ===\n" +
                "ID DO LIVRO: ");
        int id = sc.nextInt();

        for(Livro livro: livros) {
            if(livro.getId() == id){
                System.out.println(livro);
            }
        }
    }

    public void removerLivro(){
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado!");
        }

        System.out.println("=== LIVROS CADASTRADOS ===");

        for(Livro livro: livros){
            System.out.println(
                    "ID: " + livro.getId()+
                    "\nTITULO: " + livro.getTitulo()  +
                    "\nAUTOR: " + livro.getAutor()
            );

            System.out.println("Digite o ID do livro que deseja remover: ");
            int id = sc.nextInt();

            Livro livroRemover = null;

            for (Livro Livro : livros){
                if(livro.getId() == id){
                    livroRemover = livro;
                    break;
                }else{
                    System.out.println("Livro nao encontrado");
                }
            }
        }
    }


}
