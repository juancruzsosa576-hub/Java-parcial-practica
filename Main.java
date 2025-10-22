public class Main {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();

        Empleado e1 = new Desarrollador("Ana", 250000, "Java");
        Empleado e2 = new Gerente("Luis", 300000, "Ventas");
        Empleado e3 = new Desarrollador("Marta", 280000, "Python");

        Empleado[] lista = { e1, e2, e3 };

        System.out.println("=== Mostrar información (Polimorfismo) ===");
        empresa.mostrarInformacion(e1);
        empresa.mostrarInformacion(e2);
        empresa.mostrarInformacion(e3);

        System.out.println("\n=== Ordenar por sueldo (descendente) ===");
        empresa.ordenarPorSueldo(lista);
        for (Empleado e : lista) {
            System.out.println(e.mostrarDatos());
        }

        System.out.println("\n=== Búsqueda por nombre ===");
        Empleado encontrado = empresa.buscarPorNombre(lista, "Marta");
        if (encontrado != null) {
            System.out.println("Empleado encontrado: " + encontrado.mostrarDatos());
        }
    }
}
