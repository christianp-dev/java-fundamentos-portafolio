package laboratorio.math;

public class UsoMath {

    public static void main(String[] args) {

        int raiz = (int) Math.sqrt(9);                       //3
        double raiz2 = Math.sqrt(9);                         //3.0
        double raiz3 = Math.sqrt(10);                       //3. y lasposicionesdelosdecimales posd.TODS? resp.15-17cifras

        System.out.println("Tipo int32 👀:  " + raiz);           //32b
        System.out.println("Tipo double: " + raiz2);            //64b
        System.out.println("Tipo double (RAIZ no exacta): " + raiz3);

        //producto
        double precio = 5.56;

        System.out.println("tipo declarado como double->: "+ precio +" es "+ (int) precio); //5
        System.out.println("funcion Math-> : " + precio + " devuelve " + Math.round(precio) );

        // round y pow
        double num1 = 9.7;
        int redondeado = (int) Math.round(num1);
        System.out.println(redondeado);                                                 //10

        System.out.println(Math.pow(2, 5));                                                 //2ala5 sin decimal?
        System.out.println( " -- - ");

        //API
        int precioServicioA = 900;
        int precioServicioB = 1150;

        int precioServicio = Math.max(precioServicioA, precioServicioB);        //precioA
        System.out.println(precioServicio);
        System.out.println(Math.min(precioServicioA, precioServicioB));         //precioB

        //potencia
        System.out.println("- -");
        double octeto = Math.pow(2,7);
        System.out.println("el resultado es: " + octeto );      //128

        //desbordamiento
        System.out.println("--");
        int numeroBase = 25;
        int numeroExponente = 260;
        int fueraDeRango = (int) Math.pow(numeroBase, numeroExponente);
        System.out.println("Resulatado de " + numeroBase + " ^" +  numeroExponente + " = " + fueraDeRango); //int-> tiene un limite

        //abs
        System.out.println("ABS");
        System.out.println(Math.abs(-18));                      //18
        System.out.println(Math.max(-18, -12));                 //-12

        //metodos adicionales clase amth
        System.out.println("-Math.");
        System.out.println(Math.min(256, 512));             //256
        System.out.println(Math.round(4.5));                //5
        System.out.println(Math.floor(4.5));                //4.0
        System.out.println(Math.ceil(4.5));                 //5.0


    }

}
