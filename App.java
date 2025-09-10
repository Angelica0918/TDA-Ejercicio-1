import java.util.ArrayList;
import java.util.List;
   
public class Alumno {
     int id;
     String nombre;
     double calificacion;


public Alumno(int id, String nombre, int calificacion){
    this.id = id;
    this.nombre = nombre;
    this.calificacion =calificacion;
}
@Override
public String toString(){
    return "Id: " + id + ", Nombre: " + nombre + "Calificacion: "+ calificacion;
}

}

public class App {
    public static void main(String[] args) throws Exception {
        double acumulador=0;
        
        List<Alumno> Students= new ArrayList<>();
       
        Students.add(new Alumno(10,"Alondra",100));
        Students.add(new Alumno(11,"Pedro",100));
        Students.add(new Alumno(12,"Juan",100));
        Students.add(new Alumno(13,"Diego",100));
        Students.add(new Alumno(14,"Danna",100));
        Students.add(new Alumno(15,"Ale",50));
        
        for (Alumno a : Students) {
            acumulador= acumulador+a.calificacion;
        }
        double promedio;
        promedio = acumulador/6;

        System.out.println("Promedio general: "+promedio);
        
        for (Alumno a : Students) {
            if (a.calificacion<60){
                Students.remove(a);
            }
        }
        System.out.println("Lista actualizada:");
        for (Alumno a : Students) {
            System.out.println(a);
        }

       

    }
    
}
