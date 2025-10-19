
package elementosjava;

public class Venta {//inicia clase
    
    public static void main(String[] args) {//inicia main
        //declaracion de variables de variables inicializadas; llevan valor ya definido asignado en memoria
        int codigo=0101;
        String nombreProducto="Doritos";
        double precio=15.5;
        int cantidad=20;
        
        //proceso operacon venta
        double venta=precio*cantidad;
        //salida de datos concatenacion es unir
        System.out.println("Punto de venta \n"
        +"\n Código producto: "+codigo
        +"\n Nombre producto: "+nombreProducto
        +"\n Precio: "+precio
        +"\n Cantidad: "+cantidad
        +"\n Venta: "+venta
        +"\n García Vázquez Christian Jahir");
        
    }//termina main
    
}// termina clase
