package laboratorio.math;

import java.math.BigInteger;

public class UsoBigInteger {
    public static void main(String[] args) {
        // importacion
        BigInteger numeroBase = BigInteger.valueOf(25);
        int numeroExponenete = 33211;
        BigInteger resultadoDePotencia = numeroBase.pow(numeroExponenete);
        System.out.println("la potencia es de " + resultadoDePotencia );                    //resultado que estan sus completos
        System.out.println("total de caractere " + resultadoDePotencia.toString().length());  //total de sigitos


        BigInteger resultado = BigInteger.valueOf(2);
        resultado.add(BigInteger.ONE);
        System.out.println(resultado);                  //3

        resultado = resultado.add(BigInteger.ONE);
        System.out.println(resultado);
    }
}
