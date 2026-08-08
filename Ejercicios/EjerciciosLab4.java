import java.util.Scanner;

// ============================================================================
// CLASES DE APOYO PARA LOS EJERCICIOS (No pueden ser 'public')
// ============================================================================

// --- Ejercicio 1: Animales ---
abstract class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public abstract void hacerSonido();
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }
    @Override
    public void hacerSonido() { System.out.println(nombre + " dice: ¡Guau guau!"); }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }
    @Override
    public void hacerSonido() { System.out.println(nombre + " dice: ¡Miau miau!"); }
}

// --- Ejercicio 2: Vehículos ---
class Vehiculo {
    private String marca;
    private String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarDatos() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo);
    }
}

class Carro extends Vehiculo {
    private int puertas;
    public Carro(String marca, String modelo, int puertas) {
        super(marca, modelo);
        this.puertas = puertas;
    }
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Carro | Puertas: " + puertas);
    }
}

class Moto extends Vehiculo {
    private boolean tieneSidecar;
    public Moto(String marca, String modelo, boolean tieneSidecar) {
        super(marca, modelo);
        this.tieneSidecar = tieneSidecar;
    }
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Moto | Sidecar: " + (tieneSidecar ? "Sí" : "No"));
    }
}

// --- Ejercicio 3: Pagos ---
abstract class Pago {
    protected double monto;
    public Pago(double monto) { this.monto = monto; }
    public abstract void procesarPago();
}

class PagoTarjeta extends Pago {
    private String numeroTarjeta;
    public PagoTarjeta(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }
    @Override
    public void procesarPago() {
        String ultimosDigitos = numeroTarjeta.length() >= 4 ? numeroTarjeta.substring(numeroTarjeta.length() - 4) : "****";
        System.out.println("Procesando pago con tarjeta (**** " + ultimosDigitos + ") por Q" + monto);
    }
}

class PagoEfectivo extends Pago {
    public PagoEfectivo(double monto) { super(monto); }
    @Override
    public void procesarPago() {
        System.out.println("Procesando pago en efectivo por Q" + monto);
    }
}

// --- Ejercicio 4: Biblioteca ---
class Material {
    private String titulo;
    private String autor;
    public Material(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    public void mostrarInformacion() {
        System.out.println("Título: " + titulo + " | Autor: " + autor);
    }
}

class Libro extends Material {
    private int paginas;
    public Libro(String titulo, String autor, int paginas) {
        super(titulo, autor);
        this.paginas = paginas;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Libro | Páginas: " + paginas);
    }
}

class Revista extends Material {
    private int edicion;
    public Revista(String titulo, String autor, int edicion) {
        super(titulo, autor);
        this.edicion = edicion;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Revista | Edición: Nº " + edicion);
    }
}

// --- Ejercicio 15: Empleados ---
abstract class Empleado {
    protected String nombre;
    protected String id;
    public Empleado(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }
    public abstract double calcularPago();
}

class EmpleadoTiempoCompleto extends Empleado {
    private double salarioMensual;
    public EmpleadoTiempoCompleto(String nombre, String id, double salarioMensual) {
        super(nombre, id);
        if (salarioMensual < 0) throw new IllegalArgumentException("El salario no puede ser negativo.");
        this.salarioMensual = salarioMensual;
    }
    @Override
    public double calcularPago() { return salarioMensual; }
}

class EmpleadoPorHoras extends Empleado {
    private int horasTrabajadas;
    private double tarifaPorHora;
    public EmpleadoPorHoras(String nombre, String id, int horasTrabajadas, double tarifaPorHora) {
        super(nombre, id);
        if (horasTrabajadas < 0 || tarifaPorHora < 0) throw new IllegalArgumentException("Valores no pueden ser negativos.");
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
    }
    @Override
    public double calcularPago() { return horasTrabajadas * tarifaPorHora; }
}

// --- Ejercicio 16: Productos ---
class Producto {
    protected String nombre;
    protected double precioBase;
    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }
    public double calcularPrecioFinal() { return precioBase; }
}

class ProductoFisico extends Producto {
    private double costoEnvio;
    public ProductoFisico(String nombre, double precioBase, double costoEnvio) {
        super(nombre, precioBase);
        this.costoEnvio = costoEnvio;
    }
    @Override
    public double calcularPrecioFinal() { return precioBase + costoEnvio; }
}

class ProductoDigital extends Producto {
    private double descuentoPorcentaje;
    public ProductoDigital(String nombre, double precioBase, double descuentoPorcentaje) {
        super(nombre, precioBase);
        this.descuentoPorcentaje = descuentoPorcentaje;
    }
    @Override
    public double calcularPrecioFinal() { return precioBase - (precioBase * (descuentoPorcentaje / 100.0)); }
}

