import java.util.ArrayList;
import java.util.List;

public class Undo {


    private static Undo instance;

    private List<String> pedidos;

    private Undo (){

        pedidos=new ArrayList<>();

    }

    public static Undo getInstance (){

        if (instance==null){

            instance= new Undo();
        }

            return instance;

    }

    public void addPedido (String pedido){

        pedidos.add(pedido);

        System.out.println("Pedido agregado: " + pedido);

    }

    public void undoPedido (){

        if (pedidos.isEmpty()){

            System.out.println("No hay pedidos que eliminar");

        }else {

            pedidos.remove(pedidos.size()-1);

            System.out.println("Ultimo pedido eliminado");

        }


    }

    public void listPedidos(){

        if (pedidos.isEmpty()){

            System.out.println("No hay pedidos que mostrar");
        }else {

            for (int i=0; i<pedidos.size();i++){

                System.out.println((i+1)+". "+pedidos.get(i));

            }
        }


    }




}
