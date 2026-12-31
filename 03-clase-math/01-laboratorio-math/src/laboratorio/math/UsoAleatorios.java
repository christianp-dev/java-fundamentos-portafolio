package laboratorio.math;

public class UsoAleatorios {
    public static void main(String[] args) {
        double decima = Math.random();                          //0.0   random-> hasta 1.0
        //
        System.out.println("double "+ decima);

        int menorQueCentenas = (int) (Math.random() *100);      // entero
        System.out.println("int "+ menorQueCentenas);

        int numeroRodondear = Math.round((float) (Math.random()*100));
        System.out.println("floaat "+ numeroRodondear);
    }
}
