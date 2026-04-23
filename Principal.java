import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean seguir =true;
        MetodoBanco m = new MetodoBanco();

        while (seguir) {
            System.out.println("********************************");
            System.out.println("****          MENU          ****");
            System.out.println("* 1. Ingresar usuario          *");
            System.out.println("* 2. atender usuario           *");
            System.out.println("* 3. Ver siguiente usuario     *");
            System.out.println("* 4. Ver usuario actual        *");
            System.out.println("* 5. Mostrar los turnos        *");
            System.out.println("* 6. Salir                     *");
            System.out.println("*******************************");
            System.out.println("Por favor Seleccione una opcion");
            
            int opt = sc.nextInt();
            sc.nextLine();
            

         switch (opt) {
            case 1:
                    m.encolar(sc); 
                    break;
            case 2:
                    m.desencolar();    
                    break;
            case 3:
                    m.peek();
                    break;
            case 4:
                     m.mostrarCola();
                    break;
            case 5:
                     m.mostrarTurnos();
                    break;
                                        

            case 6:
                System.out.println("Estas saliendo del aplicativo");
                seguir = false;
                break;  
        
            default:
                System.out.println("Esta opcion no es valida");
                System.out.println("Ingresa un numero en el rango del 1 al 6");
                break;
            }
        }
    }
      
}
    

