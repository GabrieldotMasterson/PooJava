/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ativ1_packages;

/**
 *
 * @author robox
 */
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.*;
import java.util.Vector;
public class Inteface {
    public static void main(String[] args){
            Vector<Produto> v = new Vector<>();
	    JFrame tela = new JFrame("Atv1 - Estoque");
	    tela.setSize(500,300);
	    JPanel containner = new JPanel();
	    
            GridBagConstraints c = new GridBagConstraints();
            
            containner.setSize(300, 300);
	    
	    containner.setLayout(new GridBagLayout());
	    
	    JLabel titulo = new JLabel();
            titulo.setText("Bem vindo ao estoque");
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 1;
            containner.add(titulo, c);
            
            JLabel labelCor = new JLabel();
            labelCor.setText("digite a cor");
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 2;
            containner.add(labelCor, c);
            
            JTextField cor = new JTextField(14);
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 3;
            containner.add(cor, c);
            
            JLabel labelDesc = new JLabel();
            labelDesc.setText("digite a descrição");
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 4;
            containner.add(labelDesc, c);
            
            JTextField desc = new JTextField(14);
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 5;
            containner.add(desc, c);
            
            JLabel labelValor = new JLabel();
            labelValor.setText("digite o valor");
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 6;
            containner.add(labelValor, c);
            
            JTextField valor = new JTextField(14);
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 7;
            containner.add(valor, c);
            
            JLabel labelqtd = new JLabel();
            labelqtd.setText("digite a quantidade");
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 8;
            containner.add(labelqtd, c);
            
            JTextField qtd = new JTextField(14);
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 9;
            containner.add(qtd, c);
            
            JButton sub = new JButton("criar objeto");
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 0;
            c.gridy = 10;
            containner.add(sub, c);
            
            JLabel objs = new JLabel();
            objs.setText("   Nenhum objeto criado ainda");
            objs.setForeground(Color.red);
            c.fill = GridBagConstraints.BOTH;
            c.gridx = 1;
            c.gridy = 1;
            containner.add(objs, c);
	    
	    tela.add(containner);
            
            sub.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String c = cor.getText(); 
                String d = desc.getText();
                int val = Integer.parseInt(valor.getText());
                int q = Integer.parseInt(qtd.getText());
                
                Produto pdt = new Produto();
                pdt.cor = c;
                pdt.desc = d;
                pdt.val = val;
                pdt.qtd = q;
                
                v.add(pdt);
                
                String text = "";
                for (int i =0; i < v.size(); i++){
                    text+=v.get(i).desc;
                    text+="\n";
                }
                objs.setText(text);
                
            }
            });
            
            
            
            
	   
	    tela.setVisible(true);
	}
}


