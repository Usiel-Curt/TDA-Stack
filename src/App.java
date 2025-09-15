import java.util.Stack;
public class App {
    public static void main(String[] args) throws Exception {
        Accions aci1 = new Accions(1,"Escribir título"); 
        Accions aci2 = new Accions(2,"Escribir párrafo");
        Accions aci3 = new Accions(3,"Borrar párrafo");

        Stack<Accions> aci = new Stack<>();
        aci.push(aci1);
        aci.push(aci2);
        aci.push(aci3);
        System.out.println("\n");
        System.out.println("Acciones Iniciales:");
        for(Accions a: aci){
            System.out.println(a.accion);

        }

        System.out.println("\n");
        System.out.println("Deshaciendo la última acción:");
        aci.pop();
        for(Accions a: aci){
            System.out.println(a.accion);
        }

        
        System.out.println("\n");
        System.out.println("La siguiente acción a deshacer es:");
        System.out.println(aci.peek().accion);

        System.out.println("\n");
        System.out.println("Acciones que quedan en la pila:");
        for(Accions u: aci){
            System.out.println(u.accion);

        }
        
    }
}
