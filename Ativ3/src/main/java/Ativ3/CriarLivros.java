/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ativ3;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author aluno-ds
 * 
 * 
 */
public class CriarLivros {
    
    
    public static void main(String args[]){
        ArrayList<Livro> livros = new ArrayList<Livro>();
        Scanner sc = new Scanner(System.in);
        while(true){
            
            System.out.println("Qual o  autor?");
            String autor = sc.nextLine();
            System.out.println("Qual o titulo?");
            String titulo = sc.nextLine();
            System.out.println("Qual  editora?");
            String editora = sc.nextLine();
            System.out.println("Qual o genero?");
            String genero = sc.nextLine();
            System.out.println("Qual a quantidade?");
            int quantidade = sc.nextInt();
            sc.nextLine();
            System.out.println("Qual o ano?");
            int ano = sc.nextInt();
            sc.nextLine();      
            
            Livro l = new Livro();
            l.dados(autor, titulo, editora, genero, quantidade, ano);
            livros.add(l);
            
            System.out.println("quer coninuar? S/N");
            String ler = sc.nextLine();
            
            if ("N".equals(ler)){
                break;
            }
            
        }
        
        System.out.println("******".repeat(100));
        for (int x = 0; x < livros.size(); x++){
            
            System.out.println("livro " + x+1 + " " + livros.get(x).titulo);
            
        }
        System.out.println("-----".repeat(100));
    }
}
