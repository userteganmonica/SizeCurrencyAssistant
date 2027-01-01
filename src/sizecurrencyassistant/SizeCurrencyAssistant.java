
package sizecurrencyassistant;
import java.util.Scanner;
import java.util.InputMismatchException;
public class SizeCurrencyAssistant {

    
    public static void main(String[] args) {
       try{
           Scanner sc = new Scanner(System.in);
           
           System.out.println("Introduce el importe de tu compra en euros:");
           double importe= sc.nextDouble();
           
           CajeroDivisas cajero = new CajeroDivisas(importe);
           cajero.calcularEnvio();
           System.out.println("Elige divisa (1: Dolares $ | 2: Libras ): ");
           int opcion = sc.nextInt();
           
           double totalConvertido = cajero.convertirDivisa(opcion);
           String moneda= (opcion==1) ? "$" : "£";
           
           System.out.println("\n ---RESUMEN---");
           System.out.println(cajero.obtenerDetalleEnvio());
           System.out.printf("Total a pagar: %.2f%s%n",totalConvertido, moneda);
                   
       }catch(IllegalArgumentException e){
          System.out.println("Error: " + e.getMessage());
       }catch(InputMismatchException e){
           System.out.println("Error: debes introducir un valor numerico valido.");
       }
        
    }
    
}
