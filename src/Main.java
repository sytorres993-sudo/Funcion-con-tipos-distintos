import java.util.function.Function;

/**
 * Clase genérica Transformador que aplica una función a un valor
 * @param <T> Tipo del valor de entrada
 * @param <R> Tipo del valor de salida
 */
class Transformador<T, R> {
    /**
     * Aplica una función a un valor
     * @param valor El valor a transformar
     * @param func La función que realiza la transformación
     * @return El resultado de aplicar la función al valor
     */
    public R aplicar(T valor, Function<T, R> func) {
        return func.apply(valor);
    }
}

public class Main {
    public static void main(String[] args) {
        // Crear una instancia del Transformador que convierte Integer a String
        Transformador<Integer, String> transformador = new Transformador<>();

        // Definir la función que calcula el cuadrado y lo convierte a String
        Function<Integer, String> funcionCuadrado = num -> String.valueOf(num * num);

        // Probar la conversión: 5 -> 25 como String
        int numero = 5;
        String resultado = transformador.aplicar(numero, funcionCuadrado);

        System.out.println("Número original: " + numero);
        System.out.println("Número al cuadrado como String: " + resultado);
        System.out.println("Tipo del resultado: " + resultado.getClass().getSimpleName());

        // Prueba adicional con otros números
        System.out.println("\nPruebas adicionales:");
        for (int n : new int[]{2, 3, 4, 10}) {
            System.out.println(n + " → " + transformador.aplicar(n, funcionCuadrado));
        }
    }
}

