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

        System.out.println("-- --");
        //Promocion de tipos
        byte numeroElegidoUno = 64;
        byte numeroElegidoDos = 64;

        System.out.println(((Object) numeroElegidoUno).getClass().getSimpleName());  //(object-> javab)
        System.out.println((byte) (numeroElegidoUno + numeroElegidoUno));   //int 128, rsp. -128
        System.out.println(((Object)(numeroElegidoUno + numeroElegidoDos)).getClass().getSimpleName() );    //byte, 64+64=128, int

    }
}
