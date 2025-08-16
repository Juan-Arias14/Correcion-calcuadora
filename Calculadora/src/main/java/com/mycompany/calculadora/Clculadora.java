
package com.mycompany.calculadora;

public class Clculadora {
    public int n1, n2, result;
    public double n3, n4, rt;
    
    public int suma (){
        return n1+n2;
    }
    public int resta (int a, int b){
        n1=a;
        n2=b;
        result=n1-n2;
        return result;
    }
    public int mult(int a, int b){
        n1=a;
        n2=b;
        result=n1*n2;
        return result;
    }
     public double div(int a, int b){
        n1=a;
        n2=b;
        result=n1/n2;
        return result;
    }
     public double seno (double n){
         return Math.sin(n);
     }
      public double coseno (double n){
         return Math.cos(n);
     }
       public double tangente (double n){
         return Math.tan(n);
     }
       public double r (double a, double b){
          n3= a;
          n4= b;
          rt= Math.pow(a, 1.0/ b);
          return rt;
       }
       public double p (double a, double b){
           n3= a;
           n4= b;
           rt=Math.pow(a, b);
           return rt;
       }
       public double iva (double a, double b){
           n3=a;
           n4=b;
           double iva = a*(b/100);
           double total =a + iva;
           System.out.println("IVA: " + iva);
           System.out.println("Total con IVA: " + total);
           return total;
       }
}
