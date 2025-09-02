package MeninaDaBota;

import java.io.*;
import java.util.ArrayList;

public class DuMal {
    private String jogador;
    private String numCamisa;
    private String corCamisa;
    private String posicao;
    private int gols;
    private Double salario;

    public DuMal(String jogador, String numCamisa, String corCamisa, String posicao, int gols, Double salario){
        this.jogador = jogador;
        this.numCamisa = numCamisa;
        this.corCamisa = corCamisa;
        this.posicao = posicao;
        this.gols = gols;
        this.salario = salario;
    }
    public String getJogador(){return jogador;}
    public String getnumCamisa(){return numCamisa;}
    public String getcorCamisa(){return corCamisa;}
    public String getposicao(){return posicao;}
    public int getgols(){return gols;}
    public Double getSalario(){return salario;}

    public void setSalario(Double salario){this.salario = salario;}
    public void setGols(int gols){this.gols = gols;}

    public static ArrayList<DuMal> registrados(){
        ArrayList<DuMal> nata = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader("LJogadores.txt"))){
            String linha;
            while((linha = br.readLine()) != null){
                String[] partes = linha.split(";");
                int gols = Integer.parseInt(partes[4]);
                Double salario = Double.parseDouble(partes[5]);
                DuMal lista = new DuMal(partes[0], partes[1], partes[2], partes[3], gols, salario);
                nata.add(lista);
            }
            System.out.println("Arquivos Carregados Com Sucesso!");
            br.close();
        }catch(IOException e){
            System.out.println("Não existe nenhum arquivo pré-existente");
        }
        return nata;
    }
    public static void exibirNomes(ArrayList<DuMal> arquivo){
        int i = 1;
        System.out.println("-------------------------");
        for(DuMal g : arquivo){
            System.out.println("("+i+") "+g.getJogador());
            i++;
        }
    }
    public void exibirIndividual(){
        System.out.println("-------------------------");
        System.out.println("Nome: "+jogador+"\nNúmero da Camisa: "+numCamisa+"\nCor da Camisa: "+corCamisa
            +"\nPosição: "+posicao+"\nGols Marcados: "+gols+"\nSalário: "+salario);
    }
    public static void printer(ArrayList<DuMal> novos){
        try(PrintWriter pw = new PrintWriter(new FileWriter("LJogadores.txt", true))){
            for(DuMal c : novos){
                pw.println(c.getJogador()+";"+
                            c.getnumCamisa()+";"+
                            c.getcorCamisa()+";"+
                            c.getposicao()+";"+
                            c.getgols()+";"+
                            c.getSalario());
            }
            pw.close();
        }catch(IOException e){
            System.out.println("Texto inválido, não foi possível transcrever");
        }
    }
}
