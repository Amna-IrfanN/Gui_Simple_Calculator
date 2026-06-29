/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculator;

/**
 *
 * @author Sobia Irfan
 */
public class calculate {
 public double performCalculate(double num1,double num2,String op){
   switch(op){
       case "+": return num1+num2;
        case "-": return num1-num2;
         case "*": return num1*num2;
          case "/":
              if(num2 == 0) System.out.println("can't be divided by zero");
              else
              return num1/num2;
          default: return 0;
 }
}
}
