public class ejerCuadrado8x8 {
    public static void main(String[] args) {
        int filas = 8;
        int columnas = 8;
        for (int i = 0; i < (filas + 1); i++) {
            for (int j = 0; j < (columnas + 1); j++) {
                if (i==0){
                    if (j == 0){
                        System.out.print(" ");
                    } else {
                        if (j != columnas) {
                            System.out.print(j);
                        } else {
                            System.out.println(j);
                        }
                    }
                }else{
                    if (i == 1 || i == filas){
                        if (j == 0){
                            System.out.print(i);
                        } else {
                            if (j == columnas){
                                System.out.println("*");
                            } else {
                                System.out.print("*");
                            }
                        }
                    } else {
                        if (j == 0) {
                            System.out.print(i);
                        } else {
                            if (j == 1) {
                                System.out.print("*");
                            } else if (j == columnas) {
                                System.out.println("*");
                            } else {
                                System.out.print(" ");
                            }
                        }
                    }
                }
            }
        }
    }
}
