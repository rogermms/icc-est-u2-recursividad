public class App {
    public static void main(String[] args) throws Exception {
        runEjemplo1();
        System.out.println("-----------------------------------");
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();

    }
    /**
     * Ejemplo 1: Llamar a un met recursivo
     * sumaEnteros(num)
     * 
     * 5 -> 5+4+3+2+1 = 15
     */

    private static int sumaEnteros(int num){
        if(num == 1){
            return 1;
        }else{
            int resultado = num + sumaEnteros(num - 1); // Caso base(de finalizacion):suma el numero siguiente con el resultado ya conseguido de la suma anterior
            /*
            El bucle se crea por q la sumaEnteros necesita 
            saber el resultado de sumaEnteros(num(5) - 1) para poder sumarlo con num(5)
            entonces por eso va descendiendo hasta llegar a 1 y 
            luego va sumando los resultados de cada llamada recursiva
                5 + sumaEnteros(4)
                5 + (4 + sumaEnteros(3))
                5 + (4 + (3 + sumaEnteros(2)))
                5 + (4 + (3 + (2 + sumaEnteros(1))))
                5 + (4 + (3 + (2 + 1)))
                5 + (4 + (3 + 3))
                5 + (4 + 6)
                5 + 10
                15
            */
            System.out.println("El valor del resultado es: " + resultado);
            return resultado;
        }
    }
    private static void runEjemplo1(){
        int num = 5;
        int respuesta = sumaEnteros(num);
        System.out.println("La suma de enteros desde 1 hasta " + num + " es: " + respuesta);
    }

    private static int contarDigitos(int num){
       if (num < 10 && num >= 0){
            System.out.println("Se conto 1 digito en el numero " + num);
            return 1;
       } else{
            int resultado = 1 + contarDigitos(num/10);
            System.out.println("Se conto " + resultado + " digitos en el numero " + num);
            return resultado;
       }
    }

    /*
    
    */
    private static void runEjemplo2(){
        int num = 7351;
        int respuesta = contarDigitos(num);
        System.out.println("El número de dígitos en " + num + " es: " + respuesta);
    }

    private static int maximoArreglo(int arreglo[], int indice){
        if(indice == arreglo.length - 1){
            return arreglo[indice];
            /*
            si el indice es igual a la longitud del arreglo -1, 
            significa que hemos llegado al último elemento del arreglo. 
            En este caso, simplemente devolvemos el valor de ese último elemento 
            como el máximo encontrado hasta ahora.
            */
        } 
         /*
        Aqui empezamos a comparar el valor del elemento actual
         (arreglo[indice]) con el máximo encontrado en el resto del arreglo 
         (maximoSiguiente).
        */
        int maximoSiguiente = maximoArreglo(arreglo, indice +1);
        return Math.max(arreglo[indice], maximoSiguiente);
            
        
    }

    private static void runEjemplo3(){
        int arreglo[] = new int[]{10, 9, 5, 6, 3, 11, 22, 4};
        int indice = 0;
        int maximo = maximoArreglo(arreglo, indice);
        System.out.println("El valor maximo del arreglo es: " + maximo);       
    }

    private static boolean esPalindromo(String text, int inicio, int fin){
        if(inicio >= fin){
            /*
            Caso base 1: Si el índice de inicio es mayor o igual al índice de fin,
            significa que hemos comparado todos los caracteres y son iguales,
            */
            return true;
        } else if(text.charAt(inicio) != text.charAt(fin)){
            return false; 
            /*
            Caso base 2: Si los caracteres en las posiciones inicio y fin no son iguales,
            entonces el texto no es un palíndromo y se devuelve false.
            */
        } else{
            /*
            Caso recursivo: Si los caracteres en las posiciones inicio y fin son iguales,
            llamamos recursivamente a la función con los índices incrementados y decrementados.
            */
            return esPalindromo(text, inicio + 1, fin - 1);
        }
    }

    private static void runEjemplo4(){
        String text = "radar";
        boolean res = esPalindromo(text, 0, text.length() - 1);
        System.out.println("El texto " + text + " es un palíndromo: " + (res ? "Sí" : "No"));

    }
    
}