// ============================================================================
// CLASE PRINCIPAL CON EL MENÚ
// ============================================================================
public class EjerciciosLab4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n==========================================");
            System.out.println("     LABORATORIO IV - MENÚ DE EJERCICIOS  ");
            System.out.println("==========================================");
            System.out.println(" 1. Sistema de Animales (Polimorfismo)");
            System.out.println(" 2. Sistema de Vehículos");
            System.out.println(" 3. Sistema de Pagos");
            System.out.println(" 4. Sistema de Biblioteca");
            System.out.println(" 5. Validación de Edad (Try-Catch)");
            System.out.println(" 6. División Segura");
            System.out.println(" 7. Entrada Numérica");
            System.out.println(" 8. Promedio de Notas");
            System.out.println(" 9. Número Mayor");
            System.out.println("10. Estadísticas Básicas");
            System.out.println("11. Clasificación de Edad");
            System.out.println("12. Menú Básico");
            System.out.println("13. Diagrama de Clases (Demostración)");
            System.out.println("14. Diagrama de Secuencia (Demostración)");
            System.out.println("15. Sistema de Empleados");
            System.out.println("16. Sistema de Productos");
            System.out.println(" 0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
                System.out.println("------------------------------------------");

                switch (opcion) {
                    case 1: ej1(); break;
                    case 2: ej2(); break;
                    case 3: ej3(); break;
                    case 4: ej4(); break;
                    case 5: ej5(sc); break;
                    case 6: ej6(sc); break;
                    case 7: ej7(sc); break;
                    case 8: ej8(sc); break;
                    case 9: ej9(sc); break;
                    case 10: ej10(sc); break;
                    case 11: ej11(sc); break;
                    case 12: ej12(sc); break;
                    case 13: ej13(); break;
                    case 14: ej14(); break;
                    case 15: ej15(); break;
                    case 16: ej16(); break;
                    case 0: System.out.println("¡Saliendo del programa!"); break;
                    default: System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número entero.");
            }
        } while (opcion != 0);

        sc.close();
    }

    // --- MÉTODOS DE CADA EJERCICIO ---

    private static void ej1() {
        System.out.println("[Ejercicio 1: Sistema de Animales]");
        Animal[] animales = { new Perro("Firulais"), new Gato("Michi") };
        for (Animal a : animales) {
            a.hacerSonido();
        }
    }

    private static void ej2() {
        System.out.println("[Ejercicio 2: Sistema de Vehículos]");
        Vehiculo c = new Carro("Toyota", "Corolla", 4);
        Vehiculo m = new Moto("Yamaha", "MT-07", false);
        c.mostrarDatos();
        System.out.println("---");
        m.mostrarDatos();
    }

    private static void ej3() {
        System.out.println("[Ejercicio 3: Sistema de Pagos]");
        Pago p1 = new PagoTarjeta(250.00, "1234567890123456");
        Pago p2 = new PagoEfectivo(85.50);
        p1.procesarPago();
        p2.procesarPago();
    }

    private static void ej4() {
        System.out.println("[Ejercicio 4: Sistema de Biblioteca]");
        Material l = new Libro("Cien Años de Soledad", "G. García Márquez", 417);
        Material r = new Revista("National Geographic", "Varios", 204);
        l.mostrarInformacion();
        System.out.println("---");
        r.mostrarInformacion();
    }

    private static void ej5(Scanner sc) {
        System.out.println("[Ejercicio 5: Validación de Edad]");
        try {
            System.out.print("Ingrese la edad: ");
            int edad = Integer.parseInt(sc.nextLine());
            if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa.");
            System.out.println("Edad registrada correctamente: " + edad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de Validación: " + e.getMessage());
        }
    }

    private static void ej6(Scanner sc) {
        System.out.println("[Ejercicio 6: División Segura]");
        try {
            System.out.print("Ingrese numerador: ");
            double num = Double.parseDouble(sc.nextLine());
            System.out.print("Ingrese denominador: ");
            double den = Double.parseDouble(sc.nextLine());

            if (den == 0) throw new ArithmeticException("No se puede dividir entre cero.");

            System.out.println("Resultado: " + (num / den));
        } catch (ArithmeticException e) {
            System.out.println("Error Matemático: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese números válidos.");
        }
    }

    private static void ej7(Scanner sc) {
        System.out.println("[Ejercicio 7: Entrada Numérica]");
        try {
            System.out.print("Ingrese un entero: ");
            int num = Integer.parseInt(sc.nextLine());
            System.out.println("Número ingresado con éxito: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingresó texto o un valor que no es un entero válido.");
        }
    }

    private static void ej8(Scanner sc) {
        System.out.println("[Ejercicio 8: Promedio de Notas]");
        double[] notas = new double[5];
        double suma = 0;
        try {
            for (int i = 0; i < 5; i++) {
                System.out.print("Ingrese nota " + (i + 1) + ": ");
                notas[i] = Double.parseDouble(sc.nextLine());
                suma += notas[i];
            }
            System.out.printf("El promedio de las 5 notas es: %.2f\n", (suma / 5));
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar una nota numérica válida.");
        }
    }

    private static void ej9(Scanner sc) {
        System.out.println("[Ejercicio 9: Número Mayor]");
        try {
            System.out.print("Número 1: ");
            int n1 = Integer.parseInt(sc.nextLine());
            System.out.print("Número 2: ");
            int n2 = Integer.parseInt(sc.nextLine());
            System.out.print("Número 3: ");
            int n3 = Integer.parseInt(sc.nextLine());

            int mayor = Math.max(n1, Math.max(n2, n3));
            System.out.println("El número mayor es: " + mayor);
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese valores enteros válidos.");
        }
    }

    private static void ej10(Scanner sc) {
        System.out.println("[Ejercicio 10: Estadísticas Básicas]");
        try {
            double[] nums = new double[5];
            System.out.print("Número 1: ");
            nums[0] = Double.parseDouble(sc.nextLine());
            double suma = nums[0], mayor = nums[0], menor = nums[0];

            for (int i = 1; i < 5; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                nums[i] = Double.parseDouble(sc.nextLine());
                suma += nums[i];
                if (nums[i] > mayor) mayor = nums[i];
                if (nums[i] < menor) menor = nums[i];
            }

            System.out.println("\n--- RESULTADOS ---");
            System.out.println("Suma: " + suma);
            System.out.println("Promedio: " + (suma / 5.0));
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese valores numéricos válidos.");
        }
    }

    private static void ej11(Scanner sc) {
        System.out.println("[Ejercicio 11: Clasificación de Edad]");
        try {
            System.out.print("Ingrese la edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            if (edad < 0) {
                System.out.println("Edad inválida.");
            } else if (edad <= 12) {
                System.out.println("Clasificación: Niño");
            } else if (edad <= 17) {
                System.out.println("Clasificación: Adolescente");
            } else {
                System.out.println("Clasificación: Adulto");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese un entero válido.");
        }
    }

    private static void ej12(Scanner sc) {
        System.out.println("[Ejercicio 12: Menú Básico]");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Seleccione sub-opción: ");
        try {
            int subOp = Integer.parseInt(sc.nextLine());
            System.out.print("Número A: ");
            double a = Double.parseDouble(sc.nextLine());
            System.out.print("Número B: ");
            double b = Double.parseDouble(sc.nextLine());

            if (subOp == 1) {
                System.out.println("Suma: " + (a + b));
            } else if (subOp == 2) {
                System.out.println("Resta: " + (a - b));
            } else {
                System.out.println("Sub-opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese un valor numérico.");
        }
    }

    private static void ej13() {
        System.out.println("[Ejercicio 13: Diagrama de Clases Estudiantes]");
        System.out.println("Muestra del diseño del modelo UML:\n");
        System.out.println(" +-------------------+");
        System.out.println(" |      Persona      |");
        System.out.println(" +-------------------+");
        System.out.println(" | - nombre: String  |");
        System.out.println(" | - id: String      |");
        System.out.println(" +-------------------+");
        System.out.println("           ^          ");
        System.out.println("           | (Herencia)");
        System.out.println(" +-------------------+         1..*  Asociación  * +-------------------+");
        System.out.println(" |    Estudiante     |----------------------------|       Curso       |");
        System.out.println(" +-------------------+                            +-------------------+");
        System.out.println(" | - carnet: String  |                            | - nombreCurso: Str|");
        System.out.println(" +-------------------+                            +-------------------+");
    }

    private static void ej14() {
        System.out.println("[Ejercicio 14: Diagrama de Secuencia - Consulta Estudiante]");
        System.out.println("Flujo de interacción:\n");
        System.out.println(" [Usuario]              [Sistema UI]              [Base de Datos]");
        System.out.println("     |                       |                           |");
        System.out.println("     |-- 1. Consultar(ID) -->|                           |");
        System.out.println("     |                       |-- 2. BuscarEstudiante() ->|");
        System.out.println("     |                       |<-- 3. Retornar Datos -----|");
        System.out.println("     |<-- 4. Mostrar Datos --|                           |");
    }

    private static void ej15() {
        System.out.println("[Ejercicio 15: Sistema de Empleados]");
        try {
            Empleado e1 = new EmpleadoTiempoCompleto("Carlos Gómez", "E001", 3500.00);
            Empleado e2 = new EmpleadoPorHoras("Ana López", "E002", 45, 15.00);

            System.out.println("Empleado Tiempo Completo: " + e1.nombre + " -> Pago: Q" + e1.calcularPago());
            System.out.println("Empleado Por Horas: " + e2.nombre + " -> Pago: Q" + e2.calcularPago());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ej16() {
        System.out.println("[Ejercicio 16: Sistema de Productos]");
        Producto pFisico = new ProductoFisico("Laptop HP", 4500.00, 150.00);
        Producto pDigital = new ProductoDigital("Licencia Antivirus", 300.00, 15.0);

        System.out.println("Producto Físico (" + pFisico.nombre + ") - Total: Q" + pFisico.calcularPrecioFinal());
        System.out.println("Producto Digital (" + pDigital.nombre + ") - Total: Q" + pDigital.calcularPrecioFinal());
    }
}1