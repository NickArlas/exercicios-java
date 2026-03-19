package beecrowd;

import java.util.Scanner;

public class Bee1179 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] pares = new int [5];
        int[] impares = new int [5];
        
        int par = 0 , impar = 0;
        
        for(int pos = 1 ; pos <= 15; pos++) {
        	int X = teclado.nextInt();
        	
        	if(X % 2 == 0) {
        		pares[par] = X;
        		par++;
        		
        		if(par == 5) {
        			for(int posp = 0; posp < 5; posp++) {
        			 System.out.println("par["+ posp +"] = " + pares[posp]);
        			 
        			}
        			par = 0;
        		}
        		
        	}else {
        		impares[impar] = X;
        		impar++;
        		if(impar == 5) {
        			for(int posi = 0; posi < 5; posi++) {
        			 System.out.println("impar["+ posi +"] = " + impares[posi]);
        			 
        			}
        			impar = 0;
        		}
        	}
        	
        	
        	
        	
        }
        
        for(int posi = 0; posi < impar; posi++) {
  			 System.out.println("impar["+ posi +"] = " + impares[posi]);
  			
  			}
       	
       	for(int posp = 0; posp < par; posp++) {
  			 System.out.println("par["+ posp +"] = " + pares[posp]);
  			 
  			}

        teclado.close();
    }
}

