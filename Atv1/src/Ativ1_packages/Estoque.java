/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ativ1_packages;

/**
 *
 * @author aluno-ds
 */
public class Estoque {
    public static void main(String[] args) {
       Produto obj1 = new Produto();
       obj1.desc = "Produto legal";
       obj1.qtd = 2;
       obj1.val = 10;
       
       Produto obj2 = new Produto();
       obj2.desc = "Produto nao legal";
       obj2.qtd = 100;
       obj2.val = 1;
       
       Produto obj3 = new Produto();
       obj3.desc = "Produto muito legal";
       obj3.qtd = 1;
       obj3.val = 100000;
    }    
}
