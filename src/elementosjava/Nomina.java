package elementosjava;
import java.util.Scanner;//libreria para guardar valores en memoria identifica cualquier tipo de dato
import java.lang.*;



public class Nomina {//inicia clase - programa
    public static void main(String[] args) { //incia main
        //declaracion de variables indifinidas, espera valor
        
        String nombreTrabajador;
        int dias;
        float sueldoDiario;
        //realizar un objeto Scanner para almacenar cualquier valor
        Scanner entradaDato=new Scanner(System.in);
        System.out.println("Nomina García Vázquez \nCaptura nombre empleado:\n");
        nombreTrabajador=entradaDato.next();//almacena un nombre en String
        System.out.println("Captura días trabajados:");
        dias=entradaDato.nextInt();//almacena dias en número entero
        System.out.println("\nCaptura sueldo diario:");
        sueldoDiario=entradaDato.nextFloat();//almacena sueldo diario en decimal
        //realizar operación de sueldo total
        float sueldoTotal=dias*sueldoDiario;
        System.out.println("\n Recibo de nómina"
        +"\n Nombre de Trabajador: "+nombreTrabajador
        +"\n Días trabajados: "+dias
        +"\n Sueldo diario: "+sueldoDiario
        +"\n ---Sueldo Total---"
        +"$ "+sueldoTotal);
        
        
        
    }//termina main
}//termina clase
