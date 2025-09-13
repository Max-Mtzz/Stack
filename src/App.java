//Código creado por Max Martínez
import java.util.Stack;

public class App {
    public static void main(String[] args) throws Exception {
        //Creamos el Stack
        Stack<Actions> accion = new Stack<>();
        //Creamos las acciones (Objetos)
        Actions acc1 = new Actions(1, "Escribir Titulo");
        Actions acc2 = new Actions(2, "Escribir Párrafo");
        Actions acc3 = new Actions(3, "Borrar Párrafo");

        //Añadimos las acciones al Stack
        accion.push(acc1);
        accion.push(acc2);
        accion.push(acc3);

        //Imprimimos el Stack
        System.out.println(accion+"\n");

        //Borramos la ultima acción
        System.out.println("Acción eliminada: "+accion.pop()+"\n");

        //Mostramos qué acción se desharía si se vuelve a hacer
        System.out.println("Si se vuelve a eliminar, esta acción sera eliminada: "+accion.peek()+"\n");

        //Mostramos las acciones restantes en la fila
        System.out.println("Acciones restantes: "+accion+"\n");

    }
}
