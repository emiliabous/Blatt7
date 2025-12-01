package h3;

public class Mensch {
	public String name;
	public int gebJahr;
	public int alter;

	public Mensch(String name, int gebJahr) {
		this.name = name;
		this.gebJahr = gebJahr;
		setAlter();
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setGebJahr(int gebJahr) {
		this.gebJahr = gebJahr;
	}

	public void setAlter() {
		alter = 2025 - gebJahr;
	}

	public String getName() {
		return this.name;
	}

	public int getGebJahr() {
		return this.gebJahr;
	}

	public int getAlter() {
		return alter;
	}
}
