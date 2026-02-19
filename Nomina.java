package nomina;
import java.util.Scanner;

public class Nomina {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int EMPLEADOS = 10;

        String[] nombres = new String[EMPLEADOS];
        String[] apellidos = new String[EMPLEADOS];
        double[] salariosMensuales = new double[EMPLEADOS];

        String[] departamentos = {
                "Ventas", "Contabilidad", "Gerencia", "RRHH", "Sistemas",
                "Marketing", "Produccion", "Logistica", "Soporte", "Direccion"
        };

        String[] codigos = new String[EMPLEADOS];
        int[] aniosIngreso = {2020, 2021, 2019, 2022, 2018, 2023, 2017, 2024, 2016, 2015};

        double[][] datos = new double[EMPLEADOS][9];

        int opcion;

        do {
            System.out.println("\n--- MENU NOMINA ---");
            System.out.println("1. Crear Nomina");
            System.out.println("2. Modificar Registro");
            System.out.println("3. Salir");
            System.out.print("Seleccione opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    for (int i = 0; i < EMPLEADOS; i++) {

                        System.out.println("\nEmpleado " + (i + 1));

                        System.out.print("Nombre: ");
                        nombres[i] = sc.nextLine();

                        System.out.print("Apellido: ");
                        apellidos[i] = sc.nextLine();

                        System.out.print("Salario mensual: ");
                        salariosMensuales[i] = sc.nextDouble();
                        sc.nextLine();

                        codigos[i] = (i + 1) + "" +
                                Character.toUpperCase(nombres[i].charAt(0)) +
                                Character.toUpperCase(apellidos[i].charAt(0)) +
                                aniosIngreso[i];

                        calcularNomina(i, salariosMensuales, datos);
                    }

                    mostrarNomina(EMPLEADOS, codigos, departamentos, nombres, apellidos, datos);
                    break;

                case 2:

                    System.out.print("Ingrese numero de empleado a modificar (1-10): ");
                    int mod = sc.nextInt() - 1;
                    sc.nextLine();

                    if (mod >= 0 && mod < EMPLEADOS) {

                        System.out.print("Nuevo Nombre: ");
                        nombres[mod] = sc.nextLine();

                        System.out.print("Nuevo Apellido: ");
                        apellidos[mod] = sc.nextLine();

                        System.out.print("Nuevo Salario mensual: ");
                        salariosMensuales[mod] = sc.nextDouble();
                        sc.nextLine();

                        codigos[mod] = (mod + 1) + "" +
                                Character.toUpperCase(nombres[mod].charAt(0)) +
                                Character.toUpperCase(apellidos[mod].charAt(0)) +
                                aniosIngreso[mod];

                        calcularNomina(mod, salariosMensuales, datos);

                        System.out.println("Registro modificado correctamente.");
                        mostrarNomina(EMPLEADOS, codigos, departamentos, nombres, apellidos, datos);

                    } else {
                        System.out.println("Empleado no valido.");
                    }

                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 3);

        sc.close();
    }

    public static void calcularNomina(int i, double[] salariosMensuales, double[][] datos) {

        double salarioMensual = salariosMensuales[i];
        double salarioAnual = salarioMensual * 12;

        
        double isrAnual = 0;

        if (salarioAnual <= 416220) {

            isrAnual = 0;

        } else if (salarioAnual <= 624329) {

            double excedente = salarioAnual - 416220;
            isrAnual = excedente * 0.15;

        } else if (salarioAnual <= 867123) {

            double excedente = salarioAnual - 624329;
            isrAnual = (excedente * 0.20) + 31216;

        } else {

            double excedente = salarioAnual - 867123;
            isrAnual = (excedente * 0.25) + 79776;
        }

        double isrMensual = isrAnual / 12;

        
        double prestamo = salarioMensual * 0.05;
        double sfs = salarioMensual * 0.0304;
        double sfse = salarioMensual * 0.0709;
        double afp = salarioMensual * 0.0287;
        double afpe = salarioMensual * 0.071;

        double totalDesc = prestamo + sfs + sfse + afp + afpe + isrMensual;
        double sueldoNeto = salarioMensual - totalDesc;

        datos[i][0] = salarioMensual;
        datos[i][1] = prestamo;
        datos[i][2] = sfs;
        datos[i][3] = sfse;
        datos[i][4] = afp;
        datos[i][5] = afpe;
        datos[i][6] = isrAnual;
        datos[i][7] = totalDesc;
        datos[i][8] = sueldoNeto;
    }

    public static void mostrarNomina(int EMPLEADOS, String[] codigos, String[] departamentos,
                                     String[] nombres, String[] apellidos, double[][] datos) {

        System.out.println("============================================================");
        System.out.println("NOMBRE: Mariel");
        System.out.println("APELLIDO: Sanchez");
        System.out.println("NUMERO: 27");
        System.out.println("PROFESOR: Jose Sierra");
        System.out.println("============================================================");

        System.out.printf("\n%-10s %-15s %-12s %-12s %-12s %-10s %-10s %-12s %-10s %-12s %-12s %-12s %-12s\n",
                "COD", "DEP", "NOMBRE", "APELLIDO", "SALARIO",
                "PREST", "SFS", "SFSE", "AFP", "AFPE",
                "ISR ANUAL", "TOTALDESC", "SUELDO");

        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < EMPLEADOS; i++) {

            System.out.printf("%-10s %-15s %-12s %-12s %-12.2f %-10.2f %-10.2f %-12.2f %-10.2f %-12.2f %-12.2f %-12.2f %-12.2f\n",
                    codigos[i],
                    departamentos[i],
                    nombres[i],
                    apellidos[i],
                    datos[i][0],
                    datos[i][1],
                    datos[i][2],
                    datos[i][3],
                    datos[i][4],
                    datos[i][5],
                    datos[i][6],
                    datos[i][7],
                    datos[i][8]);
        }
    }
}
