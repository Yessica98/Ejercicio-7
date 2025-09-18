import java.util.HashMap;
import java.util.Scanner;

public class Codigo7 {

	/*Lo que hace el codigo, es preguntarnos un pais y nos devuelve la capital de ese pais que ingresamos,
	 * si el pais no se encuentra en el listado nos pregunta la capital y lo agrega al listado (hashmap)*/
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	    Scanner s = new Scanner(System.in); // Se importa el Scanner y se agrega el System.in

	    HashMap<String, String> ca = new HashMap<>(); 
	    /*Se agrega el import de HashMap
	     * Se cabia el tipo de dato por string
	     * Se cambia capitales por ca*/

	    ca.put("Canadá", "Otawwa");
	    ca.put("Estados Unidos", "Washington DC");
	    ca.put("México", "México DF");
	    ca.put("Belice", "Belmopán");
	    ca.put("Costa rica", "San José");
	    ca.put("El Salvador", "San Salvador"); //Se agrega el valor que faltaba
	    ca.put("Guatemala", "Ciudad de Guatemala");
	    ca.put("Honduras", "Tegucigalpa");
	    ca.put("Nicaragua", "Managua");
	    ca.put("Panamá", "Panamá");
	   
	    String c = ""; // Se agrega la letra r
	    do {
	      System.out.print("Escribe el nombre de un país y te diré su capital: "); //Se escribe correctamente la palabra out
	      c = s.nextLine(); //Se quita el nextDouble, ya que estamos usando Strings
	      
	      if (!c.equals("salir")) { //Se agrega la letra s
	        if (ca.containsKey(c)) { // Se cambia Value por key, ya que estamos buscando por la llave 
	        	System.out.println("prueba");
	          System.out.print("La capital de " + c); //Se agrega la palabra out
	          System.out.println(" es " + ca.get(c)); // Se cambia put por get
	        } else {
	          System.out.print("No conozco la respuesta ");
	          System.out.println("¿cuál es la capital de " + c + "?: ");
	          String cap = s.nextLine(); // Se cambia el nombre de la variable, ya que si no chocaba con el nombre del HashMap
	          ca.put(c, cap);
	          System.out.println("Gracias por enseñarme nuevas capitales");
	          
	        }
	        
	      }
	    } while (!c.equals("salir")); // Se agrega la letra h y se agrega un parentesis faltante
	  }
	}
