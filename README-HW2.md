# 2. domácí úkol: Refaktoring a rozšíření systému pro sportovní sázky (BetCore)

## Motivace

1. úloha byla zaměřená především na dekompozici datové vrstvy [třívrstvé architektury](https://cs.wikipedia.org/wiki/V%C3%ADcevrstv%C3%A1_architektura), tj. dekompozici a provázání pojmů z aplikační domény. Jen částečně jsme řešili služby, a to především základní CRUD operace. V této úloze je cílem kód doplnit a upravit s ohledem na dekompozici aplikační vrstvy, která by měla být oddělená od prezentační vrstvy a zároveň dekomponována na nezávislé "poskytovatel služeb" -- třídy, které v zadání budeme jednoduše označovat jako kontrolery. Abychom se vyhnuli použití databáze, budou některé informace sdílené v paměti, některé budou sdílené skrze soubory. Tím si rovněž procvičíme práci se vstupem a výstupem. 

## Funkční požadavky

- _Sportovní manažer_ zadává do systému sportovní události, zápasy a další entity, na které se dá sázet.
  - Informace se budou ukládat do textového souboru nebo více souborů. Formát si zvolte sami (jednoduchý CSV, JSON, XML, ...). Můžete využít vhodné knihovny.
  - Pro jednoduchost uvažujte pouze sportovní události/soutěže požadované v dalším bodě (tj., formát nemusí pokrývat všechny typy soutěží a zápasů definovaných v rámci první úlohy)
  - Služby pro správu událostí/soutěží/výsledků (čtení i zápis) bude poskytovat jasně definovaný kontroler nebo několik kontrolerů.
  - Vytvoře třídu `SportsDemo` spustitelnou z příkazového řádku. Třída bude částečně simulovat prezentační vrstvu, tj. interakce, které by sportovní manažer dělal prostřednictvím GUI.
    - Třída vytvoří základní skupinu na MS v hokeji s osmi týmy (stejně jako v 1. úloze) a navíc Pražský maraton s 5 závodníky.
	- Informace se zapíší do soubor(u/ů).

- _Bookmaker_ vypisuje kurzy na sportovní události, zápasy apod. vytvořené Sportovním manažerem.
  - Vytvořte třídu `BetsDemo` spustitelnou z příkazového řádku, která bude simulovat prezentační vrstvu, tj. interakce, které by bookmaker dělal prostřednictvím GUI.
  - Třída nastaví kurzy na všechny zápasy MS v hokeji.
  - Třída nastaví kurzy pro Pražský maraton. Pro jednoduchost nastaví nějaký kurz pouze pro (a) vítězství jednoho z vámi vybraných účastníků, (b) jeho umístění do 3. místa a (c) jeho odstoupení ze závodu. 
  - Kurzy se pro jednoduchost nebudou ukládat do souborů, ale zůstanou spolu se sportovními událostmi pouze v paměti počítače, kde se dále využijí (viz další funkční požadavek).
  - Potřebné služby pro přidání kurzů bude poskytovat jasně definovaný kontroler nebo několik kontrolerů. 

- _Sázkař_ sází na sportovní události, zápasy apod. podle aktuálního kurzu.
  - Rozšiřte třídu `BetsDemo`. Informace o zápasech, kurzech apod. se nicméně musí vyžádat přes kontrolery, nikoliv sdílet odkazy přímo v rámci `BetsDemo`!
  - Třída nechá vsadit 2 sázející na umístění vybraného závodníka Pražského maratonu do 3. místa.
  - Třída nechá bookmakera změnit kurz na umístění daného závodníka do 3. místa v průběhu závodu.
  - Jeden ze sázejících si vsadí znovu s novým kurzem (tj. má 2 sázky na stejného závodníka na jeho umístění do 3. místa).
  - Třída nechá sportovního manažera zaznamenat výsledky maratonu (prostřednictvím tomu určeného kontroleru) s tím, že vsazený závodník se skutečně umístil do 3. místa. Výsledky se přidají do soubor(u/ů). 
  - Třída zjistí a vypíše bilanci všech sázejících na Pražský maraton, tj. kolik jednotliví sázející celkem vsadili a kolik vyhráli nebo prohráli. Službu pro získání strukturu obsahující sázející a jejich bilanci bude poskytovat kontroler, samotný textový výpis pak třída `BetsDemo`
  
- **BONUSY:** 
  - Služba pro získání sázkařů danou sportovní události setříděných podle výše výher. Výpis v `BetsDemo`.
  - Služba pro získání sázkařů napříč všemi sportovními událostmi setřídění podle celkového vsazeného obnosu. Výpis v `BetsDemo`. 
  - Vytvoření jednotkových testů pro vámi vybrané (tedy ne nutně všechny) služby. Cvičící při udělování bodů může reflektovat "test coverage".
  
## Poznámky

- Pokud by byla spustitelná třída z 1. úkolu na obtíž, klidně ji smažte nebo zakomentujte.
- Refaktoring je nedílnou součástí iterativního vývoje. Nebojte se refaktorovat svůj dosavadní kód.
- Pracnost řešení do jisté míry závisí na kvalitě vaší dekompozice z 1. úlohy, zejména dekompozice demo třídy z 1. úlohy.
- Cílem není 100% funkčnost vaší implementace, ale abyste si uvědomili dekompoziční principy (zde vertikální členění do vrstev s různou abstrakcí a horizontální členění do nezávislých malých objektů v rámci vrstev) a také limity vašeho kódu z pohledu udržovatelnosti (maintainability).

## Akceptační kritéria

Viz akceptační kritéria první úlohy. Navíc:
- **Vyplnění zpětné vazby:** Pro akceptaci je nutné vyplnit `FEEDBACK-HW2.MD`.

## Realizace a odevzdání

- Pracujte v projektu první úlohy.
- Na řešení začněte pracovat až po akceptaci (merge) prvního úkolu.
- Řešení provádějte ve **vývojové větvi `hw02-impl`** (nikoliv v `main`)
- Pro odevzdání udělejte merge request, cvičícího nastavte jako reviewera, členy týmu jako assignee.
- Případné požadované opravy commitujte do stejné vývojové větve, dokud nebude cvičící spokojen a neprovede merge.

Případné problémy a dotazy řešte přes předmětové fórum v ISu (fórum celého předmětu, nikoliv seminární skupiny)
