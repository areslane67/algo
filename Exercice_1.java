import java.util.Scanner;

public class Exercice_1 {
            
    public static void main( String [] args ) {
            try (Scanner scanner = new Scanner(System.in)) {
                // Le tableau est typé int []
                // Il est initialisé avec 10 valeurs (les multiples de 10).
                int [] myArray = { 4, 2, 4, 7, 4, 9 };
                int nombre = scanner.nextInt();
                // Quelle est la taille du tableau myArray ?
                System.out.println( "Size == " + myArray.length );
                
                int zebi = 0;

                // Parcours du tableau
                for ( int i=0; i<myArray.length; i++ ) {
                int value = myArray[ i ];

                        if ( value == nombre ) {
                        zebi = zebi + 1;

                    }
                }
                System.out.println( "----------------------------------------" );
                System.out.println( "il y a " + zebi + " le nombre demander" );
            }

        

        //System.out.println( myArray[0] );
    
    } 
            
}