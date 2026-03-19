import java.util.Scanner;

public class exe1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] arrayUm = {1, 2, 3, 2, 2, 6, 7, 8, 9};
        int[] arrayDois = {9, 1, 2, 3};
        

        
        
        for(int array : uniaoDeArrays(arrayUm, arrayDois)){
            System.out.println(array);
        }
        
        
        teclado.close();
        
        
    }
    
    public static int[] uniaoDeArrays(int[] arrayUm, int[] arrayDois){
        int[] arrayTres = new int[13];
        
        for(int pos = 0 ; pos < arrayUm.length; pos++){
            arrayTres[pos] = arrayUm[pos];
        }
        
        for(int pos = 0; pos < arrayDois.length; pos++){
            arrayTres[pos + arrayUm.length] = arrayDois[pos];
        }
        
        return arrayTres;
    }
       }

