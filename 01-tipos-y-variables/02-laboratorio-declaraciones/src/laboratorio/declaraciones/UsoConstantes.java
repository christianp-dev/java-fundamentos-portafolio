package laboratorio.declaraciones;

public class UsoConstantes {

    // CONSTANTES de clase (t)                                      sw
    private static final int SEGUNDOS_POR_HORA = 3600;          //60 sec <-> 1m y 1h <-> 60 min
    private static final int SEGUNDOS_POR_MINUTO = 60;          // 60 sec <-> 1min
    private static final int MINUTOS_POR_HORA = 60;             // 60 min <-> 1h
    private static final int HORAS_POR_DIA = 24;                // 24h <-> 1d

    public static void main(String[] args) {

        //horas a minutos
        int horas = 8;

        // conversion xh -> xmin
        int minutos = horas * MINUTOS_POR_HORA;

        // RESULTADo
        System.out.println("A) RESULTADO: " + horas + "h a min son: " + minutos + " min.");  // 8*60


        //CASOB
        double horasAdicionales = 9.5;
        double minutosAdicionales = horasAdicionales * MINUTOS_POR_HORA;

        System.out.println("B) RESULTADO: " + horasAdicionales + " h son " + minutosAdicionales + " minutos."); //9.5*60

        //CASO C
        //CUANTOS SEGUNDOS HAY EN DOS DIAS
        int dias = 2;
        int segundos = dias * HORAS_POR_DIA * SEGUNDOS_POR_HORA;

        System.out.println("C) RESULTADO: " + dias + " dias son: " + segundos + " segundos." );  //2*24*3600




    }




}
