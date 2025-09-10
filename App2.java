import java.util.ArrayDeque;
import java.util.Deque;


public class App2{
    public static void main (String[] args) throws Exception{
        Deque<String> historial = new ArrayDeque<>();
//lifo
        historial.push("https://www.classroom.com");
        historial.push("https://www.dysney.com");
        historial.push("https://www.canva.com");

        historial.pop();//eliminar borra a canva
        System.out.println("pagina actual: "+historial.peek());//mostrar la pagina actual en la que se quedo

        historial.push("https://www.pinterest.com");

        
        System.out.println("historial: \n");

        for(String pagina : historial){
             System.out.println(pagina);
        }

    }
}