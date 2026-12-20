package laboratorio.operadores;

public class Aritmeticos {
    public static void main(String[] args) {
        //declaracioneinicializacion
        int a = 17;
        int b = 2;
        System.out.println("variable a + b es: " + (a+b));                      // mensaje y resultado
        System.out.println("Multiplicación " + a + " * " + b + " = " + (a*b));
        System.out.println("a / b = " + (a/b));
        System.out.println("Variable a: " + a);
        System.out.println("Variable b: " + b);
        System.out.println("Sustraccion: " + a + " - " + b + " = " + (a-b));
        System.out.println("a % b = entero " + (a % b));

        double num1 = 7;
        double num2 = 3;

        System.out.println("num1 % num2 = double "+ (num1 % num2));  //entero con cero decimas (d).    d-c-m- .dm.cm

        double val1 = 27;
        double val2 = 10;
        System.out.println("val 1 % val2 = double " + (val1%val2) + ".");    //7

        System.out.println("=".repeat(50));

        System.out.println(1 + 3 * 4);  //13; orden de operaciones
        System.out.println((1+3)*4);    //4 * 4; precedencia

        System.out.println("=".repeat(50));
        System.out.println(180 / 3 * 6);   //60*6   ;l.r
        System.out.println(180 / (3*6));   //180/18

        System.out.println("=".repeat(50));
        //
        System.out.println("A un producto se requiere separar en: dolares y centavos: ejm ¢240");
        int totalCentavos = 240;

        int dolares = totalCentavos / 100;                                                  //240÷100
        int centavos = totalCentavos % 100;                                                 //residuo

        System.out.println("Ej- "+ totalCentavos + "¢ son: " + "$" + dolares + " y " + centavos + " centavos.");
        System.out.println("double");

        double precio1 = 19.99;
        System.out.println(precio1 % 20);




    }
}
