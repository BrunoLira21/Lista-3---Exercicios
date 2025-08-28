package EDD;

import java.util.Arrays;

public class EX2 {
public static void main(){
    Exercicio2();
    }
    
    public static void Exercicio2(){
        int [] vetor = {44, 43, 42, 41, 40, 39, 38};
                System.out.println("--- VETOR ORIGINAL ---");
        System.out.println(Arrays.toString(vetor));
        
        int[] vetorOrdenado = Metodos.quick(vetor);
        System.out.println("--- VETOR ORDENADO ---");
        System.out.println(Arrays.toString(vetorOrdenado));
    }    
}
