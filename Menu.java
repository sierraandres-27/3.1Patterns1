import java.util.Scanner;

public class Menu {

    public static void start(){

        Scanner entrada =new Scanner(System.in);

        Undo undo = Undo.getInstance();

        int opcion;

        do {

            System.out.println("\nOpciones:");
            System.out.println("1. Agregar pedido");
            System.out.println("2. Deshacer último pedido");
            System.out.println("3. Listar pedidos");
            System.out.println("4. Salir");

            System.out.print("Seleccione una opción: ");

            opcion=entrada.nextInt();

            entrada.nextLine();

            switch (opcion){

                case 1:

                    String pedido = entrada.nextLine();

                    undo.addPedido(pedido);

                    System.out.println("El pedido: "+pedido+", ha sido añadido");

                    break;

                case 2:

                    undo.undoPedido();

                    System.out.println("El último pedido ha siso deshecho");

                    break;
                case 3:

                    undo.listPedidos();

                    break;

                case 4:

                    System.out.println("Saliendo del programa");

                default:

                    System.out.println("Opción no válida");


            }





        }while (opcion != 4);


    }

}
