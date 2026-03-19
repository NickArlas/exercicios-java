public class Telesena {

    private static double precoTelesena;

    private int[] numerosCartela1 = new int[25];
    private int[] numerosCartela2 = new int[25];

    static {
        precoTelesena = 10.00;
    }

    public int[] getNumerosCartela1() {
        return numerosCartela1;
    }

    public void setNumerosCartela1(int[] numerosCartela1) {
        this.numerosCartela1 = numerosCartela1;
    }

    public int[] getNumerosCartela2() {
        return numerosCartela2;
    }

    public void setNumerosCartela2(int[] numerosCartela2) {
        this.numerosCartela2 = numerosCartela2;
    }

    public static double getPrecoTelesena() {
        return precoTelesena;
    }

    public static void setPrecoTelesena(double novoPreco) {
        precoTelesena = novoPreco;
    }
}
