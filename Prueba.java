import java.lang.System;
import java.lang.Math;
public class Prueba {
    public static final int PRIMER_NUMERO = 1;
    public static final int ULTIMO_NUMERO = 10000;
   
    public static long tiempoEnImprimirNumeros()
    {
        long inicio = System.currentTimeMillis();
        int i = PRIMER_NUMERO;
        while (i <= ULTIMO_NUMERO) {
            System.out.println(i);
            i++;
        }
        long fin = System.currentTimeMillis();
        return fin - inicio;
    }
}