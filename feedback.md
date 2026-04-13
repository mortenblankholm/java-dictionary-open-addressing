# Feedback på Dictionary implementering

Hej Morten. Du har fat i mange af de rigtige koncepter, især omkring genbrug af slettede pladser og robust hash-beregning. Der er dog et par kritiske ting, der mangler, før din kode virker efter hensigten.

## Fokusområder til forbedring

### 1. `get` metoden er tom
Din `get` metode returnerer altid `null`. For at den skal virke, skal du implementere en søgeløkke magen til den, du har i `remove`, hvor du leder efter nøglen og returnerer værdien, hvis du finder den.

### 2. `NullPointerException` i `put`
Ligesom i `get` og `remove`, skal du være forsigtig med at tilgå `entry.key`, hvis `entry` er `null`.
*   **Problem:** I din `put`-metode, hvis du finder en tom plads (`entry == null`), indsætter du et nyt element, men du glemmer at afslutte metoden med `return null;`. Løkken fortsætter, og når den rammer `if (entry.key.equals(key))`, vil den gå ned, fordi `entry` er `null`.

### 3. Logik for indsættelse på `DELETED` pladser
I `put`-metoden har du en god idé med at genbruge `firstDeletedIndex`. Men husk: Du må kun indsætte på en slettet plads, hvis du er 100% sikker på, at nøglen ikke findes længere fremme i søgestien. Ellers risikerer du at have den samme nøgle to gange i tabellen. Din nuværende løkke er tæt på, men mangler lige at blive færdiggjort korrekt.

## De gode takter
*   **Hash-beregning:** Super godt, at du bruger bitwise AND (`& 0x7fffffff`). Det er den mest robuste måde at håndtere negative hash-koder i Java på.
*   **Lazy Deletion:** Din brug af `DELETED` sentinel-objektet er helt korrekt tænkt og implementeret i `remove`.
*   **Input validering:** Godt at du tjekker for `null` i starten af `put`.

## Småting
*   **Typo:** Du har glemt et 'd' i klassenavnet: `DictionaryOpenAdressing` (skrives normalt `Addressing`).

**Opsummering:** Du har forstået teorien bag åben adressering rigtig godt. Hvis du får implementeret `get` og rettet din exit-logik i `put`, har du en rigtig fin aflevering.

**Godt arbejde!**
