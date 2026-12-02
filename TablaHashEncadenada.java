import java.util.Locale;

public class TablaHashEncadenada {
    private NodoHash[] tabla;
    private int capacidad;
    private int cantidadElementos;

    public TablaHashEncadenada(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new NodoHash[capacidad];
        this.cantidadElementos = 0;
    }

    public int calcularIndice(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    }

   public void insertar(String clave, String valor) {
    int indice = calcularIndice(clave);
    NodoHash actual = tabla[indice];
    
    // Recorrer la lista para verificar si la clave ya existe
    while (actual != null) {
        if (actual.clave.equals(clave)) {
            actual.valor = valor; // Actualiza el valor si ya existía
            return;
        }
        actual = actual.siguiente;
    }
    
    // Si no existe, crea el nodo y lo inserta al inicio de la cubeta
    NodoHash nuevo = new NodoHash(clave, valor);
    nuevo.siguiente = tabla[indice];
    tabla[indice] = nuevo;
    cantidadElementos++;  // Actualizacion evidencia
    }

   public String buscar(String clave) {
    int indice = calcularIndice(clave);
    NodoHash actual = tabla[indice];
    
    // Recorrer la cadena buscando la clave
    while (actual != null) {
        if (actual.clave.equals(clave)) {
            return actual.valor; // Retorna el valor si lo encuentra
        }
        actual = actual.siguiente;
    }
    return null; // Retorna null si no existe
}

public boolean eliminar(String clave) {
    int indice = calcularIndice(clave);
    NodoHash actual = tabla[indice];
    NodoHash anterior = null;
    
    while (actual != null) {
        if (actual.clave.equals(clave)) {
            if (anterior == null) {
                tabla[indice] = actual.siguiente; // Era el primer nodo de la cubeta
            } else {
                anterior.siguiente = actual.siguiente; // Nodo intermedio o final
            }
            cantidadElementos--;
            return true;
        }
        anterior = actual;
        actual = actual.siguiente;
    }
    return false;
}

    public double calcularFactorCarga() {
    return (double) cantidadElementos / capacidad;
}

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            StringBuilder sb = new StringBuilder("Cubeta [" + i + "] -> ");
            NodoHash actual = tabla[i];
            if (actual == null) {
                sb.append("vacia");
            } else {
                while (actual != null) {
                    sb.append("(").append(actual.clave).append(": ").append(actual.valor).append(")");
                    if (actual.siguiente != null) {
                        sb.append(" -> ");
                    }
                    actual = actual.siguiente;
                }
            }
            System.out.println(sb.toString());
        }
        System.out.println("Elementos: " + cantidadElementos + " | Factor de carga lambda: " + String.format(Locale.US, "%.2f", calcularFactorCarga()));
    }
}
