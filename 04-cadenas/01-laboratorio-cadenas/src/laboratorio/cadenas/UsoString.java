package laboratorio.cadenas;

public class UsoString {
    public static void main(String[] args) {
        String nombreUno = "Zigo";
        String nombreDos = "Zigo";
        String nombreTres = new String("Hermes");

        System.out.println(nombreUno == nombreDos);     //vredad
        System.out.println(nombreUno == nombreTres);    //falso
        System.out.println(nombreUno.equals(nombreTres));       //compara->hermes
    }
}
