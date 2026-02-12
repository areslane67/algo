
public class Exercice_2 {

	public static String reverseInputString(String myString) {

		if (myString == null)
			return myString;

		String reverseString = "";

		for (int i = myString.length() - 1; i >= 0; i--) {

			reverseString = reverseString + myString.charAt(i);
		}
		return reverseString;
	}

    public static void main( String [] args ) {

        String radar = "radar";
        System.out.println("reverse(" + radar + ") = " + reverseInputString(radar));
        if (radar.equals(reverseInputString(radar))) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
        String bonjour = "bonjour";
        System.out.println("reverse(" + bonjour + ") = " + reverseInputString(bonjour));
        if (bonjour.equals(reverseInputString(bonjour))) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
}
}
