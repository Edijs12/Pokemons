# Pokemoni (Pokedatnis)

Objektorientēta Java programma par Pokemoniem ar lietotāja saskarni, kas izveidota ar JOptionPane.

 <p align="center">
  <img src="https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png" alt="Pikachu" width="140"/>
  <img src="https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/7.png" alt="Squirtle" width="140"/>
</p>

## Par projektu

Programma ļauj veidot dažādu tipu Pokemonus, apskatīt to datus, izsaukt darbības (metodes) un rīkot cīņas / turnīrus starp diviem Pokemoniem:
* **Abstrakcija** — Pokemons ir abstrakta bāzes klase ar abstraktām metodēm.
* **Iekapsulēšana** — atribūti ir private, un tiem piekļūst caur getter un setter metodēm.
* **Mantošana** — ElektriskaisP un UdensP manto no Pokemons.
* **Polimorfisms** — dažādu tipu Pokemoni glabājas vienā sarakstā un katrs uzbrūk savādāk.

## Klases

* Pokemons — abstrakta bāzes klase ar kopīgiem atribūtiem (nosaukums, līmenis, dzīvība, uzbrukums, aizsardzība) un metodēm (uzbrukt, aizsargaties, dziederet, sanemtBojajumus, attistit, iegutInfo).
* ElektriskaisP — elektriskā tipa Pokemona apakšklase ar saviem atribūtiem (spriegums, enerģijas līmenis, paralīzes režīms, uzvaras) un metodēm.
* UdensP — ūdens tipa Pokemona apakšklase ar saviem atribūtiem (ūdens spiediens, ūdens rezerve, niršanas režīms, uzvaras) un metodēm.
* Pokedatnis — galvenā klase ar main metodi, JOptionPane izvēlni, ievades pārbaudēm, Pokemonu pievienošanu, metožu izsaukšanu un turnīra režīmu.

## Funkcionalitāte

* Izveidot jaunu ElektriskaisP vai UdensP objektu un saglabāt to sarakstā.
* Apskatīt visu izveidoto Pokemonu informāciju.
* Izvēlēties Pokemonu un izsaukt tā metodes (uzbrukt, aizsargāties, dziedēt, attīstīt).
* Aizvadīt gājienu cīņu, turnīru starp diviem Pokemoniem un fiksēt uzvaras.
