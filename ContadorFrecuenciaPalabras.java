import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ContadorFrecuenciaPalabras {
    public static void main(String[] args){
        String nombreArchivo = "C:\\Users\\Cristian Ledesma\\OneDrive\\Desktop\\POO\\Taller\\TallerPooTextos";

        Map<String, Integer> frecuenciaPalabras = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))){
            String linea;

            while((linea = br.readLine()) != null){
                linea = linea.toLowerCase().split("[áéíóúñ]");
                String[] palabras = linea.split("\\s+");

                for(String palabra : palabras){
                    if(!palabra.isEmpty()){
                        frecuenciaPalabras.put(palabra, frecuenciaPalabras.getOrDefault(palabra, 0)+1);
                    }
                }
                //System.out.println(linea);
            }
            System.out.println("Frecuencia palabras:");
            for(Map.Entry<String, Integer>entrada:frecuenciaPalabras.entrySet()){
                System.out.println(entrada.getKey()+ "->" + entrada.getValue());
            }

            //System.out.print();
        }catch (IOException e){
            System.out.println("Error al leer el archivo");
        }
    }


}
