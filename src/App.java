//Joao da Mata
// 1261930137

public class App {
    public static int contarPares(int[] array) {
        int par = 0;

        for (int i = 0; i < array.length; i++){
            if (i % 2 == 0) {
                par++;
            }
        }

        return par;
    }
    public static void main(String[] args){
       int[] valores = {1,2,3,4,5,6};

        int par = contarPares(valores);

        System.out.println("quantidade de pares: " + par);
    }
}
