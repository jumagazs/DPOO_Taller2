package uniandes.dpoo.estructuras.logica;

import java.util.HashMap;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre arreglos de enteros y de cadenas.
 *
 * Todos los métodos deben operar sobre los atributos arregloEnteros y arregloCadenas.
 * 
 * No pueden agregarse nuevos atributos.
 * 
 * Implemente los métodos usando operaciones sobre arreglos (ie., no haga cosas como construir listas para evitar la manipulación de arreglos).
 */
public class SandboxArreglos
{
    /**
     * Un arreglo de enteros para realizar varias de las siguientes operaciones.
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private int[] arregloEnteros;

    /**
     * Un arreglo de cadenas para realizar varias de las siguientes operaciones
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private String[] arregloCadenas;

    /**
     * Crea una nueva instancia de la clase con los dos arreglos inicializados pero vacíos (tamaño 0)
     */
    public SandboxArreglos( )
    {
        arregloEnteros = new int[]{};
        arregloCadenas = new String[]{};
    }

    /**
     * Retorna una copia del arreglo de enteros, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de enteros
     */
    public int[] getCopiaEnteros( ) //OK
    {
    	int tamaño = this.arregloEnteros.length;
    	int[] copiaEnteros = new int[tamaño];
    	
    	for(int i = 0; i < tamaño; i++) {
    		copiaEnteros[i] = this.arregloEnteros[i];
    	}
    	
        return copiaEnteros;
    }

