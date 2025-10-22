public class Empresa {

    // Ejercicio 3 – Polimorfismo
    public void mostrarInformacion(Empleado empleado) {
        System.out.println(empleado.mostrarDatos());
    }

    // Ejercicio 4 – Ordenamiento por sueldo (descendente)
    public void ordenarPorSueldo(Empleado[] empleados) {
        for (int i = 0; i < empleados.length - 1; i++) {
            for (int j = 0; j < empleados.length - 1 - i; j++) {
                if (empleados[j].getSueldo() < empleados[j + 1].getSueldo()) {
                    Empleado aux = empleados[j];
                    empleados[j] = empleados[j + 1];
                    empleados[j + 1] = aux;
                }
            }
        }
    }

    // Ejercicio 5 – Búsqueda por nombre
    public Empleado buscarPorNombre(Empleado[] empleados, String nombreBuscado) {
        for (Empleado e : empleados) {
            if (e.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return e;
            }
        }
        System.out.println("Empleado no encontrado: " + nombreBuscado);
        return null;
    }
}
