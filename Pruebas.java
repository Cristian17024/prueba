import java.util.ArrayList;
import java.util.Random;

public class Pruebas {
    public static void main(String[] args){
        ArrayList<Integer> numeros = new ArrayList();
        Random r = new Random();
        for(int i = 0; i < 20; i++){
            numeros.add(r.nextInt(50));
        }
        numeros.forEach(System.out::println);
    }
}
