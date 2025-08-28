
package EDD;
import javax.swing.JOptionPane;
import Metodos.Ordenacao;
import Metodos.Prints;
import java.util.Random;


public class Metodos {
    public static void MenuPrincipal(){
        int opc;
        do{
        opc = Integer.parseInt(JOptionPane.showInputDialog("O que você gostaria de fazer?\n\n" +
                                                            "1 - Ver exercicio 1\n" +
                                                            "2 - Ver exercicio 2\n" +
                                                            "3 - Ver exercicio 3\n" +
                                                            "4 - Ver Desempenho dos Algoritimos\n" +
                                                            "9 - Sair"));
        
                switch(opc){
            case 1:
                EX1.Exercicio1();
                break;
            case 2:
                EX2.Exercicio2();
                break;
            case 3:
                EX3.Exercicio3();
                break;
            case 4:
                Desempenho();
                break;
        }

        
        } while(opc != 9);
        
    }
    
    public static int[] quick (int [] vetor){
        int []vt = vetor.clone();
        QuickRecursivo(vt, 0, vt.length -1);
        return vt;
    }
    
    public static void QuickRecursivo(int[] entrada, int inicio, int fim){
        if (inicio < fim){
            int pivo = dividir(entrada, inicio, fim);
            QuickRecursivo(entrada, inicio, pivo - 1);//para ordenar a parte à esquerda
            QuickRecursivo(entrada, pivo + 1, fim);// para ordenar a parte à direita
        }
    }
    
    public static int dividir(int[] entrada, int inicio, int fim){
        int valorPivo = entrada[inicio];
        int PE = inicio + 1;
        int PD = fim;
        
        while(PE <= PD){
            while (PE <= PD && entrada[PE] <= valorPivo){
            PE++;
            }
            
            while (PE <= PD && entrada[PD] > valorPivo){
            PD--;
            }
            
            if (PE <= PD){
            int aux = entrada[PE];
            entrada[PE] = entrada[PD];
            entrada[PD] = aux;
            }
         
        }
        
        entrada[inicio] = entrada[PD];
        entrada[PD] = valorPivo;
            
            return PD;
    }
    
    
    public static void Desempenho() {
    Ordenacao o = new Ordenacao();
    Random rand = new Random();
    int [] vetor = new int [1500];
    double inicioBubble, inicioMerge, inicioQuick, fimBubble, fimMerge, fimQuick;
    for (int i = 0; i < vetor.length; i++){
        vetor[i] = rand.nextInt(1500) + 1;
    }
    
    int []vtB = vetor.clone();
    int []vtM = vetor.clone();
    int []vtQ = vetor.clone();
    
    
    System.out.println("---BUBBLE---");
    inicioBubble = System.nanoTime();
    o.bubble(vtB);
    fimBubble = System.nanoTime();
    double duracaoBubble = fimBubble - inicioBubble;
    double duracaoSegundosBubble = duracaoBubble / Math.pow(10, 9);
    System.out.printf("%.5f\n", duracaoSegundosBubble);
    
    
    System.out.println("---MERGE---");
    inicioMerge = System.nanoTime();
    o.merge(vtM);
    fimMerge = System.nanoTime();
    double duracaoMerge = fimMerge - inicioMerge;
    double duracaoSegundosMerge = duracaoMerge / Math.pow(10, 9);
    System.out.printf("%.5f\n", duracaoSegundosMerge);
    
    System.out.println("---QUICK---");
    inicioQuick = System.nanoTime();
    Metodos.quick(vtQ);
    fimQuick = System.nanoTime();
    double duracaoQuick = fimQuick - inicioQuick;
    double duracaoSegundosQuick = duracaoQuick / Math.pow(10, 9);
    System.out.printf("%.5f\n", duracaoSegundosQuick);    
    
    }
    
}
