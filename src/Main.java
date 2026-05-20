import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        Scanner Lector = new Scanner(System.in);


        String[][] parqueadero = new String[4][5];
        int tipo=0; int cobro=0;
        int carro = 5000;
        int moto = 2000;
        int op = 0; int cortesia=0;
        String placa ;
        int piso;
        int puesto; int tiempo=0;

        for (int i = 0; i < parqueadero.length; i++) {
            for (int j = 0; j < parqueadero[i].length; j++) {
                parqueadero[i][j] = "VACIO";
            }
        }

        do {
            System.out.println("=================================");
            System.out.println("     SISTEMA DE PARQUEADERO      ");
            System.out.println("=================================");
            System.out.println("1. Ver mapa del parqueadero");
            System.out.println("2. Registrar ingreso por Placa");
            System.out.println("3. Registrar salida y cobrar");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            op = Lector.nextInt();

            switch (op) {

                case 1:
                    System.out.println(" este es el mapa de nuestro parqueadero ");

                    for (int i = 0; i < parqueadero.length; i++) {
                        System.out.print("Piso " + (i + 1) + " -> ");
                        for (int J = 0; J < parqueadero[i].length; J++) {
                            System.out.print(parqueadero[i][J] + "\t\t");
                        }

                        System.out.println();
                    }

                    System.out.println("=====================================");


                    break;

                case 2:

                    System.out.println("  --- REGISTRAR INGRESO --- ");
                    System.out.println(" ¿ que tipo de vehiculo vas a ingresar ");
                    System.out.println("""
                            1 CARRO
                            2 MOTO 
                            """);
                    tipo = Lector.nextInt();

                    if (tipo != 1 && tipo != 2) {
                        System.out.println("¡Tipo de vehículo no válido!");
                        break;
                    }

                    if (tipo == 1) {
                        System.out.println(" esta bien es  un carro ");
                        System.out.println(" cual es la placa de tu carro ");
                        placa = Lector.next().toUpperCase();
                        System.out.print("Ingrese el número de piso (1 a 4): ");
                        piso = Lector.nextInt() - 1;
                        System.out.print("Ingrese el número de puesto (1 a 5): ");
                        puesto = Lector.nextInt() - 1;
                        if (piso < 0 || piso >= 4 || puesto < 0 || puesto >= 5) {
                            System.out.println(" puesto o piso no validos intentelo de nuevo");
                        } else {
                            if (parqueadero[piso][puesto].equals("VACIO")) {

                                parqueadero[piso][puesto] = "CARRO-" + placa;
                                System.out.println("¡Carro registrado con éxito en el Piso " + (piso + 1) + ", Puesto " + (puesto + 1) + "!");

                            } else {
                                System.out.println("Lo sentimos, ese puesto ya está ocupado por otro vehículo.");
                            }
                        }
                    }
                         if ( tipo ==2 ){
                             System.out.println(" esta bien es  una moto ");
                             System.out.println(" cual es la placa de tu moto  ");
                             placa = Lector.next().toUpperCase();
                             System.out.print("Ingrese el número de piso (1 a 4): ");
                             piso = Lector.nextInt() - 1;
                             System.out.print("Ingrese el número de puesto (1 a 5): ");
                             puesto = Lector.nextInt() - 1;
                             if (piso < 0 || piso >= 4 || puesto < 0 || puesto >= 5) {
                                 System.out.println(" puesto o piso no validos intentelo de nuevo");
                             } else {
                                 if (parqueadero[piso][puesto].equals("VACIO")) {

                                     parqueadero[piso][puesto] = "MOTO-" + placa;
                                     System.out.println("¡Moto  registrada con éxito en el Piso " + (piso + 1) + ", Puesto " + (puesto + 1) + "!");
                                 } else {
                                     System.out.println("Lo sentimos, ese puesto ya está ocupado por otro vehículo.");
                                 }
                             }
                         }

                        break;

                case 3 :

                        System.out.println(" ---- RESGISTRAR SALIDA PARA COBRAR ");
                        System.out.println(" Ingrese el piso en que estaba su vehiculo ");
                        piso = Lector.nextInt() - 1;
                        System.out.println("y ahora el puesto , para realizar su cobro  ");
                        puesto = Lector.nextInt() - 1;

                    if (piso < 0 || piso >= 4 || puesto < 0 || puesto >= 5) {
                        System.out.println(" puesto o piso no validos intentelo de nuevo");
                    }
                    else {
                        if (parqueadero[piso][puesto].equals("VACIO")) {
                            System.out.println("En esa ubicación no hay ningún vehículo parqueado.");
                        } else {

                            System.out.println(" en nuestro parqueadero si estuviste 30 minutos o menos no te cobramos ");
                            System.out.println(" entonces dime ¿ estuviste mas de 30 minutos o mas de 30 min  ?");
                            System.out.println("""
                                     1:  mas de 30 minutos 
                                     2: menos de 30 minutos 
                                    """);
                            cortesia = Lector.nextInt();

                            if (cortesia == 1) {

                                System.out.println(" ¿ cuantas horas estuvo su vehiculo ?");
                                tiempo = Lector.nextInt();
                                String vehiculo = parqueadero[piso][puesto];

                                if (vehiculo.contains("CARRO")) {
                                    cobro = tiempo * carro;
                                }
                                if (vehiculo.contains("MOTO")) {
                                    cobro = tiempo * moto;
                                }

                                System.out.println("-----------------------------------------------------------------");
                                System.out.println(" --- RECIBO DE PAGO ---               ");
                                System.out.println(" el vehiculo que esta saliendo es " + vehiculo);
                                System.out.println(" por lo que el total a pagar por " + tiempo + " horas es " + cobro);

                                System.out.println("-----------------------------------------------------------------");

                            }

                            if (cortesia == 2) {
                                System.out.println(" EXELENTE! como estuviste 30 minutos o menos te queda gratis nuestro servico ,feliz viaje   ");
                            }

                            parqueadero[piso][puesto] = "VACIO";
                        }
                    }

                    break;

                case 4:


                    System.out.println("-------------------------------------------------------------------------------");
                    System.out.println("  ¡Gracias por usar nuestro parqueadero , te esperaremos de nuevo por aca   ");
                    System.out.println("                    ¡Que tengas un feliz día!         ");
                    System.out.println("--------------------------------------------------------------------------------");

                    break;


            }


        }while (op !=4);


    }
}


