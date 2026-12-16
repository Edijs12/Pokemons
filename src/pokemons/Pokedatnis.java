package pokemons;

import java.util.ArrayList;
import javax.swing.*;


public class Pokedatnis {


	static ArrayList<Pokemons> saraksts = new ArrayList<>();

	public static void main(String[] args) {


		String[] izvele = {
				"Izveidot Pokemonu",
				"Apskatit Pokemonus",
				"Izsaukt metodi",
				"Uzvaret cinu / Turnirs",
				"Iziet"
		};

		int i;

	
		do {
			i = JOptionPane.showOptionDialog(
					null,
					"Laipni ludzam PokeDatna sistema! Ko velaties darit?",
					"Pokedatnis",
					JOptionPane.DEFAULT_OPTION,
					JOptionPane.PLAIN_MESSAGE,
					null,
					izvele,
					izvele[0]
			);

		
			switch (i) {
			case 0:
				izveidot();
				break;
			case 1:
				paradit();
				break;
			case 2:
				izsauktMetodi(); 
				break;
			case 3:
				turnirs(); 
				break;
			}
		} while (i != 4 && i != -1);
	}

	// Parada kludas zinojumu
	static void kluda(String teksts) {
		JOptionPane.showMessageDialog(null, teksts, "Kluda", JOptionPane.ERROR_MESSAGE);
	}

	// Vienkarsa teksta ievades parbaude: nav tuks, vismaz 2 simboli, tikai burti un atstarpes
	static String ievaditTekstu(String zinojums) {
		while (true) {
			String t = JOptionPane.showInputDialog(null, zinojums);

			
			if (t == null) {
				return null;
			}

			t = t.trim();
			
			if (t.length() < 2) {
				kluda("Ievadiet vismaz 2 burtus!");
				continue;
			}

			if (t.matches(".*\\d.*")) {
				kluda("Teksts nedrikst saturat ciparus!");
				continue;
			}

			// Parbauda katru burtu tekstaa: der tikai burti un parasta atstarpe ' '
			boolean irSimboli = false;
			for (int i = 0; i < t.length(); i++) {
				char c = t.charAt(i);
				if (!Character.isLetter(c) && c != ' ') {
					irSimboli = true;
					break;
				}
			}

			if (irSimboli) {
				kluda("Teksts drikst saturat tikai burtus un atstarpes (bez simboliem)!");
				continue;
			}
			return t;
		}
	}

	// Skaitla ievades parbaude noteiktas robezas (no min lidz max)
	static Integer ievaditSkaitli(String zinojums, int min, int max) {
		while (true) {
			String t = JOptionPane.showInputDialog(null, zinojums + " (" + min + "-" + max + ")");

			if (t == null) {
				return null;
			}

			try {
				int v = Integer.parseInt(t.trim());

				if (v >= min && v <= max) {
					return v;
				}
			} catch (NumberFormatException e) {
				
			}

			kluda("Ievadiet veselu skaitli no " + min + " lidz " + max + "!");
		}
	}

