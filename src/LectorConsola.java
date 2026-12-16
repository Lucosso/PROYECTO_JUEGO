import java.util.Scanner;

public class LectorConsola {
    
      public static int pedirEntero(Scanner teclado, String mensaje, int min, int max) {

        int valor = 0;
        boolean valido;
        //mientras el dato introducido por el usuario no sea válido seguimos pidiendo el dato
        do {
            valido = false;
            System.out.print(mensaje);
            //con método hasNextInt() comprobamos que sea un valor entero.
            if (teclado.hasNextInt()) { //si escribió un nº entero
                valor = teclado.nextInt();
                teclado.nextLine();//limpiamos el salto de línea que deja nextInt
                if (valor >= min && valor <= max) {
                    valido = true; //el nº escrito es correcto Cambio valor de la bandera
                } else {
                    System.out.println("La opcion debe estar entre: " + min + " y " + max);
                }

            } else { //escribió un valor que no era nº entero
                teclado.nextLine(); //descata lo que el usuario escribiera
                System.out.println("Indique la opcion valida entre: " + min + " y " + max);
            }
        } while (!valido);
        return valor;

    }

    public static String pedirTexto(Scanner teclado, String mensaje) {
        System.out.println(mensaje);
        String cadena = teclado.nextLine();
        return cadena;

    }

    public static double pedirDecimal(Scanner teclado, String mensaje, double min, double saldoInicial){
        boolean valido;
        double valor=0;
        do { 
            valido=false;
            System.out.print(mensaje);
            if (teclado.hasNextDouble()) {  //comprueba que lo siguiente que lea es nº decimal
                valor = teclado.nextDouble();
                teclado.nextLine();//limpiamos el retorno de carro
                if (valor>=min && valor<=saldoInicial){
                    valido = true;
                }else{
                    System.out.println("Escriba un valor válido entre " + min + " y " + saldoInicial);

                }
                            
            }else{
                teclado.nextLine(); //descarta el texto escrito por el usuario
                System.out.println("Escriba un valor decimal válido entre " + min + " y " + saldoInicial);
            }
        } while (!valido);
        return valor;
    }
}
