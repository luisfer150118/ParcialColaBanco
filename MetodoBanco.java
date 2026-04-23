import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MetodoBanco {
    private Queue<ObjBanco> cola = new LinkedList<>();
    private Queue<ObjBanco> atendidos= new LinkedList<>();
    

    public Queue<ObjBanco> encolar(  Scanner sc) {
        boolean preguntar = true;
        while (preguntar) {
            ObjBanco o = new ObjBanco();
            System.out.println("Digite el numero del turno");
            o.setId(sc.nextInt());
            sc.nextLine();
            System.out.println("Digite su nombre");
            o.setNombre(sc.nextLine());
            System.out.println("Digite el tipo de servicio a realizar");
            o.setTipoServicio(sc.nextLine());
            System.out.println("Digite la hora de llegada");
            o.setHoraLlegada(sc.nextLine());
           
            cola.offer(o);
            System.out.println("desea continuar 1) si , 2) no");
            int opt = sc.nextInt();
            sc.nextLine();
            if (opt == 2) {
                preguntar = false;
            }
        }
        return cola;
    }
    public ObjBanco desencolar() {

        if (!cola.isEmpty()) {

            ObjBanco cliente = cola.poll();

            cliente.setAtendido(true);

            atendidos.add(cliente);

            System.out.println("Cliente atendido:");
            System.out.println("Turno: " + cliente.getId());
            System.out.println("Nombre: " + cliente.getNombre());
            System.out.println("Servicio: " + cliente.getTipoServicio());
            System.out.println("Hora: " + cliente.getHoraLlegada());
            return cliente;
            

        } else {
            System.out.println("No hay usuarios.");
            return null;
        }
    }
    public ObjBanco peek() {

        if (!cola.isEmpty()) {

            ObjBanco cliente = cola.peek();

            System.out.println("Siguiente cliente:");
            System.out.println("Turno: " + cliente.getId());
            System.out.println("Nombre: " + cliente.getNombre());
            System.out.println("Servicio: " + cliente.getTipoServicio());
            System.out.println("Hora: " + cliente.getHoraLlegada());
            return cliente;

        } else {
            System.out.println("No hay usuarios.");
            return null;
        }
    }
     public void mostrarCola() {

        if (!cola.isEmpty()) {

            for (ObjBanco cliente : cola) {
                System.out.println("--------------------");
                System.out.println("Turno: " + cliente.getId());
                System.out.println("Nombre: " + cliente.getNombre());
                System.out.println("Servicio: " + cliente.getTipoServicio());
                System.out.println("Hora: " + cliente.getHoraLlegada());
                System.out.println("--------------------");
            }

        } else {
            System.out.println("No hay usuarios.");
        }
    }

    public void mostrarTurnos() {

        System.out.println("***  TURNOS ATENDIDOS:  ***");

        if (atendidos.isEmpty()) {
            System.out.println("Ninguno.");
        } else {

            for (ObjBanco cliente : atendidos) {

                System.out.println("Turno: " + cliente.getId());
                System.out.println("Nombre: " + cliente.getNombre());
                System.out.println("--------------------");
            }
        }
        System.out.println("--------------------");
        System.out.println("***  TURNOS PENDIENTES:  ***");

        if (cola.isEmpty()) {
            System.out.println("Ninguno.");
        } else {

            for (ObjBanco cliente : cola) {

                System.out.println("Turno: " + cliente.getId());
                System.out.println("Nombre: " + cliente.getNombre());
                System.out.println("--------------------");
            }
        }
    }




   
    
}
