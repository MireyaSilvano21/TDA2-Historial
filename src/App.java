import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) throws Exception {
        

        Deque<String> pagina = new ArrayDeque<>();
        pagina.push("utez.edu.mx");
        pagina.push("Youtebe.com");
        pagina.push("google.com");

        for(String historial : pagina){
            System.out.println(historial);

        }
        System.out.println("\n-------------------------------------");
        //Retrocede una página (pop).
        pagina.pop();
        System.out.println(pagina);

        // Consulta en qué página estás (peek).
        System.out.println("Estas en la pagina: "+pagina.peek());

        //Agrega una nueva página.

        pagina.push("pinterest.com");

        System.out.println("\n-------------------------------------");
       // Muestra todo el contenido de la pila.
       for(String historial : pagina ){
        System.out.println(historial);

       }
    }
}
