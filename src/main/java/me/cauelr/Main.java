package me.cauelr;

import java.util.Scanner;

public class Main 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        ArvoreAVL a = new ArvoreAVL();

        System.out.println("Digite as operações: ");
        System.out.println("i + valor -> para inserção");
        System.out.println("b + valor -> para busca");
        System.out.println("r + valor -> para remoção");
        System.out.println("pos -> para mostrar o percurso em Pós-Ordem");
        System.out.println("pre -> para mostrar o percurso em Pré-Ordem");
        System.out.println("em -> para mostrar o percurso em Em-Ordem");
        System.out.println("Exemplo: i 45");

        while(true){
            try{
                String linha = scanner.nextLine();
                String[] partes = linha.split(" ");
                String comando = partes [0];
                
                if(comando.equals("ext")) break;
    
                if(comando.equals("i")){
                    limparTerminal();
                    a.inserir(Integer.parseInt(partes[1]));
                    a.imprimirArvore();
                }
                else if(comando.equals("b")){
                    limparTerminal();
                    a.buscar(Integer.parseInt(partes[1]));
                    a.imprimirArvore();
                }
                else if(comando.equals("r")){
                    limparTerminal();
                    a.remover(Integer.parseInt(partes[1]));
                    a.imprimirArvore();
                }
                else if(comando.equals("pos")){
                    limparTerminal();
                    a.posOrdem();
                }
                else if(comando.equals("pre")){
                    limparTerminal();
                    a.preOrdem();
                }
                else if(comando.equals("em")){
                    limparTerminal();
                    a.emOrdem();
                }
                else{
                    System.out.println("Valor inválido, tente novamente!");
                }
            } catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Comando inválido! Exemplo: i 45");
            } catch(NumberFormatException e){
                 System.out.println("Valor inválido! Digite um número inteiro.");
            }
        }
    }
    public static void limparTerminal() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    }
}
