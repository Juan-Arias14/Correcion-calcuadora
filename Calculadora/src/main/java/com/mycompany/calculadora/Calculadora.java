
package com.mycompany.calculadora;
import java.util.Scanner;
public class Calculadora {

    public static void main(String[] args) {
        int n1= 0, n2= 0;
        double q= 0;
        double n3=0, n4=0;
        int opc;
        Clculadora objeto=new Clculadora();
        Scanner entrada=new Scanner (System.in);
        do{
            System.out.println("Calculadora");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Seno");
            System.out.println("6. Coseno");
            System.out.println("7. Tangente");
            System.out.println("8. Raiz enecima");
            System.out.println("9. Potencia enesima");
            System.out.println("10. Calcular IVA");
            System.out.println("0. Salir");
            opc= entrada.nextInt();
            if (opc ==1 || opc ==2 || opc==3 || opc ==4){
                 System.out.println("Ingrese el dato 1 y el dato 2");
                 n1=entrada.nextInt();
                 n2=entrada.nextInt();           
            } else if (opc==8){
                System.out.println("Ingrese el numero y el indice de la raiz");
                n3=entrada.nextDouble();
                n4=entrada.nextDouble();
            }else if (opc==9){
                System.out.println("Ingrese la base y el exponente");
                n3=entrada.nextDouble();
                n4=entrada.nextDouble();
            }else if (opc==10){
                System.out.println("Ingrese el precio y el porcentaje de IVA");
                n1=entrada.nextInt();
                n2=entrada.nextInt();
            }
            else if (opc ==5 || opc ==6 || opc==7){
                System.out.println("Ingrese el numero para la funcion");
                q=entrada.nextDouble();
            }
            else {
                System.out.println("Opcion invaida");
            }
           switch (opc){
               case 1:
                   objeto.n1=n1;
                   objeto.n2=n2;
                   int rta= objeto.suma();
                   System.out.println("El resultado de la suma es "+objeto.suma());
                   break;
               case 2:
                   System.out.println("El resultado de la resta es: "+objeto.resta(n1, n2));
                   break;
               case 3:
                   System.out.println("El resultado de la multiplicacion es: "+objeto.mult(n1, n2));
                   break;
               case 4:
                   System.out.println("El resultado de la division es: "+objeto.div(n1, n2));
                   break;
               case 5:
                   System.out.println("El resultado del seno es: "+objeto.seno(q));
                   break;
               case 6:
                   System.out.println("El resultado del coseno es: "+objeto.coseno(q));
                   break;
               case 7:
                   System.out.println("El resultado de la tangente es: "+objeto.tangente(q));
                   break;
               case 8:
                   System.out.println("El resultado de la raiz es: "+objeto.r(n3, n4));
                   break;
               case 9:
                   System.out.println("El resultado de la potencia es: "+objeto.p(n3, n4));
                   break;
               case 10:
                   System.out.println("Su total con iva es de: "+objeto.iva(n1, n2));
                   break;
               case 0:
                   System.out.println("Adios");
                   break;
               default :
           }  
        }while (opc !=0);
    }
}
