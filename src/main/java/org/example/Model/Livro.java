package org.example.Model;

public class Livro {
    private static int contador = 0;
    private int id;
    private String titulo;
    private String autor;
    private int ano;

    public Livro(){
        this.id = ++contador;
    }

    //getters
    public int getId(){
        return id;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getAutor(){
        return autor;
    }

    public int getAno(){
        return ano;
    }

    //setters
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public void setAno(int ano){
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nTítulo: " + titulo +
                "\nAutor: " + autor +
                "\nAno: " + ano + "\n";
    }
}
