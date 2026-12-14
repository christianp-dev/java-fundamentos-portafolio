package laboratorio.tipos;

public class LaboratorioTipos {
    public static void main (String[] args){
        experimento01();
        experimento02();
        experimento03();
    }

    private static void experimento01() {
        System.out.println("Ejercicio.1: Rangos");
        System.out.println("byte min    " + Byte.MIN_VALUE); //prediccion. 0
        System.out.println("byte max    " + Byte.MAX_VALUE); //prediccion. 127
        System.out.println("short min: " + Short.MIN_VALUE); //pred.-UNMILLON
        System.out.println("short max: " + Short.MAX_VALUE); //pred. unmillon
        System.out.println("int min: " + Integer.MIN_VALUE); //pred. solo -z hasta 5millon negativos
        System.out.println("int max: " + Integer.MAX_VALUE); //pred. solo +z hasta 5miloines positivos
        System.out.println("long min: " + Long.MIN_VALUE); //pred. -Z milmillones
        System.out.println("long max: " + Long.MAX_VALUE);  //pred. +Z milmillones

    }

    public static void experimento02() {
        System.out.println("Ejercio.2: Desbordamiento");

        //declaracion e inci
        byte b = 127;

        //asignar e inici
        b = (byte) (b + 1);
        System.out.println("127 + 1 = " + b);  //rango desbordaddo


        // tipo de dato int
        int t = 2147483647;
        t = (int) (t + 1);  // supera el rango
        System.out.println("max value long + 1: " + t);


    }

    public static void experimento03(){
        System.out.println("Ejercicio.3: " );

        long t = 3000000000L;
        System.out.println("sufijo  " + t);

        /*
        long tr = 3000000000;       //java lo interpreta como int
        System.out.println("long tr = " + tr);
        */
    }
}
