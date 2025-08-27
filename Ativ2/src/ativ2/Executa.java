/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ativ2;

/**
 *
 * @author aluno-ds
 */
import java.util.Scanner;
public class Executa {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
  
        System.out.println("diga o code");
        
        VerificarSenha vs = new VerificarSenha();
        int code = sc.nextInt();
        sc.nextLine();
        vs.code = code;
        
        if (vs.verifCode()){
           System.out.println("diga o senha");
           
           int senha = sc.nextInt();
           vs.senha = senha; 
           if (vs.vefifSenha()) {System.out.println("Entrouy");} 
            
        }
        
    }
    
}
