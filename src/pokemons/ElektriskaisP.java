package pokemons;

import javax.swing.JOptionPane;

public class ElektriskaisP extends Pokemons {

	private static final long serialVersionUID = 1L;

	private int spriegums;
	private int uzladesLimenis = 100;
	private boolean paralizeAktiva = false;
	private int uzvarasSkaits = 0;

	public ElektriskaisP() {
	}

	public int dabutSpriegums() {
		return spriegums;
	}

	public int dabutUzladesLimenis() {
		return uzladesLimenis;
	}

	public boolean irParalizeAktiva() {
		return paralizeAktiva;
	}

	public int dabutUzvarasSkaits() {
		return uzvarasSkaits;
	}

	public void iestatitSpriegums(int spriegums) {
		this.spriegums = spriegums;
	}

	public void iestatitUzladesLimenis(int uzladesLimenis) {
		if (uzladesLimenis < 0) {
			this.uzladesLimenis = 0;
		} else if (uzladesLimenis > 100) {
			this.uzladesLimenis = 100;
		} else {
			this.uzladesLimenis = uzladesLimenis;
		}
	}

	public void iestatitParalizeAktiva(boolean paralizeAktiva) {
		this.paralizeAktiva = paralizeAktiva;
	}

	public void iestatitUzvarasSkaits(int uzvarasSkaits) {
		this.uzvarasSkaits = uzvarasSkaits;
	}

	private void bridinat(String teksts) {
		JOptionPane.showMessageDialog(null, teksts, "Brīdinājums", JOptionPane.WARNING_MESSAGE);
	}

	@Override
	public String uzbrukt(Pokemons merķis) {
		if (uzladesLimenis < 15) {
			bridinat(dabutNosaukums() + " nepietiek enerģijas spēcīgam uzbrukumam!");
			int mazieBojajumi = Math.max(1, dabutUzbrukums() / 2);
			int sanemtie = merķis.sanemtBojajumus(mazieBojajumi);
			return dabutNosaukums() + " veic vāju triecienu " + merķis.dabutNosaukums() + " (-" + sanemtie + " HP).";
		}

		iestatitUzladesLimenis(uzladesLimenis - 15);
		int papildus = spriegums / 10;
		int sanemtie = merķis.sanemtBojajumus(dabutUzbrukums() + papildus);
		return dabutNosaukums() + " uzbrūk ar elektrisko triecienu " + merķis.dabutNosaukums()
				+ " (-" + sanemtie + " HP, enerģija: " + uzladesLimenis + "%).";
	}

	public String uzladetEnergiju(int procenti) {
		if (procenti <= 0) {
			bridinat("Nederīgs uzlādes daudzums!");
			return "Uzlāde nav veikta.";
		}
		iestatitUzladesLimenis(uzladesLimenis + procenti);
		return dabutNosaukums() + " uzlādēja enerģiju līdz " + uzladesLimenis + "%.";
	}

	public String parslegtParalizi() {
		paralizeAktiva = !paralizeAktiva;
		return "Paralīzes režīms: " + (paralizeAktiva ? "Jā" : "Nē");
	}

	public String registretUzvaru() {
		uzvarasSkaits++;
		return dabutNosaukums() + " uzvaru skaits: " + uzvarasSkaits;
	}

	@Override
	public String dabutTipu() {
		return "Elektriskais";
	}

	@Override
	public String iegutInfo() {
		return super.iegutInfo()
				+ "\nSpriegums: " + spriegums + " V"
				+ "\nEnerģija: " + uzladesLimenis + "%"
				+ "\nParalīze: " + (paralizeAktiva ? "Jā" : "Nē")
				+ "\nUzvaras: " + uzvarasSkaits;
	}
}
