import funciones.FuncionesGenerales;

public class Butacas_Estadio {

    public static int[] comprar(int entradasTotales,int entradasCompradas[]) {
        int entradas_totales = entradasTotales;
        int entradas[] = entradasCompradas;
        int entrada_usuario;
        String opcion = "comprar";

        //VARIABLE PARA VOLVER AL MENU PRINCIPAL
        boolean volver = false;

        System.out.println("COMPRAR ENTRADA");

        do {
            entrada_usuario = FuncionesGenerales.comprobarEntradas(opcion, entradas_totales);
            if (entrada_usuario == 0) {
                volver = true;
            } else {
                if (entradas[entrada_usuario - 1] == entrada_usuario) {
                    System.out.println("Entrada no disponible");
                } else {
                    entradas[entrada_usuario - 1] = entrada_usuario;
                    System.out.println("Entrada comprada");
                }
            }
        } while (volver == false);

        return entradas;
    }

    public static int[] devolver(int entradasTotales,int entradasCompradas[]) {
        int entradas_totales = entradasTotales;
        int entradas[] = entradasCompradas;
        int entrada_usuario;
        String opcion = "devolver";

        //VARIABLE PARA VOLVER AL MENU PRINCIPAL
        boolean volver = false;

        System.out.println("DEVOLVER ENTRADA");

        do {
            entrada_usuario = FuncionesGenerales.comprobarEntradas(opcion, entradas_totales);
            if (entrada_usuario == 0) {
                volver = true;
            } else {
                if (entradas[entrada_usuario - 1] == entrada_usuario) {
                    entradas[entrada_usuario - 1] = 0;
                    System.out.println("Entrada devuelta");
                } else {
                    System.out.println("Entrada disponible, no se puede devolver");
                }
            }
        } while (volver == false);

        return entradas;
    }

    public static void ver_recinto(int asientos[][],int entradasCompradas[]) {
        int entradas[] = entradasCompradas;
        int i = 0;

        System.out.println("VER RECINTO");
        System.out.println("-------------> ESCENARIO <-------------");
        for (int x = 0; x < asientos.length; x++) {
            for (int y = 0; y < asientos[x].length; y++) {
                if (y != asientos[x].length - 1) {
                    if (entradas[i] == 0) {
                        System.out.print("Butaca " + (i+1) + ": " + FuncionesGenerales.ConsoleColors.GREEN + "Vacía" + FuncionesGenerales.ConsoleColors.RESET + " || ");
                    } else {
                        System.out.print("Butaca " + (i+1) + ": " + FuncionesGenerales.ConsoleColors.RED + "Ocupada" + FuncionesGenerales.ConsoleColors.RESET + " || ");
                    }
                } else {
                    if (entradas[i] == 0) {
                        System.out.println("Butaca " + (i+1) + ": " + FuncionesGenerales.ConsoleColors.GREEN + "Vacía " + FuncionesGenerales.ConsoleColors.RESET);
                    } else {
                        System.out.println("Butaca " + (i+1) + ": " + FuncionesGenerales.ConsoleColors.RED + "Ocupada " + FuncionesGenerales.ConsoleColors.RESET);
                    }
                }
                i++;
            }
        }
    }

    public static boolean salir() {
        boolean salir = false;
        int seleccion_menu_inicial = 0;
        if (seleccion_menu_inicial == 0) {
            salir = true;
        }
        return salir;
    }
}
