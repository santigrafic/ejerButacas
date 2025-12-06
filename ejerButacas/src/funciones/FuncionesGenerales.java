package funciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FuncionesGenerales {

    public static int comprobarMenu() {

        int seleccion_menu_inicial = 0;
        String texto_menu_inicial = "Selecciona COMPRAR ENTRADA (Introduce 1), DEVOLVER ENTRADA (Introduce 2), VER RECINTO (Introduce 3) o SALIR (Introduce 0) y pulsa ENTER";
        Scanner sc = new Scanner(System.in);
        boolean continuar;

        do {
            try {
                continuar = false;
                System.out.println(texto_menu_inicial);
                seleccion_menu_inicial = sc.nextInt();
                while (seleccion_menu_inicial != 1 && seleccion_menu_inicial != 2 && seleccion_menu_inicial != 3 && seleccion_menu_inicial != 0) {
                    System.out.println("Inserta una opción válida");
                    System.out.println(texto_menu_inicial);
                    seleccion_menu_inicial = sc.nextInt();
                }
            } catch (InputMismatchException ex) {
                System.err.println("Introduce un valor correcto");
                sc.next();
                continuar = true;
            }
        } while (continuar == true);
        return seleccion_menu_inicial;
    }

    public static int comprobarEntradas(String opcionElegida, int entradasTotales) {
        String opcion = opcionElegida;
        int entrada_usuario = 0;
        boolean continuar = true;
        Scanner sc = new Scanner(System.in);
        int entradas_totales = entradasTotales;
        do {
            try {
                continuar = false;
                System.out.println("Introduce el número de entrada que quieras " + opcion + ", de la 1 a la " + entradas_totales + " o introduce 0 para volver al menú principal. Después pulsa ENTER");
                entrada_usuario = sc.nextInt();
                while (entrada_usuario < 0 || entrada_usuario > entradas_totales) {
                    System.out.println("Inserta una opción válida");
                    System.out.println("Introduce el número de entrada que quieras " + opcion + ", de la 1 a la " + entradas_totales + " o introduce 0 para volver al menú principal. Después pulsa ENTER");
                    entrada_usuario = sc.nextInt();
                }
            } catch (InputMismatchException ex) {
                System.err.println("Introduce un valor correcto");
                sc.next();
                continuar = true;
            }
        } while (continuar == true);
        return entrada_usuario;
    }

    //FUNCIÓN PARA CAMBIAR ELE STILO DE LOS TEXTOS. NO FUNCIONA EN WINDOWS
    public class ConsoleColors {
        // Reset
        public static final String RESET = "\033[0m";  // Text Reset

        // Regular Colors
        public static final String BLACK = "\033[0;30m";   // BLACK
        public static final String RED = "\033[0;31m";     // RED
        public static final String GREEN = "\033[0;32m";   // GREEN
        public static final String YELLOW = "\033[0;33m";  // YELLOW
        public static final String BLUE = "\033[0;34m";    // BLUE
        public static final String PURPLE = "\033[0;35m";  // PURPLE
        public static final String CYAN = "\033[0;36m";    // CYAN
        public static final String WHITE = "\033[0;37m";   // WHITE

        // Bold
        public static final String BLACK_BOLD = "\033[1;30m";  // BLACK
        public static final String RED_BOLD = "\033[1;31m";    // RED
        public static final String GREEN_BOLD = "\033[1;32m";  // GREEN
        public static final String YELLOW_BOLD = "\033[1;33m"; // YELLOW
        public static final String BLUE_BOLD = "\033[1;34m";   // BLUE
        public static final String PURPLE_BOLD = "\033[1;35m"; // PURPLE
        public static final String CYAN_BOLD = "\033[1;36m";   // CYAN
        public static final String WHITE_BOLD = "\033[1;37m";  // WHITE

        // Underline
        public static final String BLACK_UNDERLINED = "\033[4;30m";  // BLACK
        public static final String RED_UNDERLINED = "\033[4;31m";    // RED
        public static final String GREEN_UNDERLINED = "\033[4;32m";  // GREEN
        public static final String YELLOW_UNDERLINED = "\033[4;33m"; // YELLOW
        public static final String BLUE_UNDERLINED = "\033[4;34m";   // BLUE
        public static final String PURPLE_UNDERLINED = "\033[4;35m"; // PURPLE
        public static final String CYAN_UNDERLINED = "\033[4;36m";   // CYAN
        public static final String WHITE_UNDERLINED = "\033[4;37m";  // WHITE

        // Background
        public static final String BLACK_BACKGROUND = "\033[40m";  // BLACK
        public static final String RED_BACKGROUND = "\033[41m";    // RED
        public static final String GREEN_BACKGROUND = "\033[42m";  // GREEN
        public static final String YELLOW_BACKGROUND = "\033[43m"; // YELLOW
        public static final String BLUE_BACKGROUND = "\033[44m";   // BLUE
        public static final String PURPLE_BACKGROUND = "\033[45m"; // PURPLE
        public static final String CYAN_BACKGROUND = "\033[46m";   // CYAN
        public static final String WHITE_BACKGROUND = "\033[47m";  // WHITE

        // High Intensity
        public static final String BLACK_BRIGHT = "\033[0;90m";  // BLACK
        public static final String RED_BRIGHT = "\033[0;91m";    // RED
        public static final String GREEN_BRIGHT = "\033[0;92m";  // GREEN
        public static final String YELLOW_BRIGHT = "\033[0;93m"; // YELLOW
        public static final String BLUE_BRIGHT = "\033[0;94m";   // BLUE
        public static final String PURPLE_BRIGHT = "\033[0;95m"; // PURPLE
        public static final String CYAN_BRIGHT = "\033[0;96m";   // CYAN
        public static final String WHITE_BRIGHT = "\033[0;97m";  // WHITE

        // Bold High Intensity
        public static final String BLACK_BOLD_BRIGHT = "\033[1;90m"; // BLACK
        public static final String RED_BOLD_BRIGHT = "\033[1;91m";   // RED
        public static final String GREEN_BOLD_BRIGHT = "\033[1;92m"; // GREEN
        public static final String YELLOW_BOLD_BRIGHT = "\033[1;93m";// YELLOW
        public static final String BLUE_BOLD_BRIGHT = "\033[1;94m";  // BLUE
        public static final String PURPLE_BOLD_BRIGHT = "\033[1;95m";// PURPLE
        public static final String CYAN_BOLD_BRIGHT = "\033[1;96m";  // CYAN
        public static final String WHITE_BOLD_BRIGHT = "\033[1;97m"; // WHITE

        // High Intensity backgrounds
        public static final String BLACK_BACKGROUND_BRIGHT = "\033[0;100m";// BLACK
        public static final String RED_BACKGROUND_BRIGHT = "\033[0;101m";// RED
        public static final String GREEN_BACKGROUND_BRIGHT = "\033[0;102m";// GREEN
        public static final String YELLOW_BACKGROUND_BRIGHT = "\033[0;103m";// YELLOW
        public static final String BLUE_BACKGROUND_BRIGHT = "\033[0;104m";// BLUE
        public static final String PURPLE_BACKGROUND_BRIGHT = "\033[0;105m"; // PURPLE
        public static final String CYAN_BACKGROUND_BRIGHT = "\033[0;106m";  // CYAN
        public static final String WHITE_BACKGROUND_BRIGHT = "\033[0;107m";   // WHITE
    }
}
