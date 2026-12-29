package laboratorio.math;

public class UsoCasting {

    public static void main(String[] args) {

        // lo haceJava imp
        int unidad = 9;
        double unidadDecimal = unidad;
        System.out.println(unidadDecimal);                //9.0 ; añadee l punto decimal

        // Expli(ita
        double total = 19.99;
        int totalEntero = (int) total;                      //19 ; pierde sus decimaLes
        System.out.println(totalEntero);
        System.out.println(" -- -- ");

        double inversionMensual = 250.245;
        int cantidadDeMeses = 4;

        System.out.println("1.ra Forma " + " " + (int)inversionMensual*cantidadDeMeses);  // 250*4 =1000
        System.out.println("2.da Forma" + " " + (int) (inversionMensual*cantidadDeMeses)); //250,945*4=1003


    }



}