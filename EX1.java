package EDD;
import EDD.Metodos;
import java.util.Arrays;

public class EX1 {
    public static void main(){
    Exercicio1();
    }
    
    public static void Exercicio1(){
        int [] vetor = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
        System.out.println("--- VETOR ORIGINAL ---");
        System.out.println(Arrays.toString(vetor));
        
        int[] vetorOrdenado = Metodos.quick(vetor);
        System.out.println("--- VETOR ORDENADO ---");
        System.out.println(Arrays.toString(vetorOrdenado));
    }
    
}
