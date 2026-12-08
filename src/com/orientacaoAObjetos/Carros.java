package com.orientacaoAObjetos;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;


public class Carros {
  //Quantidade Static
  public static Scanner sc = new Scanner(System.in);
   public String cor;
   public String marca;
   public String modelo;
    public int preco;


    @Override
    public String toString() {
        return "Cor:" + cor + "\nMarca:" + marca + "\nModelo:" + modelo + "\nPreço:" + preco;
    }
    public void novoCarro() {

        System.out.println("Digite as informações do seu carro.\n");
        System.out.println("COR:");
 cor = sc.next();
        System.out.println("Marca:");
 marca = sc.next();
        System.out.println("Modelo:");
 modelo = sc.next();
        System.out.println("Preço:");
 preco = sc.nextInt();
    }

}


