package MeninaDaBota;

import java.util.ArrayList;
import java.util.Scanner;

public class AppDuMal {
    public static void main(String[] args){
        ArrayList<DuMal> arquivo = DuMal.registrados();
        ArrayList<DuMal> novos = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        System.out.print("Escreva a quantidade de novos cadastros que serão realizados: ");
        int quant = input.nextInt();
        input.nextLine();

        for(int i = 0; i < quant; i++){
            System.out.println("Cadastro n° "+(i+1)+"\n-------------------");
            System.out.print("Nome do Jogador: ");
            String jogador = input.nextLine();
            System.out.print("Número da Camisa: ");
            String numCamisa = input.nextLine();
            System.out.print("Cor da Camisa: ");
            String corCamisa = input.nextLine();
            System.out.print("Posição do Jogador: ");
            String posicao = input.nextLine();
            System.out.print("Número de gols do Jogador: ");
            int gols = input.nextInt();
            input.nextLine();
            System.out.print("Salário do Jogador: ");
            Double salario = input.nextDouble();
            input.nextLine();

            DuMal linha = new DuMal(jogador, numCamisa, corCamisa, posicao, gols, salario);
            novos.add(linha);
            arquivo.add(linha);
        }

        while(true){
            System.out.println("Como você gostaria de manejar as contas? "+
                "(E)xibição Individual (I)mprimir no Registro (S)air do Programa (T)odos os Cadastros");
            char conf = input.nextLine().charAt(0);
            DuMal.exibirNomes(novos);
            if(conf == 's' || conf == 'S'){
                System.out.println("Encerrando Programa... ");
                break;
            }else if(conf == 'i' || conf == 'I'){
                System.out.println("Imprimindo... ");
                DuMal.printer(novos);
            }else if(conf == 'e' || conf == 'E'){
                System.out.print("Qual dos cadastros você gostaria de exibir? 1/2/3.../");
                int qual = input.nextInt();
                input.nextLine();
                novos.get(qual - 1).exibirIndividual();
            }else if(conf == 't' || conf == 'T'){
                DuMal.exibirNomes(arquivo);
            }
            
        }


        input.close();
    }
}
