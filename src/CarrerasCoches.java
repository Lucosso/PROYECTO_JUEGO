/*

Autor: Lucas Rodriguez Martinez
Fecha de comienzo: 15/10/2026

*/


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class CarrerasCoches {

    // modularizaciones
    
    // MODULARIZACION DE LA EXPLICACION DEL JUEGO

    private static void mostrarExplicacion(){
        System.out.println( ColoresJuego.CIAN +""" 
                ==================================
                | BIENVENIDO A CARRERAS DE COCHES |
                ==================================

                EN ESTE JUEGO TENDRÁS QUE COMPRAR UN COCHE INICIAL CON
                UN SALDO INICIAL DE 100.000€. TENDRÁS QUE ELEGIR ENTRE LOS
                4 COCHES QUE HAY EN ESTE JUEGO.

                TENDRÁS VARIAS OPCIONES QUE YA VERÁS CUANDO ENTRES EN EL
                JUEGO, ENTRE ELLAS TU GARAJE Y EL TALLER, DONDE PODRÁS
                MEJORAR TUS COCHES PARA QUE DEN EL MÁXIMO DE SU POTENCIA
                EN EL CIRCUITO.
                ================================================================
                |                  ESPEREMOS QUE TE GUSTE ;)                   |
                ================================================================

                !!!! IMPORTANTE: INTENTA NO QUEDARTE EN 0 EUROS, YA
                NO PODRÁS RECUPERAR MÁS DINERO Y CAERÁS EN BANCARROTA !!!
                """ + ColoresJuego.RESET);
    }


    // TABLA DE CARACTERISTICAS DE LOS COCHES

    // declaramos las variables con private static para poder mostrar la tabla, del menu cuando el usuario selecciona la opcion de comprar coches
    private static String bmw = "BMW M3 cs", mercedes = "Mercedes AMG GT63", ferrari = "Ferrari SF90", porsche = "Porsche GT3 RS";
    private static int cvBmw = 450, cvMer = 480, cvFer = 880, cvPor = 450;
    private static int velocidaMaximaBmw = 240, velocidaMaximaMer = 230, velocidaMaximaFer = 240, velocidaMaximaPor = 196;
    private static double ceroCienBmw = 5.4, ceroCienMer = 4.3, ceroCienFer = 3.2, ceroCienPor = 4.2;
    private static final double PRECIO_BMW = 85000.00, PRECIO_MERCEDES = 80000.00, PRECIO_FERRARI = 110000.00, PRECIO_PORSCHE = 150000.00;

    // vamos montar la tabla con los datos para despues poder mostrarla en el main

    private static void mostrarTablaDeCaracteristicasDeCoches(){

        System.out.println(ColoresJuego.CIAN + "-----BIENVENIDO A LA TIENDA-----\n");   
        System.out.println("A continuacion le mostramos una tabla con los coches que tenemos disponibles en nuestra tienda\n" + ColoresJuego.RESET);

        System.out.printf(ColoresJuego.VERDE + +"|%-20s|%-8s|%-20s|%-8s|%-8s%n", "MODELO", "CV", "VELOCIDAD MAXIMA", "CERO A CIEN", "PRECIO " + ColoresJuego.RESET);
        System.out.printf("|%-20s|%-8d|%-20d|%-11.1f|%-8s%n",bmw , cvBmw , velocidaMaximaBmw, ceroCienBmw, PRECIO_BMW);
        System.out.printf("|%-20s|%-8d|%-20d|%-11.1f|%-8s%n", mercedes , cvMer , velocidaMaximaMer, ceroCienMer, PRECIO_MERCEDES);
        System.out.printf("|%-20s|%-8d|%-20d|%-11.1f|%-8s%n", ferrari , cvFer , velocidaMaximaFer, ceroCienFer, PRECIO_FERRARI);
        System.out.printf("|%-20s|%-8d|%-20d|%-11.1f|%-8s%n", porsche , cvPor, velocidaMaximaPor, ceroCienPor, PRECIO_PORSCHE);

    }



    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        /*
        ============================
        |PRIMER BLOQUE DE VARIABLES|
        ============================

        DECLARAMOS LAS VARIABLES QUE VAMOS A USAR
        
        */

        int opcion = 0;
        double saldoInicial = 100000.00;
        ArrayList<String> cochesComprados = new ArrayList<>();

        // declaro los niveles de los componentes de cada coche
        // los declaro aqui ya que al declararlos dentro del bucle en el que estan las mejoras de los componentes
        // los niveles no se van a mejorar ya que al hacer una vuelta los niveles se machacan y se vuelven a inicializar a 1.
        
        /*
                
            estos vectores que declaro son los niveles de los componentes de los coches
            Primera posicion: nivel 1 del motor
            Segunda posicion: nivel 1 del turbo
            Tercera posicion: nivel 1 de la transmision
            Cuarta posicicion: nivel 1 de las ruedas 
                            
        */

        int[] nivelesBmw = {1, 1, 1, 1};
        int[] nivelesMer = {1, 1, 1, 1};
        int[] nivelesFer = {1, 1, 1, 1};
        int[] nivelesPor = {1, 1, 1, 1};

        
        
        //BMW
        //mejorar el cero a cien si el usuario mejora el motor del coche
        final double NIVELDOSBMWMOTOR = 4.9;
        final double NIVELTRESBMWMOTOR = 4.3;
        final double NIVELCUATROBMWMOTOR = 3.6;
        
        // MERCEDES
        //mejorar el cero a cien si el usuario mejora el motor del coche
        final double NIVELDOSMERMOTOR = 3.7;
        final double NIVELTRESMERMOTOR = 3.3;
        final double NIVELCUATROMERMOTOR = 2.8;
       

        //Ferrari SF90
        
        //mejorar el cero a cien si el usuario mejora el motor del coche
        final double NIVELDOSFERMOTOR = 2.9;
        final double NIVELTRESFERMOTOR = 2.5;
        final double NIVELCUATROFFERMOTOR = 1.9;
       

        // Porsche gt3 rs
       
        //mejorar el cero a cien si el usuario mejora el motor del coche
        final double NIVELDOSPORMOTOR = 3.7;
        final double NIVELTRESPORMOTOR = 3.4;
        final double NIVELCUATROPORMOTOR = 2.9;
       

        // MOSTRAMOS LA EXPLICACION DEL JUEGO QUE YA ESTA MODULARIZADO

        mostrarExplicacion();

        /*
            

        =============================
        | SEEGUNDO BLOQUE DE CODIGO |
        =============================

        -EN ESTE BLOQUE LO QUE HAREMOS SERA MOSTRAR UN MENU AL USUARIO PARA QUE ELIGA QUE QUIERE HACER EN EL JUEGO
        -TENDRA QUE ELEGIR UNA OPCION VALIDA DEL 1 - 5 PERO SI INSERTA UN NUMERO MAYOR A 5 VA A VOLVER A ENSEÑAR EL MENU
        
        */

        while (opcion != 5) {

            System.out.println("1) Ver garaje.\n2) Comprar coches.\n3) Mejorar coche.\n4) Competir.\n5) Salir.\n");

            System.out.print("Marque la opcion que quiera: ");
            opcion = sc.nextInt();
            System.out.println(" ");

            /*
            
            ===========================
            | TERCER BLOQUE DE CODIGO |
            ===========================

            -EN ESTE BLOQUE CREAREMOS UNA ESTRUCTURA SWITCH PARA CADA CASO DEL MENU
            -EN CADA CASO DESARROLLAREMOS EL CODIGO QUE PERTENECE A ESE CASO

            */

            switch (opcion) {
                case 1:
                    System.out.println(ColoresJuego.CIAN + "-----BIENVENIDO A TU GARAJE-----\n" + ColoresJuego.RESET);

                    if (cochesComprados.size() > 0) {
                        System.out.println(ColoresJuego.CIAN +"-----TUS COCHES COMPRADOS-----\n"+ColoresJuego.RESET);
                        System.out.println("Coches en propiedad: " + cochesComprados + "\n");
                    }else{
                        if (cochesComprados.size() == 0){
                            System.out.println(ColoresJuego.CIAN+"-----TUS COCHES COMPRADOS-----\n"+ColoresJuego.RESET);
                            
                        }
                        System.out.println(ColoresJuego.ROJO +"====================================================");
                        System.out.println(" |Actualmente no tiene coches comprados en su garaje. |\nAcceda en ||Comprar Coches|| para tener un coche.  |");
                        System.out.println( "====================================================\n" + ColoresJuego.RESET);
                    }
                    break;
                case 2:

                    //DECLARO LA VARIABLE PARA COMPRAR EL COCHE 
                    int opcionComprarCoche;
                    
                    do {

                        mostrarTablaDeCaracteristicasDeCoches();

                        System.out.println(" ");
                        
                        System.out.println(ColoresJuego.VERDE + +"SALDO DISPONIBLE:\n" + saldoInicial + ColoresJuego.RESET);

                        System.out.println(ColoresJuego.CIAN+"-----ELIGA EL COCHE QUE QUIERA COMPRAR-----\n1) BMW M3 cs\n2) Mercedes AMG GT63\n3) Ferrari SF90\n4) Porsche GT3 RS\n5) Salir.\n"+ColoresJuego.RESET);
                        opcionComprarCoche = sc.nextInt(); 


                        /*
                        
                        VAMOS A CREAR UNA ESTRUCTURA DE TIPO SWITCH PARA CADA CASO DE CADA COCHE
                        EN CADA OPCION CREAMOS LA OPCION DE COMPRA DEL PRIMER COCHE
                        Y LAS REGLAS PARA SABER SI PUEDE COMPRAR EL COCHE CON EL SALDO

                        -IMPLEMENTARE LA FUNCION DE Thread.sleep PARA ESPERAR UNOS SEGUNDOS ANTES
                        DE MOSTRAR SI LA COMPRA FUE EXITOSA O EL SALDO ES INSUFICIENTE
                        
                        */
                                          
                
                        switch (opcionComprarCoche) {
                            case 1:
                                
                                if (saldoInicial >= PRECIO_BMW) {
                                    
                                    // PONEMOS LA FRASE DE COMRA EN CURSO PARA QUE SE SEPA QUE SE ESTA HACIENDO LA COMPRA
                                    System.out.println(ColoresJuego.VERDE ++"COMPRA EN CURSO...\n"+ColoresJuego.RESET);

                                    

                                    // HACEMOS UNA ESPERA DE 2 SEGUNDOS PARA HACER MAS REAL LA COMPRA
                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){ // CON InterruptedException CONTROLAMOS LOS ERRORES PARA QUE NO PUEDA SER INTERRIMPIDO POR OTRO HILO
                                        espera3Segundos.printStackTrace();
                                    }

                                    //  CON .contains COMPRUEBO SI ESE COCHE YA ESTA EN EL GARAJE, SI NO ESTA LO COMPRARA Y LO AÑADIRA A EL ARRAY LIST

                                    if (cochesComprados.contains(bmw)){
                                        System.out.println(ColoresJuego.ROJO+"No puedes comprar este coche otra vez, ya lo tienes"+ColoresJuego.RESET);
                                    }else{
                                        System.out.println(ColoresJuego.VERDE ++"¡¡¡Enhorabuenaa!!!, te acabas de comprar el coche: " + bmw + "\n"+ColoresJuego.RESET);
                                        saldoInicial = saldoInicial - PRECIO_BMW;
                                        cochesComprados.add(bmw); // añadimos el coche que a acaba de comprar a la lista de cochesComprados
                                        System.out.println("Se acaba de añadir a tu garaje el coche: " + bmw + "\n"); // le decimos que se acaba de añadir
                                        System.out.println("Saldo restante: " + saldoInicial + "\n");
                                    }

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera2Segundos){
                                        espera2Segundos.printStackTrace();
                                    }

                                } else{

                                    System.out.println(ColoresJuego.VERDE ++"COMPRA EN CURSO...\n"+ColoresJuego.RESET);

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }

                                    if (saldoInicial < PRECIO_BMW){
                                        System.out.println(ColoresJuego.ROJO+"¡¡¡ ERROR. SALDO INSUFICIENTE !!!\n"+ColoresJuego.RESET);
                                    }
                                }

                                

                                break;
                            case 2:

                                if (saldoInicial >= PRECIO_MERCEDES) {

                                    System.out.println(ColoresJuego.VERDE ++"COMPRA EN CURSO...\n"+ColoresJuego.RESET);

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }

                                    if (cochesComprados.contains(mercedes)){
                                        System.out.println(ColoresJuego.ROJO+"ERROR. No puedes comprar este coche ya lo tienes."+ColoresJuego.RESET);
                                    }else{
                                        System.out.println(ColoresJuego.VERDE ++"¡¡¡Enhorabuenaa!!!, te acabas de comprar el coche: " + mercedes + "\n"+ColoresJuego.RESET);
                                        saldoInicial = saldoInicial - PRECIO_MERCEDES;
                                        cochesComprados.add(mercedes);
                                        System.out.println("Se acaba de añadir a tu garaje el coche: " + mercedes + "\n");
                                        System.out.println("Saldo restante: " + saldoInicial + "\n");
                                    }

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera2Segundos){
                                        espera2Segundos.printStackTrace();
                                    }

                                } else{

                                    System.out.println(ColoresJuego.VERDE ++"COMPRA EN CURSO...\n"+ColoresJuego.RESET);

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }

                                    if (saldoInicial < PRECIO_MERCEDES){
                                        System.out.println(ColoresJuego.ROJO+"¡¡¡ ERROR. SALDO INSUFICIENTE !!!\n"+ColoresJuego.RESET);
                                    }
                                }

                                break;
                            case 3:

                                if (saldoInicial >= PRECIO_FERRARI) {

                                    System.out.println(ColoresJuego.VERDE ++"COMPRA EN CURSO...\n"+ColoresJuego.RESET);

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }

                                    if (cochesComprados.contains(ferrari)){
                                        System.out.println("ERROR. No puedes comprar este coche, ya lo tienes");
                                    }else{
                                        System.out.println("¡¡¡Enhorabuenaa!!!, te acabas de comprar el coche: " + ferrari + "\n");
                                        saldoInicial = saldoInicial - PRECIO_FERRARI;
                                        cochesComprados.add(ferrari);
                                        System.out.println("Se acaba de añadir a tu garaje el coche: " + ferrari + "\n");
                                        System.out.println("Saldo restante: " + saldoInicial + "\n");
                                    }

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera2Segundos){
                                        espera2Segundos.printStackTrace();
                                    }

                                } else{
                                    System.out.println("COMPRA EN CURSO...\n");
                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }
                                    if (saldoInicial < PRECIO_FERRARI){
                                        System.out.println("¡¡¡ ERROR. SALDO INSUFICIENTE !!!");
                                    }
                                }

                                break;
                            case 4:

                                if (saldoInicial >= PRECIO_PORSCHE) {
                                    System.out.println("COMPRA EN CURSO...\n");

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }

                                    if (cochesComprados.contains(porsche)){
                                        System.out.println("ERROR. No puede comprar este coche, ya lo tiene");
                                    }else{
                                        System.out.println("¡¡¡Enhorabuenaa!!!, te acabas de comprar el coche: " + porsche + "\n");
                                        saldoInicial = saldoInicial - PRECIO_PORSCHE;
                                        cochesComprados.add(porsche);
                                        System.out.println("Se acaba de añadir a tu garaje el coche: " + porsche + "\n");
                                        System.out.println("Saldo restante: " + saldoInicial + "\n");
                                    }

                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera2Segundos){
                                        espera2Segundos.printStackTrace();
                                    }

                                } else{
                                    System.out.println("COMPRA EN CURSO...\n");
                                    try {
                                        Thread.sleep(2000);
                                    } catch (InterruptedException espera3Segundos){
                                        espera3Segundos.printStackTrace();
                                    }

                                    if (saldoInicial < PRECIO_PORSCHE){
                                        System.out.println("¡¡¡ERROR. SALDO INSUFICIENTE !!!\n");
                                    }
                                }

                                break;

                            default:
                                break;
                        }

                    } while (opcionComprarCoche != 5);

                    break;

                    
                case 3:
                    
                    if (cochesComprados.size() == 0){
                        System.out.println("No puedes acceder al garaje ya que no tiene ningun coche :/\n");
                        break;
                    }

                    int k = 0;
                    int opcionModificacion = 0;
                    int cocheElegido;

                    // lo que hago aqui es que si el juegador mete una opcion que no corresponde a ningun puesto de el coche que tenga
                    // la pregunta se repetira hasta que meta la posicion en la que corresponda el coche que tenga el jugador

                    do {

                        System.out.println("-----BIENVENIDO AL TALLER-----\n");
                        System.out.println("-----TUS COCHES DISPONIBLES-----");
                        // imprimo todos los coches que el jugador tiene en el garaje
                        for (k = 0; k < cochesComprados.size(); k++){
                            System.out.println((k + 1) + ") " + cochesComprados.get(k));
                        }
                        System.out.print("¿Que coche quieres mejorar?: ");
                        cocheElegido = sc.nextInt();

                        //si el jugador introduce un numero superior o inferio a los coches que tiene en el garaje le dara error y el programa pregunta de nuevo

                        if (cocheElegido < 1 || cocheElegido > cochesComprados.size()){
                            System.out.println("ERROR. Opcion no valida intenlo de nuevo...\n");
                            try {
                                Thread.sleep(2000);
                            } catch (InterruptedException espera2Segundos){
                                espera2Segundos.printStackTrace();
                            }
                        }
                        
                    } while (cocheElegido < 1 || cocheElegido > cochesComprados.size());

                    int i = 0;

                    for (i = 0; i < cochesComprados.size(); i++){
                        System.out.println("Has elegido mejorar el coche -> " + cochesComprados.get(i));
                        
                        int j = 0;
                        System.out.println("-----COMPONENTES DEL COCHE A MEJORAR-----");
                        String[] componentesCochesMejorar = {"Motor 100 ", "Turbo 150 ", "Transmision 300 ", "Ruedas 230 "};

                        for (j = 0; j < componentesCochesMejorar.length; j++){
                            System.out.println((j + 1) + ")" + componentesCochesMejorar[j]);
                        }

                        do {
                                                        
                            System.out.print("¿Que componente del " + cochesComprados.get(i) + " va a querer mejorar?: \n" );
                            opcionModificacion = sc.nextInt();

                            if (opcionModificacion < 1 || opcionModificacion > componentesCochesMejorar.length){
                                System.out.println("ERROR. La opcion no es correcta. Intentelo de nuevo");
                                try {
                                    Thread.sleep(2000);
                                } catch (InterruptedException espera2Segundos){
                                    espera2Segundos.printStackTrace();
                                }
                            }                           

                            // subimos el motor de nivel

                            switch (opcionModificacion) {
                                case 1:
                                    //mejoramos el nivel del BMW
                                    
                                    if(cochesComprados.get(i).equals(bmw)){

                                        if(nivelesBmw[0] == 1){
                                            nivelesBmw[0] = 2;
                                            saldoInicial -= 100;
                                            System.out.println(ColoresJuego.VERDE +"Acabas de mejorar el motor al nivel -> " + nivelesBmw[0] + ColoresJuego.RESET);
                                            System.out.println(" CERO A CIEN ANTES: " + ceroCienBmw + "AHORA: " + NIVELDOSBMWMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[0] == 2){
                                            nivelesBmw[0] = 3;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesBmw[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELDOSBMWMOTOR + "AHORA: " + NIVELTRESBMWMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[0] == 3){
                                            nivelesBmw[0] = 4;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesBmw[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELTRESBMWMOTOR + " AHORA: " + NIVELCUATROBMWMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesBmw[0] == 4){
                                               System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }

                                    }
                                    
                                    //mejoramos el nivel de motor del Mercedes

                                    if(cochesComprados.get(i).equals(mercedes)){

                                        if(nivelesMer[0] == 1){
                                            nivelesMer[0] = 2;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesMer[0]);
                                            System.out.println("CERO A CIEN ANTES: " + ceroCienMer + " AHORA: " + NIVELDOSMERMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[0] == 2){
                                            nivelesMer[0] = 3;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesMer[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELDOSMERMOTOR + " AHORA: " + NIVELTRESMERMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[0] == 3){
                                            nivelesMer[0] = 4;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesMer[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELTRESMERMOTOR + "AHORA: " + NIVELCUATROMERMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesMer[0] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }

                                    }

                                    //mejoramos el nivel del motor del ferrari

                                    if(cochesComprados.get(i).equals(ferrari)){

                                        if(nivelesMer[0] == 1){
                                            nivelesFer[0] = 2;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesFer[0]);
                                            System.out.println("CERO A CIEN ANTES: " + ceroCienFer + " AHORA: " + NIVELDOSFERMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[0] == 2){
                                            nivelesFer[0] = 3;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesFer[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELDOSFERMOTOR + " AHORA: " + NIVELTRESFERMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[0] == 3){
                                            nivelesFer[0] = 4;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesFer[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELTRESFERMOTOR + " AHORA: " + NIVELCUATROFFERMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesFer[0] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }

                                    }
                                    
                                    //mejoramos el motor del porsche

                                    if(cochesComprados.get(i).equals(porsche)){

                                        if(nivelesPor[0] == 1){
                                            nivelesPor[0] = 2;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesPor[0]);
                                            System.out.println("CERO A CIEN ANTES: " + ceroCienPor + " AHORA: " + NIVELDOSPORMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[0] == 2){
                                            nivelesPor[0] = 3;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesPor[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELDOSPORMOTOR + " AHORA: " + NIVELTRESPORMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[0] == 3){
                                            nivelesPor[0] = 4;
                                            saldoInicial -= 100;
                                            System.out.println("Acabas de mejorar el motor al nivel -> " + nivelesPor[0]);
                                            System.out.println("CERO A CIEN ANTES: " + NIVELTRESPORMOTOR + " AHORA: " + NIVELCUATROPORMOTOR);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesPor[0] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    break;
                                case 2:

                                    //ahora vamos a mejorar

                                    // mejoraremos el turbo de cada coche

                                    if(cochesComprados.get(i).equals(bmw)){

                                        if(nivelesBmw[1] == 1){
                                            nivelesBmw[1] = 2;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesBmw[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[1] == 2){
                                            nivelesBmw[1] = 3;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesBmw[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[1] == 3){
                                            nivelesBmw[1] = 4;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesBmw[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesBmw[1] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    //mejoramos el turbo del mercedes

                                    if(cochesComprados.get(i).equals(mercedes)){

                                        if(nivelesMer[1] == 1){
                                            nivelesMer[1] = 2;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesMer[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[1] == 2){
                                            nivelesMer[1] = 3;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesMer[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[1] == 3){
                                            nivelesMer[1] = 4;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesMer[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesMer[1] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    // mejoramor turbo del ferrari

                                    if(cochesComprados.get(i).equals(ferrari)){

                                        if(nivelesFer[1] == 1){
                                            nivelesFer[1] = 2;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesPor[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[1] == 2){
                                            nivelesFer[1] = 3;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesPor[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[1] == 3){
                                            nivelesFer[1] = 4;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesPor[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesFer[1] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    // mejoramos turbo del porsche

                                    if(cochesComprados.get(i).equals(porsche)){

                                        if(nivelesPor[1] == 1){
                                            nivelesPor[1] = 2;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesPor[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[1] == 2){
                                            nivelesPor[1] = 3;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesPor[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[1] == 3){
                                            nivelesPor[1] = 4;
                                            saldoInicial -= 150;
                                            System.out.println("Acabas de mejorar el turbo al nivel -> " + nivelesPor[1]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesPor[1] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }
                                break;

                                case 3:

                                    // mejoramos la transmision de cada coche

                                    if(cochesComprados.get(i).equals(mercedes)){

                                        if(nivelesMer[2] == 1){
                                            nivelesMer[2] = 2;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel -> " + nivelesMer[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[2] == 2){
                                            nivelesMer[2] = 3;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel -> " + nivelesMer[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[2] == 3){
                                            nivelesMer[2] = 4;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel -> " + nivelesMer[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesMer[2] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    if(cochesComprados.get(i).equals(bmw)){

                                        if(nivelesBmw[2] == 1){
                                            nivelesBmw[2] = 2;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel -> " + nivelesBmw[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[2] == 2){
                                            nivelesBmw[2] = 3;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel -> " + nivelesBmw[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[2] == 3){
                                            nivelesBmw[2] = 4;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel -> " + nivelesBmw[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesBmw[2] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    if(cochesComprados.get(i).equals(ferrari)){

                                        if(nivelesFer[2] == 1){
                                            nivelesFer[2] = 2;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel ->" + nivelesFer[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[2] == 2){
                                            nivelesFer[2] = 3;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel ->" + nivelesFer[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[2] == 3){
                                            nivelesFer[2] = 4;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel ->" + nivelesFer[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesFer[2] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    if(cochesComprados.get(i).equals(porsche)){

                                        if(nivelesPor[2] == 1){
                                            nivelesPor[2] = 2;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel ->" + nivelesPor[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[2] == 2){
                                            nivelesPor[2] = 3;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel ->" + nivelesPor[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[2] == 3){
                                            nivelesPor[2] = 4;
                                            saldoInicial -= 300;
                                            System.out.println("Acabas de mejorar el transmision al nivel ->" + nivelesPor[2]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesPor[2] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    break;
                                
                                case 4:

                                    // mejoramos las ruedas de los coches

                                    if(cochesComprados.get(i).equals(bmw)){

                                        if(nivelesBmw[3] == 1){
                                            nivelesBmw[3] = 2;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesBmw[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[3] == 2){
                                            nivelesBmw[3] = 3;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesBmw[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesBmw[3] == 3){
                                            nivelesBmw[3] = 4;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesBmw[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesBmw[3] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    if(cochesComprados.get(i).equals(mercedes)){

                                        if(nivelesMer[3] == 1){
                                            nivelesMer[3] = 2;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesMer[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[3] == 2){
                                            nivelesMer[3] = 3;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesMer[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesMer[3] == 3){
                                            nivelesMer[3] = 4;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesMer[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesMer[3] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    if(cochesComprados.get(i).equals(ferrari)){

                                        if(nivelesFer[3] == 1){
                                            nivelesFer[3] = 2;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesFer[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[3] == 2){
                                            nivelesFer[3] = 3;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesFer[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesFer[3] == 3){
                                            nivelesFer[3] = 4;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesFer[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesFer[3] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }

                                    if(cochesComprados.get(i).equals(porsche)){

                                        if(nivelesPor[3] == 1){
                                            nivelesPor[3] = 2;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesPor[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[3] == 2){
                                            nivelesPor[3] = 3;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesPor[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else if(nivelesPor[3] == 3){
                                            nivelesPor[3] = 4;
                                            saldoInicial -= 230;
                                            System.out.println("Acabas de mejorar el ruedas al nivel ->" + nivelesPor[3]);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }else{
                                            if(nivelesPor[3] == 4){
                                                System.out.println("¡¡¡ NIVEL MAXIMO !!!");
                                            }
                                        }
                                    }


                            
                                default:
                                    if (opcionModificacion <= 5){
                                        break;
                                    }

                                    
                                    
                            }

                        } while (opcionModificacion < 1 || opcionModificacion > componentesCochesMejorar.length );
                    }

                    

                    break;
                case 4:

                    boolean cochesCero = false;

                    if (cochesComprados.size() == 0){
                    System.out.println("No puede competir todavia, Compre algun coche para competir...\n");
                    cochesCero = true;
                    }else{

                        // DECLARO LA VARIBALE PARA LA OPCION DEL CIRCUTO
                        int opcionCircuito;

                        System.out.println("-----BIENVENIDO A LOS CIRCUITOS-----\n");
                        System.out.println("Aqui tendras varios circuitos del mundo los cuales tendras que competir\npara ganar dinero y poder mejorar los coches\nde tu garaje.");

                        do {
                            
                            System.out.println("""
                            ===================================
                            | ELIJA EL CIRCUTO PARA COMPETIR: |
                            ===================================

                            1) Circuito de Monaco (Monaco)
                            2) Circuito de Jarama (España)
                            3) Circuito de Nurburgring (Alemania)
                            4) Circuito de Jerez (España)
                            5) Salir de circuitos

                            """);
                            
                            System.out.print("¿En cual va a competir?: ");
                            opcionCircuito = sc.nextInt();

                            // creamos la funcion random para poder mostrar si a perdido o a ganado
                            // declaro una variable para guardar la cantidad que el usuario va a apostar
                            // y despues creo otra variable para la victoria
                            // declaro la variable resultado para poder expresar que si sale 0 a perdido pero si sale uno a ganado

                            Random rndm = new Random();
                            double cantidadApostar = 0;
                            boolean victoria = false;
                            int resultado = rndm.nextInt(2);
                            // declaro un do while para que cuando el usuario tenga que apostar por la carrera tenga que meter si o si una cantidad inferior a su saldo

                            boolean salir = false;
                            boolean saldoCero = false;

                            do {

                                
                                
                                if (opcionCircuito == 1){
                                    System.out.println("A elegido usted el ciruito de Monaco (Monaco)\n");
                                    System.out.println("Saldo disponible: " + saldoInicial + "\n");
                                    
                                    
                                    // si el usuario mete una cantidda superior a su saldo preguntara otra vez al usuario que cantida quiere apostar
                                    do {
                                        System.out.print("Cuanta cantidad va a apostar, pulse 5 para salir: ");
                                        cantidadApostar = sc.nextDouble();

                                        if (cantidadApostar > saldoInicial){
                                            System.out.println("!!!!ERROR. La cantidad tiene que ser menor a su saldo!!!\n");
                                            
                                        }


                                    } while (cantidadApostar > saldoInicial);
                                    
                                    // si el usuario pulsa 5 saldra del circuito
                                    if (cantidadApostar == 5){
                                        System.out.println("Saliendo...");
                                        salir = true;
                                    }else{

                                        System.out.println("\n");
                                        System.out.println("Usted va a apostar -> " + cantidadApostar + " euros\n");

                                        // declaro variable para hacer una cuanta atras para empezar la carrera
                                        int cuentaAtras = 3;

                                        //creamos el bucle el cual va hacer la cuenta a tras para empezar la carrera

                                        for (cuentaAtras = 3; cuentaAtras >= 1; cuentaAtras--){
                                            System.out.println("la carrerra empieza en: " + cuentaAtras);
                                            try {
                                            Thread.sleep(1000);
                                            } catch (InterruptedException espera1Segundos){
                                                espera1Segundos.printStackTrace();
                                            }
                                        }
                                        System.out.println("!!! YAA ¡¡¡\n");
                                        System.out.println("Carrera en curso...");


                                        try {
                                            Thread.sleep(5000);
                                        } catch (InterruptedException espera5Segundos){
                                            espera5Segundos.printStackTrace();
                                        }

                                        if (resultado == 1){
                                            victoria = true;
                                            System.out.println("!!! A GANADOO ¡¡¡");
                                            System.out.println("Usted gana -> " +  " + " + cantidadApostar);
                                            saldoInicial += cantidadApostar;
                                            System.out.println("Saldo actual: " + saldoInicial);
                                        }else{
                                            victoria = false;
                                            saldoInicial -= cantidadApostar;
                                            System.out.println("Usted pierde -> " + " - " + cantidadApostar);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                            
                                        }

                                        try {
                                            Thread.sleep(2000);
                                        } catch (InterruptedException espera2Segundos){
                                            espera2Segundos.printStackTrace();
                                            break;
                                        }

                                    }

                                    


                                }else if (opcionCircuito == 2){
                                    System.out.println("A elegido usted el ciruito de Jarama (España)");
                                    System.out.println("Saldo disponible: " + saldoInicial + "\n");


                                    do {
                                        System.out.print("Cuanta cantidad va a apostar, pulse 5 para salir: ");
                                        cantidadApostar = sc.nextDouble();
                                        
                                        if (cantidadApostar > saldoInicial){
                                            System.out.println("!!!!ERROR. La cantidad tiene que ser menor a su saldo!!!\n");
                                            
                                        }


                                    } while (cantidadApostar > saldoInicial);

                                    if (cantidadApostar == 5){
                                        System.out.println("Saliendo...");
                                        salir = true;
                                    }else{

                                        System.out.println("\n");
                                        System.out.println("Usted va a apostar -> " + cantidadApostar + " euros\n");

                                        // declaro variable para hacer una cuanta atras para empezar la carrera
                                        int cuentaAtras = 3;

                                        //creamos el bucle el cual va hacer la cuenta a tras para empezar la carrera

                                        for (cuentaAtras = 3; cuentaAtras >= 1; cuentaAtras--){
                                            System.out.println("la carrerra empieza en: " + cuentaAtras);
                                            try {
                                            Thread.sleep(1000);
                                            } catch (InterruptedException espera1Segundos){
                                                espera1Segundos.printStackTrace();
                                            }
                                        }
                                        System.out.println("!!! YAA ¡¡¡\n");
                                        System.out.println("Carrera en curso...");


                                        try {
                                            Thread.sleep(5000);
                                        } catch (InterruptedException espera5Segundos){
                                            espera5Segundos.printStackTrace();
                                        }

                                        if (resultado == 1){
                                            victoria = true;
                                            System.out.println("!!! A GANADOO ¡¡¡");
                                            System.out.println("Usted gana -> " +  " + " + cantidadApostar);
                                            saldoInicial += cantidadApostar;
                                            System.out.println("Saldo actual: " + saldoInicial);
                                        }else{
                                            victoria = false;
                                            saldoInicial -= cantidadApostar;
                                            System.out.println("Usted pierde -> " + " - " + cantidadApostar);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }

                                        try {
                                            Thread.sleep(2000);
                                        } catch (InterruptedException espera2Segundos){
                                            espera2Segundos.printStackTrace();
                                            break;
                                        }

                                    }
                                    


                                }else if (opcionCircuito == 3){
                                    System.out.println("A elegido usted el ciruito de Nurburgrind (Alemania)");
                                    System.out.println("Saldo disponible: " + saldoInicial + "\n");
                                    

                                    do {
                                        System.out.print("Cuanta cantidad va a apostar, pulse 5 para salir: ");
                                        cantidadApostar = sc.nextDouble();
                                        
                                        if (cantidadApostar > saldoInicial){
                                            System.out.println("!!!!ERROR. La cantidad tiene que ser menor a su saldo!!!\n");
                                            
                                        }


                                    } while (cantidadApostar > saldoInicial);


                                    if(cantidadApostar == 5){
                                        System.out.println("Saliendo...");
                                        salir = true;
                                    }else{

                                        System.out.println("\n");
                                        System.out.println("Usted va a apostar -> " + cantidadApostar + " euros\n");

                                        // declaro variable para hacer una cuanta atras para empezar la carrera
                                        int cuentaAtras = 3;

                                        //creamos el bucle el cual va hacer la cuenta a tras para empezar la carrera

                                        for (cuentaAtras = 3; cuentaAtras >= 1; cuentaAtras--){
                                            System.out.println("la carrerra empieza en: " + cuentaAtras);
                                            try {
                                            Thread.sleep(1000);
                                            } catch (InterruptedException espera1Segundos){
                                                espera1Segundos.printStackTrace();
                                            }
                                        }
                                        System.out.println("!!! YAA ¡¡¡\n");
                                        System.out.println("Carrera en curso...");


                                        try {
                                            Thread.sleep(5000);
                                        } catch (InterruptedException espera5Segundos){
                                            espera5Segundos.printStackTrace();
                                        }

                                        if (resultado == 1){
                                            victoria = true;
                                            System.out.println("!!! A GANADOO ¡¡¡");
                                            System.out.println("Usted gana -> " +  " + " + cantidadApostar);
                                            saldoInicial += cantidadApostar;
                                            System.out.println("Saldo actual: " + saldoInicial);
                                        }else{
                                            victoria = false;
                                            saldoInicial -= cantidadApostar;
                                            System.out.println("Usted pierde -> " + " - " + cantidadApostar);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }

                                        try {
                                            Thread.sleep(2000);
                                        } catch (InterruptedException espera2Segundos){
                                            espera2Segundos.printStackTrace();
                                        
                                        }
                                    }

                                }else if (opcionCircuito == 4){

                                    System.out.println("A elegido usted el ciruito de Jerez (España)");
                                    System.out.println("Saldo disponible: " + saldoInicial + "\n");
                                    

                                    do {
                                        System.out.print("Cuanta cantidad va a apostar, pulse 5 para salir: ");
                                        cantidadApostar = sc.nextDouble();
                                        
                                        if (cantidadApostar > saldoInicial){
                                            System.out.println("!!!!ERROR. La cantidad tiene que ser menor a su saldo!!!\n");
                                            
                                        }


                                    } while (cantidadApostar > saldoInicial);

                                    if (cantidadApostar == 5){
                                        System.out.println("Saliendo...");
                                        salir = true;
                                    }else{

                                        System.out.println("\n");
                                        System.out.println("Usted va a apostar -> " + cantidadApostar + " euros\n");

                                        // declaro variable para hacer una cuanta atras para empezar la carrera
                                        int cuentaAtras = 3;

                                        //creamos el bucle el cual va hacer la cuenta a tras para empezar la carrera

                                        for (cuentaAtras = 3; cuentaAtras >= 1; cuentaAtras--){
                                            System.out.println("la carrerra empieza en: " + cuentaAtras);
                                            try {
                                            Thread.sleep(1000);
                                            } catch (InterruptedException espera1Segundos){
                                                espera1Segundos.printStackTrace();
                                            }
                                        }
                                        System.out.println("!!! YAA ¡¡¡\n");
                                        System.out.println("Carrera en curso...");


                                        try {
                                            Thread.sleep(5000);
                                        } catch (InterruptedException espera5Segundos){
                                            espera5Segundos.printStackTrace();
                                        }

                                        if (resultado == 1){
                                            victoria = true;
                                            System.out.println("!!! A GANADOO ¡¡¡");
                                            System.out.println("Usted gana -> " +  " + " + cantidadApostar);
                                            saldoInicial += cantidadApostar;
                                            System.out.println("Saldo actual: " + saldoInicial);
                                        }else{
                                            victoria = false;
                                            saldoInicial -= cantidadApostar;
                                            System.out.println("Usted pierde -> " + " - " + cantidadApostar);
                                            System.out.println("Saldo restante: " + saldoInicial);
                                        }

                                        try {
                                            Thread.sleep(2000);
                                        } catch (InterruptedException espera2Segundos){
                                            espera2Segundos.printStackTrace();
                                            break;
                                        }

                                    }     
                                }else{
                                    if (opcionCircuito == 5){
                                        System.out.println("Saliendo de circuitos...\n");
                                        salir = true;
                                    }
                                }
                            } while (!salir && saldoInicial > 0);
                        } while (opcionCircuito != 5 && saldoInicial > 0);
                    }

                    break;
                case 5:
                    System.out.println("Saliendo del juego...");
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException espera3Segundos){ // CON InterruptedException CONTROLAMOS LOS ERRORES PARA QUE NO PUEDA SER INTERRIMPIDO POR OTRO HILO
                            espera3Segundos.printStackTrace();
                    }
                default:
                    if (opcion > 5){
                        System.out.println("ERROR. Opcion no valida, debes marcar entre 1 y 5\n");
                    }
                   break;
            }
            
            if (saldoInicial <= 0 ){
                System.out.println("!!! NO PUEDE SEEERR, TE HAS QUEDADO SIN DINERO!!!\nYA NO PUEDES JUGAR MAS, LO SENTIMOS");
                break;
            }

        }

        sc.close();
    }
}