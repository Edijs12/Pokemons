package pokemons;

import javax.swing.JOptionPane;

public class UdensP extends Pokemons {

	private static final long serialVersionUID = 1L;

	private int udenSpiediens;
	private int udenRezerve = 100;
	private boolean niršanasRežims = false;
	private int uzvarasSkaits = 0;

	public UdensP() {
	}

	public int dabutUdenSpiediens() {
		return udenSpiediens;
	}

	public int dabutUdenRezerve() {
		return udenRezerve;
	}

	public boolean irNiršanasRežims() {
		return niršanasRežims;
	}

	public int dabutUzvarasSkaits() {
		return uzvarasSkaits;
	}

	public void iestatitUdenSpiediens(int udenSpiediens) {
		this.udenSpiediens = udenSpiediens;
	}

	public void iestatitUdenRezerve(int udenRezerve) {
		if (udenRezerve < 0) {
			this.udenRezerve = 0;
		} else if (udenRezerve > 100) {
			this.udenRezerve = 100;
		} else {
			this.udenRezerve = udenRezerve;
		}
	}

	public void iestatitNiršanasRežims(boolean niršanasRežims) {
		this.niršanasRežims = niršanasRežims;
	}

	public void iestatitUzvarasSkaits(int uzvarasSkaits) {
		this.uzvarasSkaits = uzvarasSkaits;
	}

	private void bridinat(String teksts) {
		JOptionPane.showMessageDialog(null, teksts, "Brīdinājums", JOptionPane.WARNING_MESSAGE);
	}

	@Override
	public String uzbrukt(Pokemons merķis) {
		if (udenRezerve < 15) {
			bridinat(dabutNosaukums() + " pietrūkst ūdens spēcīgai strūklakai!");
			int mazieBojajumi = Math.max(1, dabutUzbrukums() / 2);
			int sanemtie = merķis.sanemtBojajumus(mazieBojajumi);
			return dabutNosaukums() + " veic vieglu uzbrukumu " + merķis.dabutNosaukums() + " (-" + sanemtie + " HP).";
		}

		iestatitUdenRezerve(udenRezerve - 15);
		int papildus = udenSpiediens / 10;
		int sanemtie = merķis.sanemtBojajumus(dabutUzbrukums() + papildus);
		return dabutNosaukums() + " uzbrūk ar ūdens strūklaku " + merķis.dabutNosaukums()
				+ " (-" + sanemtie + " HP, ūdens: " + udenRezerve + "%).";
	}

	public String papildinatUdeni(int procenti) {
		if (procenti <= 0) {
			bridinat("Nederīgs papildināšanas daudzums!");
			return "Ūdens nav papildināts.";
		}
		iestatitUdenRezerve(udenRezerve + procenti);
		return dabutNosaukums() + " papildināja ūdens rezervi līdz " + udenRezerve + "%.";
	}

	public String parslegtNiršanu() {
		niršanasRežims = !niršanasRežims;
		return "Niršanas režīms: " + (niršanasRežims ? "Jā" : "Nē");
	}

	public String registretUzvaru() {
		uzvarasSkaits++;
		return dabutNosaukums() + " uzvaru skaits: " + uzvarasSkaits;
	}

	@Override
	public String dabutTipu() {
		return "Ūdens";
	}

	@Override
	public String iegutInfo() {
		return super.iegutInfo()
				+ "\nŪdens spiediens: " + udenSpiediens + " bar"
				+ "\nŪdens rezerve: " + udenRezerve + "%"
				+ "\nNiršanas režīms: " + (niršanasRežims ? "Jā" : "Nē")
				+ "\nUzvaras: " + uzvarasSkaits;
	}
}
