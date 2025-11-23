public class App {
    /**
     * Devuelve verdadero si el número que se pasa como parámetro es primo y falso
     * en caso contrario
     * 
     * @param num a decir si es primo o no
     * @return True o False
     */
    public static boolean esPrimo(int num) {
        boolean primo = true;
        if (num == 1) primo = false;
        for (int i = 2; i < num; i++) 
            if ((double) (num % i) == 0) primo = false;
        return primo;
    }
    public static void main(String[] args) throws Exception { 
        for(int i = 1; i<=1000;i++){
            System.out.print((esPrimo(i)?" "+i:""));
        }
    }
}
