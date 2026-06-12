import java.io.FileOutputStream;
import java.io.DataOutputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

public class CrearArchivo {

    public static void main(String args[]) {
        try {
            FileOutputStream f = new FileOutputStream("prograoo.txt");
            DataOutputStream archivo = new DataOutputStream(f);
            archivo.close(); 
            f.close();
        } catch (IOException ex) {
            System.out.println("Existe un error al crear el archivo: " + ex);
        }

        String nombre, direccion, telefono;

        try (FileWriter w = new FileWriter("prograoo.txt", true);
             PrintWriter wr = new PrintWriter(w)) {
            
            for (int x = 1; x <= 3; x++) {
                nombre = JOptionPane.showInputDialog("Nombre: ");
                direccion = JOptionPane.showInputDialog("Dirección: ");
                telefono = JOptionPane.showInputDialog("Teléfono: ");
                
                wr.println(nombre + " " + direccion + " " + telefono);
            }
            
            System.out.println("¡Datos guardados con éxito!");

        } catch (IOException ex) {
            System.out.println("Error al escribir en el archivo: " + ex);
        }
    }
}
