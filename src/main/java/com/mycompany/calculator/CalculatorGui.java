/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculator;

/**
 *
 * @author Sobia Irfan
 */
import java.awt.*;
import javax.swing.*;
public class CalculatorGui {
           static double num1 = 0;
            static double num2 = 0;
             static String op = "";
       public static void main(String[] args) {
        calculate logic=new calculate();
        JFrame frame=new JFrame("CALCULATOR");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300,200);
        frame.setLayout(null);
        
        JTextField display = new JTextField();
        display.setBounds(20, 20, 250, 30);
       
        frame.add(display);

        JPanel panel=new JPanel();
        panel.setBounds(20, 60, 250, 100);
        panel.setLayout(new GridLayout(4,4,6,6));
        panel.setBackground(Color.PINK);
        frame.add(panel);
        
        
        String buttons[] = {"0","1","2","3","4","5","6","7","8","9","+","-","*","/","=","C"};
        JButton[] btn=new JButton[buttons.length];
        for(int i=0; i < buttons.length; i++){
       btn[i]=new JButton(buttons[i]);
         btn[i].addActionListener(e -> {
        String value = ((JButton)e.getSource()).getText();
         if(value.equals("=")){
             num2= Double.parseDouble(display.getText());
             double result=logic.performCalculate(num1, num2, op);
             display.setText(String.valueOf(result));
         }
         else if(value.equals("C")){
                display.setText("");
                  num1 = 0;
                  num2 = 0;
                  op = "";
         }
         else if(value.equals("+") || value.equals("-")|| value.equals("*") || value.equals("/") ){
              num1 = Double.parseDouble(display.getText());
          op = value;
          display.setText("");}
                 else{
                        display.setText(display.getText() + value); 
                         }
    });
       panel.add(btn[i]);
        }
        
        frame.setVisible(true);
        
        
    }
}
