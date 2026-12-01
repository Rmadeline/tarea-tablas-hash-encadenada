public class Main {
    public static void main(String[] args) {
        // Creamos la tabla hash con capacidad 5 (sin escribir el nombre del parámetro)
        TablaHashEncadenada directorio = new TablaHashEncadenada(5);
        
        // Inserciones iniciales
        directorio.insertar("A1", "Ana Torres");
        directorio.insertar("B0", "Bruno Diaz");
        directorio.insertar("C1", "Carla Vera");
        
        System.out.println("--- ESTADO INICIAL DE LA TABLA ---");
        directorio.mostrarTabla();
        System.out.println("Buscar A1: " + directorio.buscar("A1"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));
        
        System.out.println("\n--- TODO 5: PRUEBAS DE COLISIONES, ACTUALIZACIÓN Y BORRADO ---");
        
        // Insertamos "D0" y "E2" (que generan colisiones en las cubetas)
        directorio.insertar("D0", "David Oña");
        directorio.insertar("E2", "Elena Espinoza");
        
        // Actualizamos el valor de "A1"
        directorio.insertar("A1", "Ana Torres Actualizada");

        // Eliminamos "B0"
        boolean eliminado = directorio.eliminar("B0");
        System.out.println("¿Se eliminó B0? " + eliminado);
        
        System.out.println("\n--- ESTADO FINAL DE LA TABLA Y FACTOR DE CARGA ---");
        directorio.mostrarTabla();..
    }
}