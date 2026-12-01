package ejercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	  public static void main(String[] args) throws IOException {

	        BufferedReader entrada = new BufferedReader( new InputStreamReader(System.in));
	        CodigoLimpio p1= new CodigoLimpio(1,"Patatas bravas","Entrantes",6.50,true);
	        CodigoLimpio p2= new CodigoLimpio(2,"Croquetas","Entrantes",8.50,true);
	        CodigoLimpio p3= new CodigoLimpio(3,"Paella","Plato principal",14.00,true);
	        CodigoLimpio p4= new CodigoLimpio(4,"Solomillos","Carnes",18.50,true);
	        CodigoLimpio p5= new CodigoLimpio(5,"Flamenquin","Carnes",12.00,true);
	        CodigoLimpio p6= new CodigoLimpio(6,"Tarta de queso","Postres",7.00,true);
		  	CodigoLimpio p7= new CodigoLimpio(7,"Bebidas","Refrescos",2.50,true);

		  boolean repetir:true;

		  do{
			System.out.println("CARTA DEL RESTAURANTE");
            System.out.println("1. Patatas bravas");
            System.out.println("2. Croquetas");
            System.out.println("3. Paella");
            System.out.println("4. Solomillo");
            System.out.println("5. Flamenquin");
            System.out.println("6. Tarta de queso");
            System.out.println("7. Refresco");
            System.out.println("0. Salir");

            System.out.println("Elige un producto:");

            opcion = Integer.parseInt(entrada.readLine());

            switch (opcion) {

                case 1:
                    p1.printAll();
                    break;

                case 2:
                    p2.printAll();
                    break;

                case 3:
                    p3.printAll();
                    break;

                case 4:
                    p4.printAll();
                    break;

                case 5:
                    p5.printAll();
                    break;

                case 6:
                    p6.printAll();
                    break;

                case 7:
                    p7.printAll();
                    break;

                case 0:
                    repetir = false;
                    System.out.println("Gracias por visitar nuestro restaurante.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (repetir);
    }
}
