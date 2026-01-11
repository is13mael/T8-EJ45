public class Funciones {
    public static void pintaLinea(int izquierda, int espacio, int derecha){
        //Izquierda
        for(int i = 0; i < izquierda; i++){
            System.out.print("*");
        }

        //Espacio central
        for(int i = 0; i < espacio; i++){
            System.out.print(" ");
        }

        //Derecha
        for(int i = 0; i < derecha; i++){
            System.out.print("*");
        }

        System.out.println();
    }

    public static void pintaValle(int altura){
        for(int i = 1; i <= altura; i++){
            
            int izquierda = i;
            int derecha = i;

            //Espacios en el centro
            int espacio = (altura - i) * 2 - 1;

            //La última línea que sería todo lleno
            if (i == altura) {
                pintaLinea(altura * 2 - 1, 0, 0);
            }else{
                pintaLinea(izquierda, espacio, derecha);
            }
        }
    }
}
