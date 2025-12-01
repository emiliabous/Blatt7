package h3;

public class H3_main {
	public static void main(String[] args) {
		Mensch m = new Mensch("Elsa", 2005);

		System.out.println("Der Name ist " + m.getName());
		System.out.println("Das Geburtsjahr ist " + m.getGebJahr());
		System.out.println("Das Alter ist " + m.getAlter());
	}

}
