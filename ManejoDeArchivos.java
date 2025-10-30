import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ManejoDeArchivos {
    public static void main(String[] args){
        String nombreArchivo = "C:\\Users\\Cristian Ledesma\\OneDrive\\Desktop\\POO\\Taller\\TallerPooTextos";

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))){
            String linea;
            while((linea = br.readLine()) != null){
                System.out.println(linea);
            }
        }catch (IOException e){
            System.out.println("Error al leer el archivo");
        }
    }
}
