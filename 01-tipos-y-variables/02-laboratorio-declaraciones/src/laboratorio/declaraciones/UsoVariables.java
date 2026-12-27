package laboratorio.declaraciones;

public class UsoVariables {
    public static void main(String[] args) {
        int operador1, operador2, resultado;

        operador1 = 7;
        operador2 = 9;
        resultado = operador1 + operador2;

        System.out.println(resultado);          //16

        int op1 = 7, op2 = 9, res = op1 + op2;          //declaración e inicialización múltiple en línea:
        System.out.println("2da forma. " + op1  + " + " + op2  + "= " + resultado);
    }
}
