# 1. domácí úkol: Základ systému pro sportovní sázky (BetCore)

## Motivace a doména

Cílem tohoto úkolu je navrhnout vnitřní strukturu (objektový model) systému pro správu a uzavírání sportovních sázek. V této fázi se nezaměřujeme na výpočty výher nebo uživatelské rozhraní, ale na čistou dekompozici hlavních pojmů z aplikační domény, jako jsou sportovní události, typy sázek, kurzy, sporty apod. Vaším úkolem je rozbít komplexní svět sportu a kurzů do malých, spolupracujících objektů, které budou připraveny na budoucí rozšiřování a implementaci sázkových funkcí nad těmito základními objekty.

## Funkční požadavky

- Aplikace bude pokrývat následující **typy soutěží a zápasů**:
  - Zápasy dvou hráčů, např. tenisové ATP: Sinner vs. Alcaraz, atp. Končí výhrou jednoho z hráčů, nebo zrušením zápasu (odstoupení, ukončení z důvodu počasí apod.)
  - Zápasy dvou týmů, např. fotbalová Premier League: Arsenal vs. Liverpool. Končí výhrou jednoho z týmů, nebo zrušením zápasu. Navíc může skončit remízou.
  - Hromadné závody. Události s mnoha účastníky, např. Velká cena Monaka F1, závod v běhu na 100 s překážkami, atd. Určuje se pořadí všech účastníků. Někteří mohou nenastoupit, být diskvalifikováni během závodu, nebo nedokončit závod z jiného důvodu.
  - Skupinové zápasy. Události s několika účastníky, kdy soupeří každý s každým (zápasy dvou hráčů nebo týmů). Podle výsledků vzájemných zápasů se stavoví pořadí ve skupině. 
  - **BONUS:** Vyřazovací soutěže. Události s několika účastníky, kdy je stanoven "postupový pavouk" skládající se ze zápasů dvou hráčů nebo týmů. Pořadí se určuje jen pro první 4 (na základě finále a zápasu o třetí místo). Nelze tedy vsázet třeba na páté místo.
  - Každý zápas nebo závod je přiřazen nějaké sportovní události, např. MS v ledním hokeji 2025, Olympiáda 2026, apod.

- Aplikace bude pokrývat následující **typy sázek**:
  - Sázka na výsledek zápasu dvou hráčů nebo týmů (výhra jednoho z účastníků, remíza, apod.)
  - Sázka na pořadí (např. jezdec skončí do 3. místa, tým skončí ve skupině na 2. místě) u sportů a soutěží, kde je stanoveno pořadí.
  - Každá sázka obsahuje informace o tom, kdo vsadil, kolik peněz, na co vsadil a kurz platný v době přijetí sázky.
  - Kurz se může v průběhu zápasu nebo závodu měnit. Např. kurz na vítězství týmu může začít na 2.10, ale po zranění klíčového hráče se posune na 2.50.

- Aplikace bude implementovat následující **use casy**:
  - Vytvoření zápasů a soutěží, jejich účastníků, přiřazení ke sportovní události.
  - Evidence výsledků, získání pořadí.
  - Vypisování sázek na jednotlivé zápasy a soutěže brokerem, průběžná změna kurzů. 
  - Evidence sázek podaných sázejícími před nebo v průběhu zápasu/soutěže.
  - Vypisování kurzů a podávání sázek nebude pracovat s konkrétními časovými razítky (broker vypsal kurz v minutě X, sázkař vsadil v minutě Y),
    ale s relativním pořadím: Víme historii kurzů u zápasu a víme, který kurz byl platný v době podání sázky.
    
- Aplikace bude **spustitelná z příkazového řádku**:
  - Po spuštění vytvoří základní skupinu na MS v hokeji se šesti týmy. 
  - Nastaví možnost sázet na pořadí ve skupině. Vypíše 3 různé kurzy: Jeden před začátkem turnaje, druhé dva v průběhu.
  - Nechá vsadit 2 sázející. Oba vsadí před začátkem turnaje (tj. na první kurz), druhý pak podá další sázku v průběhu (na druhý kurz).
  - Zaznamená výsledky zápasů, vypíše celkové pořadí týmů.
  - **BONUS:** Na základě výsledků bojů v základní skupině vytvoří aplikace postupového pavouka, kde bude hrát první s posledním, druhý s předposledním a třetí se čtvrtým (pro jednoduchost nebudeme vytvářet a míchat několik skupin), zaznamená výsledky a vypíše pořadí prvních 4 týmů.
  - Týmy, závodníci, kurzy apod. budou definování přímo v kódu aplikace. Nebudou se tedy číst ze souboru ani databáze. Je ale nutné, aby data byla do kódu integrována přehledně s možností snadné modifikace.

  
## Akceptační kritéria

- Dodržování **Single Responsibility Principle:** Každá třída musí mít jednu jasně definovanou odpovědnost. Vyhněte se "božským objektům" (např. třída Sport, která dělá vše).
- Dodržování **Interface Segregation Principle:** Pro konceptualizaci (požadované funkce/operace) definujte úzce zaměřená dobře zdokumentovaná rozhraní. Separujte implementaci od konceptualizace.
- **Rozšiřitelnost, Open-Close Principle:** Návrh by měl být rozšiřitelný o nové sporty (např. e-sporty) nebo nového typu sázek (např. handicap) bez zásahu do stávajícího kódu.
- **Organizace kódu:** Rozdělte kód do logických balíků (např. cz.fi.muni.pb162.betting.model.sports, ...bet, ...events). 
- **Základ SW architektury:** Oddělte "pasivní datové třídy" od tříd poskytujících aplikační logiku (něco jako rozdělení tříd do datové a aplikační vrstvy).
- **Standardy:** Dodržujte Java konvence, striktní zapouzdření atd.
- **Bonusové body:** Za použití návrhových vzorů, implementaci bonusové funkcionality, nebo jinou zvlášť povedenou dekompozici může cvičící udělit bonusové body. Ty se zapíší se do aktivit na cvičení.
- **Použití LLM**: Používání AI není zakázáno, ale nezkoušejte "reviewer-driven" strategii "odevzdám kód vygenerovaný LLM přímo z textu zadání, počkám na code review a začnu upravovat podle připomínek". Můžete se dočkat lakonické odpoví ve stylu "Vygenerováno pomocí LLM bez jakékoliv invence s mnoha chybami. Nutno předělat." a připravit se tak o jeden pokus o odevzdání (cvičící může omezit počet pokusů).
- **Vyplnění zpětné vazby:** Pro akceptaci je nutné vyplnit `FEEDBACK.MD`.

## Realizace a odevzdání

Postupujte podobně jako u semestrálního projektu:
- Udělejte si privátní fork tohoto projektu, nastavte cvičícímu roli developer
- Řešení provádějte ve vývojové větvi (nikoliv v `main`)
- Pro odevzdání udělejte merge request, cvičícího nastavte jako reviewera
- Případné požadované opravy commitujte do stejné vývojové větve, dokud nebude cvičící spokojen a neprovede merge.

Případné problémy a dotazy řešte přes předmětové fórum v ISu (fórum celého předmětu, nikoliv seminární skupiny)
