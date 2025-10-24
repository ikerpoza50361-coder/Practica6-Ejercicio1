import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static String nombre1;
    private static int unidades1;
    private static LocalDate fecha2;

    public static void main(String[] args) {
        int contador = 1;
        String nombre = "";
        String nombreuni = "";
        String nombrefecha = "";
        int unidades = 0;
        LocalDate fecha = LocalDate.of(2500,1,1);
        try {
            do {
                System.out.printf("""
            
            ----------------------------------------
            Añade el Producto numero %s
            ----------------------------------------
            
            """, contador);
                pedirproducto();

                contador++;
                if (nombre1.length() > nombre.length()) {
                    nombre = nombre1;
                }
                if (unidades1 > unidades) {
                    nombreuni = nombre1;
                    unidades = unidades1;
                }
                if (fecha2.isBefore(fecha)) {
                    nombrefecha = nombre1;
                    fecha = fecha2;
                }
                System.out.print("""
            ----------------------------------------
            El producto se ha agregado correctamente
            ----------------------------------------
            """);
            } while (contador <= 10);
        }

        catch (Exception e) {
            System.out.println(e.getClass().getName());
        }
        System.out.printf(""" 
                ---------------------------------------------------
                El producto con el nombre mas largo es: %s
                El producto con el mayor numero de unidades es: %s
                El producto que antes caduca es: %s
                """, nombre, nombreuni,nombrefecha);
    }

    public static void pedirproducto() {
        System.out.println("Dime el nombre del producto:");
        nombre1 = sc.nextLine();
        Pattern p = Pattern.compile("^[a-zA-Z]+$");
        Matcher m = p.matcher(nombre1);
        if (m.matches()) {
            pedirunidades();
        }else {
            System.out.println("El nombre del producto es incorrecto. Vuelve a intentarlo");
            pedirproducto();
        }
    }

    public static void pedirunidades() {
        try {
            System.out.println("Dime el numero de unidades:");
            unidades1 = sc.nextInt();
            if (unidades1 < 0) {
                System.out.println("Las unidades no puede ser negativas. Vuelve a intentarlo");
                pedirunidades();
            }
            sc.nextLine();
            pedirfecha();
        }catch (InputMismatchException e) {
            System.out.println("El numero es incorrecto. Vuelve a intentarlo");
            sc.nextLine();
            pedirunidades();
        }
    }

    public static void pedirfecha() {
        try {
            System.out.println("Dime la fecha de caducidad: (dia/mes/año)");
            String fecha1 = sc.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            fecha2 = LocalDate.parse(fecha1, formatter);
        }
        catch (DateTimeParseException e) {
            System.out.println("El fecha es incorrecta. Vuelve a intentarlo");
            pedirfecha();
        }
    }
}