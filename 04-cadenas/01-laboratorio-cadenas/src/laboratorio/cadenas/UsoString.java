package laboratorio.cadenas;

public class UsoString {
    public static void main(String[] args) {
        String nombreUno = "Zigo";
        String nombreDos = "Zigo";
        String nombreTres = new String("Hermes");

        System.out.println(nombreUno == nombreDos);     //vredad
        System.out.println(nombreUno == nombreTres);    //falso
        System.out.println(nombreUno.equals(nombreTres));       //compara->hermes

        // metodos de string
        String productoUno = "chamPú";

        System.out.println("Metodo");
        System.out.println(productoUno.length());                           //6
        System.out.println(productoUno.toUpperCase());                      //CHAMPU
        System.out.println(productoUno);                                      // champu


    }
}
