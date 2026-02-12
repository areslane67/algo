
public class Exercice_3 {
 public static void main(String[] args) {
 int minVal = Integer.MIN_VALUE;
 
 int array[] = {51, 24, 19, 5, 37, 76, 61, 99, 101, 36};
 
 for (int nombre:array)
 System.out.print(nombre+" ");
 
 for(int i = 0; i < array.length; i++){
 if(array[i] > minVal)
 minVal = array[i];
 }
 
 System.out.print("\nValeur maximale = "+minVal);
 }
}
