package pokemons;

import java.io.Serializable;

// Abstrakta bāzes klase Pokemons, no kuras manto apakšklases
public abstract class Pokemons implements Serializable {

	private static final long serialVersionUID = 1L;

	private String nosaukums;
	private int limenis;
	private int dziviba;
	private int maksDziviba;
	private int uzbrukums;
	private boolean aizsardziba = false;

	public Pokemons() {
	}

	public String dabutNosaukums() {
		return nosaukums;
	}

	public int dabutLimenis() {
		return limenis;
	}

	public int dabutDziviba() {
		return dziviba;
	}

	public int dabutMaksDziviba() {
		return maksDziviba;
	}

	public int dabutUzbrukums() {
		return uzbrukums;
	}

	public boolean irAizsardziba() {
		return aizsardziba;
	}

	public void iestatitNosaukums(String nosaukums) {
		this.nosaukums = nosaukums;
	}

	public void iestatitLimenis(int limenis) {
		this.limenis = limenis;
	}

	public void iestatitDziviba(int dziviba) {
		if (dziviba < 0) {
			this.dziviba = 0;
		} else if (maksDziviba > 0 && dziviba > maksDziviba) {
			this.dziviba = maksDziviba;
		} else {
			this.dziviba = dziviba;
		}
	}

	public void iestatitMaksDziviba(int maksDziviba) {
		this.maksDziviba = maksDziviba;
		if (this.dziviba > maksDziviba) {
			this.dziviba = maksDziviba;
		}
	}

	public void iestatitUzbrukums(int uzbrukums) {
		this.uzbrukums = uzbrukums;
	}

	public void iestatitAizsardziba(boolean aizsardziba) {
		this.aizsardziba = aizsardziba;
	}

	// Abstrakta metode — katra apakšklase uzbrūk savādāk (polimorfisms)
	public abstract String uzbrukt(Pokemons merķis);

	// Aizsargāties — samazina saņemto bojājumu nākamajā gājienā
	public String aizsargaties() {
		aizsardziba = true;
		return nosaukums + " nostājas aizsardzībā!";
	}

	// Dziedēt — atjauno dzīvības punktus
	public String dziederet(int daudzums) {
		int pirms = dziviba;
		iestatitDziviba(dziviba + daudzums);
		return nosaukums + " atjaunoja " + (dziviba - pirms) + " HP (" + dziviba + "/" + maksDziviba + " HP).";
	}

	// Saņemt bojājumus
	public int sanemtBojajumus(int bojajumi) {
		int galaBojajumi = bojajumi;
		if (aizsardziba) {
			galaBojajumi = (int) Math.round(bojajumi * 0.5);
			aizsardziba = false;
		}
		iestatitDziviba(dziviba - galaBojajumi);
		return galaBojajumi;
	}

	// Attīstīt — paaugstina līmeni, maksimālo dzīvību un uzbrukumu
	public String attistit() {
		limenis++;
		maksDziviba += 20;
		dziviba = maksDziviba;
		uzbrukums += 5;
		return nosaukums + " attīstījās! Jaunais līmenis: " + limenis + ", HP: " + maksDziviba + ", Uzbrukums: " + uzbrukums;
	}

	public abstract String dabutTipu();

	public String iegutInfo() {
		return "Nosaukums: " + nosaukums
				+ "\nTips: " + dabutTipu()
				+ "\nLīmenis: " + limenis
				+ "\nDzīvība: " + dziviba + "/" + maksDziviba + " HP"
				+ "\nUzbrukums: " + uzbrukums
				+ "\nAizsardzība: " + (aizsardziba ? "Jā" : "Nē");
	}
}
