package laboratorio.cadenas;

public class ManipulacionCadenas {
    public static void main(String[] args) {
        //P
        String nombreProducto = "Correa ajustable .";
        System.out.println("Mi variable tiene "+ nombreProducto.length() + " caracteres");  //imp->18
        System.out.println("El ultimo caracter es-> " + nombreProducto.charAt(16));          //imp-> vacio

        //P
        String codigoProducto = "PET-ARN-M-NEGRO";
        System.out.println("El primer caracter es: " + codigoProducto.charAt(0)); // -> p

        //V

        String registroProducto = "El codigo de producto PET-ARN-L-ROS con nombre " +
                "Arnés acolchado talla L rosado tiene costo de $3.00 y precio de $6.50" +
                " con 100 existencias.";
        System.out.println("Se vendieron una decena de "+ registroProducto.substring(47,78)+"a las 15:00 PM");  //inicia 0

        //
        System.out.println("=".repeat(50));
        String tallaArnes1 = "L";
        String tallaArnes2 = "l";

        System.out.println(tallaArnes1.equals(tallaArnes2));   //f
        System.out.println(tallaArnes1.equalsIgnoreCase(tallaArnes2));  //t

        String tallaArnes3 = new String("S"); //adicional
        System.out.println(tallaArnes1==tallaArnes3);         //f



     }
}








