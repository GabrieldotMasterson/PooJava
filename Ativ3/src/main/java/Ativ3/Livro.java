/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ativ3;

/**
 *
 * @author aluno-ds
 */
import java.util.Scanner;
public class Livro {
    String autor;
    String titulo;
    String editora;
    String genero;
    int quantidade;
    int ano;    
    
    Scanner sc = new Scanner(System.in);
    
    public static void main(String args[]){
        
        
        
    }
    
    public void dados(String arg_autor, String arg_titulo, String arg_editora, String arg_genero, int arg_quantidade, int arg_ano ) {
        
        autor = arg_autor;
        titulo = arg_titulo;
        editora = arg_editora;
        genero = arg_genero;
        quantidade = arg_quantidade;
        ano = arg_ano;   
        
        System.out.println("+++++".repeat(100));
        System.out.println("OBJETO CRIADO");
        System.out.println("AUTOR: "+ autor );
        System.out.println("TITULO: " + titulo);
        System.out.println("EDITORA: " + editora);
        System.out.println("GENERO: "  + genero);
        System.out.println("PAGINAS: " + quantidade);
        System.out.println("ANO: "+ ano);
        System.out.println("-----".repeat(100));
    
    }
    
}