	static boolean jaNe(String jautajums) {
		return JOptionPane.showConfirmDialog(null, jautajums, "Jautajums",
				JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}

	// Izveido jaunu Pokemonu un pievieno to sarakstam
	static void izveidot() {
		String[] tipi = { "Elektriskais", "Udens" };

		int tips = JOptionPane.showOptionDialog(
				null,
				"Kada tipa Pokemonu pievienot?",
				"Pokemona tips",
				JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null,
				tipi,
				tipi[0]
		);

		if (tips == -1) {
			return;
		}

	
		String nosaukums = ievaditTekstu("Nosaukums:");
		if (nosaukums == null) {
			return;
		}

		Integer limenis = ievaditSkaitli("Limenis:", 1, 100);
		if (limenis == null) {
			return;
		}

		Integer maksDziviba = ievaditSkaitli("Maksimala dziviba (HP):", 10, 1000);
		if (maksDziviba == null) {
			return;
		}

		Integer uzbrukums = ievaditSkaitli("Uzbrukuma speks:", 1, 500);
		if (uzbrukums == null) {
			return;
		}

		Pokemons p;

		// Izveido konkretā tipa Pokemonu un ievada ta ipasos atributus
		if (tips == 0) {
			Integer spriegums = ievaditSkaitli("Spriegums (V):", 1, 10000);
			if (spriegums == null) {
				return;
			}

			ElektriskaisP ep = new ElektriskaisP();
			ep.iestatitSpriegums(spriegums);
			ep.iestatitParalizeAktiva(jaNe("Vai aktivizet paralizes rezimu?"));
			p = ep;
		} else {
			Integer spiediens = ievaditSkaitli("Udens spiediens (bar):", 1, 1000);
			if (spiediens == null) {
				return;
			}

			UdensP up = new UdensP();
			up.iestatitUdenSpiediens(spiediens);
			up.iestatitNiršanasRežims(jaNe("Vai aktivizet niršanas rezimu?"));
			p = up;
		}


		p.iestatitNosaukums(nosaukums);
		p.iestatitLimenis(limenis);
		p.iestatitMaksDziviba(maksDziviba);
		p.iestatitDziviba(maksDziviba);
		p.iestatitUzbrukums(uzbrukums);

	
		saraksts.add(p);
		JOptionPane.showMessageDialog(null, "Pokemons pievienots!");
	}


	static void paradit() {
		if (saraksts.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Saraksta paslaik nav Pokemonu!");
			return;
		}

		String teksts = "";
		for (int i = 0; i < saraksts.size(); i++) {
			teksts += "=== " + (i + 1) + ". " + saraksts.get(i).dabutTipu() + " ===\n"
					+ saraksts.get(i).iegutInfo() + "\n\n";
		}

		JTextArea lauks = new JTextArea(teksts, 20, 32);
		lauks.setEditable(false);
		lauks.setCaretPosition(0);

		JOptionPane.showMessageDialog(null, new JScrollPane(lauks), "Pokemonu saraksts", JOptionPane.PLAIN_MESSAGE);
	}

	// Lauj lietotajam izveleties vienu Pokemonu no saraksta
	static int izveletiesPokemonu(String zinojums) {
		if (saraksts.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Saraksta paslaik nav Pokemonu!");
			return -1;
		}

		String[] opcijas = new String[saraksts.size()];
		for (int i = 0; i < saraksts.size(); i++) {
			Pokemons p = saraksts.get(i);
			opcijas[i] = (i + 1) + ". " + p.dabutNosaukums() + " (" + p.dabutTipu() + ", "
					+ p.dabutDziviba() + "/" + p.dabutMaksDziviba() + " HP)";
		}

		Object izvele = JOptionPane.showInputDialog(
				null,
				zinojums,
				"Izvele",
				JOptionPane.QUESTION_MESSAGE,
				null,
				opcijas,
				opcijas[0]
		);

		for (int i = 0; i < opcijas.length; i++) {
			if (opcijas[i].equals(izvele)) {
				return i;
			}
		}

		return -1;
	}

	static void izsauktMetodi() {
		int idx = izveletiesPokemonu("Izvelieties Pokemonu darbibai:");
		if (idx == -1) {
			return;
		}

		Pokemons p = saraksts.get(idx);

		// Darbibas Elektriskajam Pokemonam
		if (p instanceof ElektriskaisP) {
			ElektriskaisP ep = (ElektriskaisP) p;
			String[] m = { "Uzbrukt", "Aizsargaties", "Dziederet", "Attistit", "Uzladet energiju", "Paralize" };

			int v = JOptionPane.showOptionDialog(
					null,
					"Izvelieties darbibu (" + ep.dabutNosaukums() + ")",
					"Elektriskais Pokemons",
					JOptionPane.DEFAULT_OPTION,
					JOptionPane.QUESTION_MESSAGE,
					null,
					m,
					m[0]
			);

			switch (v) {
			case 0:
				int merķaIdx = izveletiesPokemonu("Kam uzbrukt?");
				if (merķaIdx == -1) {
					return;
				}
				if (merķaIdx == idx) {
					kluda("Pokemons nevar uzbrukt pats sev!");
					return;
				}
				JOptionPane.showMessageDialog(null, ep.uzbrukt(saraksts.get(merķaIdx)));
				break;
			case 1:
				JOptionPane.showMessageDialog(null, ep.aizsargaties());
				break;
			case 2:
				Integer hp = ievaditSkaitli("Cik HP atjaunot?", 1, 500);
				if (hp != null) {
					JOptionPane.showMessageDialog(null, ep.dziederet(hp));
				}
				break;
			case 3:
				JOptionPane.showMessageDialog(null, ep.attistit());
				break;
			case 4:
				Integer proc = ievaditSkaitli("Cik % energijas uzladet?", 1, 100);
				if (proc != null) {
					JOptionPane.showMessageDialog(null, ep.uzladetEnergiju(proc));
				}
				break;
			case 5:
				JOptionPane.showMessageDialog(null, ep.parslegtParalizi());
				break;
			}

		// Darbibas Udens Pokemonam
		} else if (p instanceof UdensP) {
			UdensP up = (UdensP) p;
			String[] m = { "Uzbrukt", "Aizsargaties", "Dziederet", "Attistit", "Papildinat udeni", "Niršanas rezims" };

			int v = JOptionPane.showOptionDialog(
					null,
					"Izvelieties darbibu (" + up.dabutNosaukums() + ")",
					"Udens Pokemons",
					JOptionPane.DEFAULT_OPTION,
					JOptionPane.QUESTION_MESSAGE,
					null,
					m,
					m[0]
			);

			switch (v) {
			case 0:
				int merķaIdx = izveletiesPokemonu("Kam uzbrukt?");
				if (merķaIdx == -1) {
					return;
				}
				if (merķaIdx == idx) {
					kluda("Pokemons nevar uzbrukt pats sev!");
					return;
				}
				JOptionPane.showMessageDialog(null, up.uzbrukt(saraksts.get(merķaIdx)));
				break;
			case 1:
				JOptionPane.showMessageDialog(null, up.aizsargaties());
				break;
			case 2:
				Integer hp = ievaditSkaitli("Cik HP atjaunot?", 1, 500);
				if (hp != null) {
					JOptionPane.showMessageDialog(null, up.dziederet(hp));
				}
				break;
			case 3:
				JOptionPane.showMessageDialog(null, up.attistit());
				break;
			case 4:
				Integer proc = ievaditSkaitli("Cik % udens papildinat?", 1, 100);
				if (proc != null) {
					JOptionPane.showMessageDialog(null, up.papildinatUdeni(proc));
				}
				break;
			case 5:
				JOptionPane.showMessageDialog(null, up.parslegtNiršanu());
				break;
			}
		}
	}

	// Gajienu cina / turnirs starp diviem Pokemoniem
	static void turnirs() {
		if (saraksts.size() < 2) {
			JOptionPane.showMessageDialog(null, "Cinai vai turniram nepieciesami vismaz 2 Pokemoni!");
			return;
		}

		int idx1 = izveletiesPokemonu("Izvelieties 1. Pokemonu:");
		if (idx1 == -1) {
			return;
		}

		int idx2 = izveletiesPokemonu("Izvelieties 2. Pokemonu:");
		if (idx2 == -1) {
			return;
		}

		if (idx1 == idx2) {
			kluda("Pokemons nevar cinities pats pret sevi!");
			return;
		}

		Pokemons p1 = saraksts.get(idx1);
		Pokemons p2 = saraksts.get(idx2);

		// Atjauno dzivibu, ja kadam ta ieprieks bija 0
		if (p1.dabutDziviba() <= 0) {
			p1.iestatitDziviba(p1.dabutMaksDziviba());
		}
		if (p2.dabutDziviba() <= 0) {
			p2.iestatitDziviba(p2.dabutMaksDziviba());
		}

		String[] gajienaDarbibas = { "Uzbrukt", "Aizsargaties", "Dziederet (15 HP)" };
		int gajiens = 0;

		// Cina turpinas, kamer abiem Pokemoniem ir HP
		while (p1.dabutDziviba() > 0 && p2.dabutDziviba() > 0) {
			Pokemons aktivais = (gajiens % 2 == 0) ? p1 : p2;
			Pokemons pretinieks = (gajiens % 2 == 0) ? p2 : p1;

			String statuss = "1. " + p1.dabutNosaukums() + " (" + p1.dabutDziviba() + "/" + p1.dabutMaksDziviba() + " HP)\n"
					+ "2. " + p2.dabutNosaukums() + " (" + p2.dabutDziviba() + "/" + p2.dabutMaksDziviba() + " HP)\n\n"
					+ "Gajiens: " + aktivais.dabutNosaukums() + ". Izvelieties darbibu:";

			int izveleta = JOptionPane.showOptionDialog(
					null,
					statuss,
					"Pokemonu cina / Turnirs",
					JOptionPane.DEFAULT_OPTION,
					JOptionPane.PLAIN_MESSAGE,
					null,
					gajienaDarbibas,
					gajienaDarbibas[0]
			);

			if (izveleta == -1) {
				return;
			}

			String zinojums;
			if (izveleta == 0) {
				zinojums = aktivais.uzbrukt(pretinieks);
			} else if (izveleta == 1) {
				zinojums = aktivais.aizsargaties();
			} else {
				zinojums = aktivais.dziederet(15);
			}

			JOptionPane.showMessageDialog(null, zinojums);
			gajiens++;
		}

		// Nosaka uzvaretaju un pieskaita uzvaru
		Pokemons uzvaretajs = (p1.dabutDziviba() > 0) ? p1 : p2;
		String rezultats = "Uzvareja " + uzvaretajs.dabutNosaukums() + "!";

		if (uzvaretajs instanceof ElektriskaisP) {
			rezultats += "\n" + ((ElektriskaisP) uzvaretajs).registretUzvaru();
		} else if (uzvaretajs instanceof UdensP) {
			rezultats += "\n" + ((UdensP) uzvaretajs).registretUzvaru();
		}

		JOptionPane.showMessageDialog(null, rezultats, "Turnira rezultats", JOptionPane.INFORMATION_MESSAGE);
	}
}