    /**
     * Retorna una copia del arreglo de cadenas, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de cadenas
     */
    public String[] getCopiaCadenas( ) //OK
    {
    	int tamaño = this.arregloCadenas.length;
    	String[] copiaCadenas = new String[tamaño];
    	
    	for(int i = 0; i < tamaño; i++) {
    		copiaCadenas[i] = this.arregloCadenas[i];
    	}
    	
        return copiaCadenas;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de enteros
     * @return
     */
    public int getCantidadEnteros( ) //OK
    {
        return this.arregloEnteros.length;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de cadenas
     * @return
     */
    public int getCantidadCadenas( ) //OK
    {
 
        return this.arregloCadenas.length;
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param entero El valor que se va a agregar.
     */
    public void agregarEntero( int entero ) //Ok
    {
    	int[] arregloGrande = new int[this.arregloEnteros.length + 1];
    	
    	for(int i = 0; i < this.arregloEnteros.length; i++) {
    		arregloGrande[i] = this.arregloEnteros[i];
    	}
    	
    	arregloGrande[this.arregloEnteros.length] = entero;
    	
    	this.arregloEnteros = arregloGrande;
    	
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena( String cadena ) //Ok
    {
    	String[] arregloGrande = new String[this.arregloCadenas.length + 1];
    	
    	for(int i = 0; i < this.arregloCadenas.length; i++) {
    		arregloGrande[i] = this.arregloCadenas[i];
    	}
    	
    	arregloGrande[this.arregloCadenas.length] = cadena;
    	
    	this.arregloCadenas = arregloGrande;

    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de enteros
     * @param valor El valor que se va eliminar
     */
    public void eliminarEntero( int valor ) //Ok
    {
    	int apariciones = contarApariciones(valor);
    	int tamaño = getCantidadEnteros();
    	int[] nuevo = new int[tamaño-apariciones];
    	int j = 0;
    	for(int i = 0; i < tamaño;i++) {
    		int elemento = this.arregloEnteros[i];
    		if( elemento != valor) {
    			nuevo[j] = this.arregloEnteros[i];
    			j++;
    		}
    	}
    	
    	this.arregloEnteros = nuevo;

    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena ) //Ok
    {
    	int apariciones = contarApariciones(cadena);
    	int tamaño = getCantidadCadenas();
    	String[] nuevo = new String[tamaño-apariciones];
    	int j = 0;
    	for(int i = 0; i < tamaño;i++) {
    		String elemento = this.arregloCadenas[i];
    		if( !elemento.equalsIgnoreCase(cadena)) {
    			nuevo[j] = this.arregloCadenas[i];
    			j++;
    		}
    	}
    	
    	this.arregloCadenas = nuevo;

    }

    /**
     * Inserta un nuevo entero en el arreglo de enteros.
     * 
     * @param entero El nuevo valor que debe agregarse
     * @param posicion La posición donde debe quedar el nuevo valor en el arreglo aumentado. Si la posición es menor a 0, se inserta el valor en la primera posición. Si la
     *        posición es mayor que el tamaño del arreglo, se inserta el valor en la última posición.
     */
    public void insertarEntero( int entero, int posicion ) //Ok
    {
    		int tamaño = this.arregloEnteros.length;
    		int[] nuevo = new int[tamaño + 1];
    		
    		if (posicion > tamaño) {
    			posicion = tamaño;
    		}
    		
    		else if( posicion < 0 ) {
    			posicion = 0;
    		}
    		
    		for(int i = 0; i < posicion;i++) {
    			nuevo[i] = this.arregloEnteros[i];
    		}
    		
    		nuevo[posicion] = entero;
    		
    		for(int i = posicion; i < tamaño; i++) {
    			nuevo[i + 1] = this.arregloEnteros[i]; 
    		}
    		
    		this.arregloEnteros = nuevo;
    }

    /**
     * Elimina un valor del arreglo de enteros dada su posición.
     * @param posicion La posición donde está el elemento que debe ser eliminado. Si el parámetro posicion no corresponde a ninguna posición del arreglo de enteros, el método
     *        no debe hacer nada.
     */
    public void eliminarEnteroPorPosicion( int posicion ) //Ok
    {
   
    	int tamaño = getCantidadEnteros();
    	if(posicion >= 0 && posicion < tamaño) {
    		int[] nuevo = new int[tamaño-1];
        	int j = 0;
        	for(int i = 0; i <  tamaño;i++) {
        		if(posicion != i) {
        			nuevo[j] = this.arregloEnteros[i];
        			j++;
        		}
        	}
        	this.arregloEnteros = nuevo;
    	}
    	
    		
    }

    /**
     * Reinicia el arreglo de enteros con los valores contenidos en el arreglo del parámetro 'valores' truncados.
     * 
     * Es decir que si el valor fuera 3.67, en el nuevo arreglo de enteros debería quedar el entero 3.
     * @param valores Un arreglo de valores decimales.
     */
    public void reiniciarArregloEnteros( double[] valores ) //Ok
    {
    	this.arregloEnteros = new int[valores.length];
    	for(int i = 0; i < valores.length;i++) {
    		this.arregloEnteros[i] = (int) (valores[i]); 
    	}
    }

    /**
     * Reinicia el arreglo de cadenas con las representaciones como Strings de los objetos contenidos en el arreglo del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Un arreglo de objetos
     */
    public void reiniciarArregloCadenas( Object[] objetos ) //Ok
    {
    	this.arregloCadenas = new String[objetos.length];
    	for(int i = 0; i < objetos.length;i++) {
    		this.arregloCadenas[i] = objetos[i].toString(); 
    	}
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores sean positivos.
     * 
     * Es decir que si en una posición había un valor negativo, después de ejecutar el método debe quedar el mismo valor muliplicado por -1.
     */
    public void volverPositivos( ) // OK
    {
    	for(int i = 0; i < this.arregloEnteros.length; i++) {
    		if (this.arregloEnteros[i] < 0) {
    			this.arregloEnteros[i] = this.arregloEnteros[i] * (-1);
    		}
    	}
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores queden organizados de menor a mayor.
     */
    public void organizarEnteros( )
    {
    	int tamaño = this.arregloEnteros.length;
    	
    	for(int i = 0; i < tamaño - 1; i++) {
    		
    	
            for(int j = 0; j < tamaño - 1 - i; j++) {
            	if(this.arregloEnteros[j] > this.arregloEnteros[j + 1]) {
            		int temporal = this.arregloEnteros[j];
                    this.arregloEnteros[j] = this.arregloEnteros[j + 1];
                    this.arregloEnteros[j + 1] = temporal;
            	}
            	
            }
    	}
    }

    /**
     * Modifica el arreglo de cadenas para que todos los valores queden organizados lexicográficamente.
     */
    public void organizarCadenas( )
    {
    	int tamaño = this.arregloCadenas.length;
    	
    	for(int i = 0; i < tamaño - 1; i++) {
    		
            for(int j = 0; j < tamaño - 1 - i; j++) {
            	if(this.arregloCadenas[j].compareToIgnoreCase(this.arregloCadenas[j + 1]) > 0) {
                    String temporal = this.arregloCadenas[j];
                    this.arregloCadenas[j] = this.arregloCadenas[j + 1];
                    this.arregloCadenas[j + 1] = temporal;
            	}
            }
    	}
    }

    /**
     * Cuenta cuántas veces aparece el valor recibido por parámetro en el arreglo de enteros
     * @param valor El valor buscado
     * @return La cantidad de veces que aparece el valor
     */
    public int contarApariciones( int valor ) //Ok
    {
    	int apariciones = 0;
    	for( int i = 0; i< this.arregloEnteros.length; i++) {
    		if (this.arregloEnteros[i] == valor) {
    			apariciones++;
    		}
    	}
        return apariciones;
    }

    /**
     * Cuenta cuántas veces aparece la cadena recibida por parámetro en el arreglo de cadenas.
     * 
     * La búsqueda no debe diferenciar entre mayúsculas y minúsculas.
     * @param cadena La cadena buscada
     * @return La cantidad de veces que aparece la cadena
     */
    public int contarApariciones( String cadena ) // ok
    {
    	int apariciones = 0;
    	for( int i = 0; i< this.arregloCadenas.length; i++) {
    		if (this.arregloCadenas[i] != null && this.arregloCadenas[i].equalsIgnoreCase(cadena)) {
    			apariciones++;
    		}
    	}
        return apariciones;
    }

    /**
     * Busca en qué posiciones del arreglo de enteros se encuentra el valor que se recibe en el parámetro
     * @param valor El valor que se debe buscar
     * @return Un arreglo con los números de las posiciones del arreglo de enteros en las que se encuentra el valor buscado. Si el valor no se encuentra, el arreglo retornado
     *         es de tamaño 0.
     */
    public int[] buscarEntero( int valor ) //Ok
    {

    	int apariciones = contarApariciones(valor);
    	int[] indices = new int[apariciones];
    	int i = 0;
    	int j = 0;
    	while (i < apariciones) {
    		if (this.arregloEnteros[j] == valor) {
    			indices[i] = j;
    			i++;
    		}
    		j++;
    	}
        return indices;
    }

    /**
     * Calcula cuál es el rango de los enteros (el valor mínimo y el máximo).
     * @return Un arreglo con dos posiciones: en la primera posición, debe estar el valor mínimo en el arreglo de enteros; en la segunda posición, debe estar el valor máximo
     *         en el arreglo de enteros. Si el arreglo está vacío, debe retornar un arreglo vacío.
     */
    public int[] calcularRangoEnteros( ) // Ok
    {
    	
    	if(this.arregloEnteros.length == 0) {
    		return new int[] {};
    	}
    	
    	int[] rango = new int[2];
    	rango[0] = this.arregloEnteros[0];
    	rango[1] = this.arregloEnteros[0];
    	for(int i = 1; i < this.arregloEnteros.length; i++) {
    		if(this.arregloEnteros[i] > rango[1]) {
    			rango[1] = this.arregloEnteros[i];
    		}
    		if(this.arregloEnteros[i] < rango[0]) {
    			rango[0] = this.arregloEnteros[i];
    		}
    	}
    	
        return rango;
    }

    /**
     * Calcula un histograma de los valores del arreglo de enteros y lo devuelve como un mapa donde las llaves son los valores del arreglo y los valores son la cantidad de
     * veces que aparece cada uno en el arreglo de enteros.
     * @return Un mapa con el histograma de valores.
     */
    public HashMap<Integer, Integer> calcularHistograma( ) //Ok
    {
    	
    	HashMap<Integer, Integer> histograma = new HashMap<>();
        for(int i = 0; i < this.arregloEnteros.length; i++) {
        	int valor = this.arregloEnteros[i];
        	if (!histograma.containsKey(valor)) {
        		histograma.put(valor, this.contarApariciones(valor));
        	}
        }
    	return histograma;
    }

    /**
     * Cuenta cuántos valores dentro del arreglo de enteros están repetidos.
     * @return La cantidad de enteos diferentes que aparecen más de una vez
     */
    public int contarEnterosRepetidos( ) //Ok
    {
    	int repetidos = 0;
    	HashMap<Integer,Integer> histograma = calcularHistograma();
    	for (int valor : histograma.keySet()) {
    	    if(histograma.get(valor) > 1) {
    	    	repetidos++;
    	    }
    	}
    	return repetidos;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica si son iguales, es decir que contienen los mismos elementos exactamente en el mismo orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los arreglos son idénticos y false de lo contrario
     */
    public boolean compararArregloEnteros( int[] otroArreglo ) //Ok
    {
    	boolean iguales = true;
    	int tamañoOtro = otroArreglo.length;
    	int tamaño = this.arregloEnteros.length;
    	
    	if (tamañoOtro != tamaño) {
    		iguales = false;
    	}
    	else {
    		for( int i = 0; i < tamaño; i++) { 
    			if(otroArreglo[i] != this.arregloEnteros[i]) {
    				iguales = false;
    			}
   
    		}
    	}
    	
        return iguales;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica que tengan los mismos elementos, aunque podría ser en otro orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los elementos en los dos arreglos son los mismos
     */
    public boolean mismosEnteros( int[] otroArreglo ) //OK
    {
    	boolean iguales = true;
    	int tamañoOtro = otroArreglo.length;
    	int tamaño = this.arregloEnteros.length;
    	
    	if (tamañoOtro != tamaño) {
    		iguales = false;
    	}
    	else {
    		for( int i = 0; i < tamaño; i++) { 
    			
    			boolean contiene = false;
    			
    			for(int j = 0; j < tamaño; j++) {
    				if (otroArreglo[i] == this.arregloEnteros[j]) {
    					contiene = true;
    				}
    			}
    				
    			if (!contiene) {
    				iguales = false;
    			}
    		}
    	}
    	
        return iguales;
    }

    /**
     * Cambia los elementos del arreglo de enteros por una nueva serie de valores generada de forma aleatoria.
     * 
     * Para generar los valores se debe partir de una distribución uniforme usando Math.random().
     * 
     * Los números en el arreglo deben quedar entre el valor mínimo y el máximo.
     * @param cantidad La cantidad de elementos que debe haber en el arreglo
     * @param minimo El valor mínimo para los números generados
     * @param maximo El valor máximo para los números generados
     */
    public void generarEnteros( int cantidad, int minimo, int maximo ) //OK
    {
    	this.arregloEnteros = new int[cantidad];
    	for(int i = 0; i < cantidad; i++) {
    		this.arregloEnteros[i] = (int) (Math.random()*(maximo-minimo + 1) + minimo);
    	}
    }

}
