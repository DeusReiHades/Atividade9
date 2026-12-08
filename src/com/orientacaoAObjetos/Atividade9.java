package com.orientacaoAObjetos;


import static com.orientacaoAObjetos.Carros.sc;

public class Atividade9 {

    public static void main(String[] args) {
        int quantidadeDeCarros;

        do {
            System.out.println("Digite a quantidade de carros que deseja cadastrar respeitando o limite de 50!");
            quantidadeDeCarros = sc.nextInt();


            if (quantidadeDeCarros > 50|| quantidadeDeCarros<=0) {
                System.out.println("LIMITE DE 50 CARROS ULTRAPASSADO, TENTE NOVAMENTE!");
            }
        } while (quantidadeDeCarros > 50);
        {
            Carros[] garagem = new Carros[quantidadeDeCarros];
            for (int i = 0; i < quantidadeDeCarros; i++) {
                {
                    garagem[i] = new Carros();
                    garagem[i].novoCarro();


                }

            }
            mostrarCarros(garagem);

        }
    }

    public static void mostrarCarros(Carros[] garagem) {
        for (int i = 0; i < garagem.length; i++) {
            System.out.println(garagem[i]);
            System.out.println("\n\n");
        }


    }

}

