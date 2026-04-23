import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class PruebaEmpleado {
    public static void main(String[] args) {
        try {
            BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Ingrese el nombre del empleado 1: ");
            String nombre1 = lector.readLine();
            System.out.println("Ingrese el apellido del empleado 1: ");
            String apellido1 = lector.readLine();
            System.out.println("Ingrese el salario del empleado 1: ");
            double salario1 = Double.parseDouble(lector.readLine());

            System.out.println("Ingrese el nombre del empleado 2: ");
            String nombre2 = lector.readLine();
            System.out.println("Ingrese el apellido del empleado 2: ");
            String apellido2 = lector.readLine();
            System.out.println("Ingrese el salario del empleado 2: ");
            double salario2 = Double.parseDouble(lector.readLine());

            Empleado empleado1 = new Empleado(nombre1, apellido1, salario1);
            Empleado empleado2 = new Empleado(nombre2, apellido2, salario2);

            System.out.println("Sin aumento");
            System.out.println(empleado1);
            System.out.println(empleado2);

            empleado1.setSalario(empleado1.getSalario() * 1.10);
            empleado2.setSalario(empleado2.getSalario() * 1.10);

            System.out.println("Con aumento");
            System.out.println(empleado1);
            System.out.println(empleado2);

        } catch (IOException e) {
            System.out.println("Error al leer los datos");
        }
    }
}