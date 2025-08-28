package EDD;

import java.util.Arrays;

public class EX3 {
public static void main(){
    Exercicio3();
    }
    
    public static void Exercicio3(){
        int [] vetor = {31, 32, 33, 34, 99, 98, 97, 96};
        System.out.println("--- VETOR ORIGINAL ---");
        System.out.println(Arrays.toString(vetor));
        
        int[] vetorOrdenado = Metodos.quick(vetor);
        System.out.println("--- VETOR ORDENADO ---");
        System.out.println(Arrays.toString(vetorOrdenado));
    }    
}
