import funciones.FuncionesGenerales;

public class Main {
    public static void main(String[] args) {
        int filas_recinto = 10;
        int asientos_filas = 50;
        int asientos[][] = new int[filas_recinto][asientos_filas];
        int entradas_totales = filas_recinto * asientos_filas;
        int entradas[] = new int[entradas_totales];
        boolean salir = false;

        System.out.println("Bienvenido a nuestra plataforma de compra de entradas");

        do {
            int seleccion_menu_inicial = FuncionesGenerales.comprobarMenu();

            switch (seleccion_menu_inicial) {
                //COMPRAR ENTRADAS
                case 1:
                    entradas = Butacas_Estadio.comprar(entradas_totales, entradas);
                    break;

                //DEVOLVER ENTRADAS
                case 2:
                    entradas = Butacas_Estadio.devolver(entradas_totales, entradas);
                    break;

                //VER RECINTO
                case 3:
                    Butacas_Estadio.ver_recinto(asientos, entradas);
                    break;

                //SALIR
                case 0:
                    Butacas_Estadio.salir();
                    salir = Butacas_Estadio.salir();
                    break;
            }
        } while (salir == false);
    }
}