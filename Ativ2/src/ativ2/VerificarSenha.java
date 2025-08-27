/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ativ2;

/**
 *
 * @author aluno-ds
 */
public class VerificarSenha {
    int code;
    int senha;
    public static void main(String[] args){
        
    }
    
    public boolean verifCode(){
        if (code == 1234){
            return true;
        }
        return false;
        
    }
    
    public boolean vefifSenha(){
        if (senha == 9999){
            return true;
        }
        return false;
    }
}
