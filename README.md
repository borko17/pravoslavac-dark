# Pravoslavac Dark (LSPosed modul)

LSPosed (Xposed) modul za Android aplikacije **Pravoslavac** (`com.pravoslavac`) i **Житије светих**
(`com.zitijesvetih`). Za obe aplikacije isti je skup opcija, tema i podešavanja. Dodaje tamnu temu sa
potpuno prilagodljivim bojama, nasumično generisane teme i nekoliko opcija za ponašanje aplikacije pri pokretanju
i prikazu teksta.

> Nezvanični modul. Nije povezan sa autorima aplikacija Pravoslavac i Житије светих.

## Mogućnosti

- **Tamna tema** za celu aplikaciju: trake i tabovi, liste, meni, redovi kalendara, dijalozi, kao i
  sadržaj knjiga, molitvi i žitija (WebView)
- **Uređivač tema**: 47 podesivih boja (među njima zasebne boje nedeljne trake, meseca i godine i naslova kalendara; i njih zadaje generator nasumičnih tema), birač boje (prstenovi nijanse, zasićenosti i svetline + unos
  hex koda), preimenovanje, brisanje, kopiranje i neograničeno vraćanje izmena (undo).
- **Nasumične teme** (svetle ili tamne) sa zagarantovanim kontrastom slova i pozadine (WCAG omjer
  kontrasta), uključujući teme generisane iz vlastite boje pozadine i boje praznika.
- **Fontovi**: poseban tab; za svaki tekst ćirilični Google font i veličina. Fontovi nisu u aplikaciji, preuzimaju se
  po izboru (vidi odeljak *Fontovi*).
- **Prenos tema** preko klipborda (kopiraj sve / učitaj kopirane).
- **Rezervna kopija u datoteku**: izvoz i uvoz svih podešavanja (opcije, teme, izbor fontova) u jednu `.json` datoteku.
- **Preskakanje uvodnog ekrana** (splash).
- **Otvaranje kalendara pri pokretanju** (tekući mesec) umesto žitija za tekući dan.
- **Tekst poravnat levo** umesto obostranog (justified) – u WebView sadržaju i u nativnim `TextView` poljima.
- Podešavanja su **unutar same aplikacije** (Православац, odnosno Житије светих); modul nema vlastitu ikonu u launcheru.
  Svaka aplikacija ima svoja nezavisna podešavanja i teme.

## Fontovi

Poseban tab **Фонтови** u Podešavanjima (pored „Опције“ i „Теме“). Fontovi ne zavise od teme boja.

Preuzeti fontovi se kopiraju u privatni prostor Pravoslavca (modul ih šalje preko `FontProvider`-a; ne koristi se zastarjeli „New XSharedPreferences“ LSPosed-a, pa nema upozorenja o zastarjeloj funkciji). Fontovi preuzeti ranijim verzijama prenose se automatski pri prvom korištenju.

Pravoslavac nema dozvolu za internet, pa mrežu za njega radi sam modul (ima `INTERNET`, koristi se samo pri pritisku
na „Preuzmi“). Sve se radi **u tabu „Фонтови“ unutar Pravoslavca**, bez prebacivanja u drugu aplikaciju: panel traži od modula
preko njegovog `FontProvider`-a spisak, pregled i preuzimanje (dozvoljeni su samo Pravoslavac i Житије светих).

1. Podešavanja → Фонтови → **Преузимање фонтова ▾** (ili „＋ Преузми фонтове…“ u izboru fonta) otvara panel sa spiskom.
2. Pritisnite **Preuzmi** uz željeni font. Spisak sadrži samo fontove sa ćirilicom (ugrađen je kraći spisak; dugme
   „Osvježi spisak“ povlači sve, a ima i pretragu). Font bez srpskih slova se odbacuje.
   Svaki font se prije preuzimanja prikazuje u pregledu (pangram sa svim slovima srpske ćirilice); za pregled se
   preuzima samo mali isječak (nekoliko KB, čuva se u kešu).
3. U tabu „Фонтови“ izaberite font i veličinu (50–200 %) za svaki tekst posebno, ili odjednom za ceo kalendar
   Posebne stavke teksta u kalendaru: datum u traci dana, dan u istoj traci, „мрс“ i oznake postova (вода, уље и
   вино...) prepoznaju se po sadržaju teksta. Crkvenoslovenski fontovi (`triodion-ieUcs` i `IrmolSkun_0`) se automatski izuzimaju.
   (prvi red „Цео календар“). Izmene se vide kad zatvorite podešavanja.

Da bi panel radio, u LSPosed-u uključite modul i za „System Framework“ (android), pa restartujte telefon (modul tako postaje vidljiv Pravoslavcu, Android 11+). Ako panel ipak javi da modul nije dostupan, provjerite to. Aplikacija modula nema svoj ekran za fontove
(samo kratko obavještenje); preuzimanje je isključivo u Pravoslavcu, ali modul treba ostati instaliran.

Napomene: font se primenjuje na ceo tekst datog tipa (slova u tekstu koja imaju drugu boju preko `ForegroundColorSpan`
zadržavaju font tog teksta); „Посећени линкови“ nemaju poseban font ni veličinu (preglednik to ne dozvoljava),
koriste podešavanje linkova. Veličina „Текст житија, књига и молитви“ menja zoom teksta cele stranice.

## Zahtevi

- Android 5.0+ (`minSdk 21`)
- Instaliran **Pravoslavac** (`com.pravoslavac`) i/ili **Житије светих** (`com.zitijesvetih`, testirano na 1.3.8)
- **LSPosed** (ili drugi okvir kompatibilan sa Xposed API-jem 93)

## Instalacija

1. Preuzmite najnoviji `Pravoslavac_Dark_<verzija>.apk` iz sekcije **Releases** i instalirajte ga.
2. U LSPosed-u otvorite **Moduli**, uključite **Pravoslavac Dark** i u opsegu (scope) označite
   `com.pravoslavac` i/ili `com.zitijesvetih` i `System Framework`.
3. Prisilno zaustavite aplikaciju i pokrenite je ponovo.

Modul se pojavljuje u LSPosed-u pod nazivom *Pravoslavac Dark*, a paket je `io.github.borko17.pravoslavac.dark`.

## Podešavanja

U aplikaciji (Pravoslavac ili Житије светих) otvorite bočni meni i izaberite poslednju grupu, **Podešavanja** (ikonica zupčanika).
Ekran ima dva taba: **Opcije** i **Teme**.

### Tab Opcije

Sve tri opcije su podrazumevano uključene.

| Opcija | Šta radi |
| --- | --- |
| **Preskoči uvodni ekran** | Aplikacija se otvara bez uvodnog ekrana. |
| **Aplikacija otvara kalendar** | Pri pokretanju se otvara kalendar (tekući mesec i godina) umesto žitija za taj dan. |
| **Tekst poravnat levo** | Isključuje obostrano poravnanje teksta. |

Promena opcije „Tekst poravnat levo“ primenjuje se kad zatvorite podešavanja.

Nema više prekidača za isključivanje tema: originalne boje aplikacije su ugrađena tema **Православац** (vidi niže).

#### Rezervna kopija

Pri dnu taba **Opcije**: **Izvezi u datoteku** (sistemski izbor mjesta i imena, `pravoslavac-dark-podesavanja-<datum>.json`) i **Uvezi iz datoteke**.
Datoteka sadrži opcije, sve teme, izabranu temu i izbor fontova po tekstovima. Sami fontovi se ne čuvaju: fontovi iz
datoteke koji nisu preuzeti na tom telefonu vraćaju se na originalni, a obavještenje nabraja koje treba ponovo preuzeti
(tab Fontovi). Uvoz **zamjenjuje** trenutna podešavanja (prije toga traži potvrdu). Datoteka iz Pravoslavca može se
uvesti i u Житије светих i obrnuto. Birač datoteka otvara modul (`BackupActivity`), jer Pravoslavac nema vlastitu
dozvolu ni obradu rezultata; zato modul mora ostati instaliran i vidljiv Pravoslavcu (System Framework u LSPosed-u).

### Tab Teme

Gore su opcije za **Automatsku temu**:

- **Isključeno (ručni izbor)** – tema se bira ručno sa liste ispod.
- **Prema sistemskoj temi** – prebacuje se između izabrane svetle i tamne teme zavisno od sistemskog tamnog režima telefona.
- **Prema satnici (dobu dana)** – prebacuje se između izabrane svetle i tamne teme prema satima (podesiv početak svetle i tamne teme, npr. 07:00 – 19:00).

Kada je uključena automatska tema, možete izabrati koja se tema koristi kao svetla a koja kao tamna (npr. ugrađena tema **Православац** kao svetla, a **Тамна** ili vaša prilagođena tema kao tamna). Dodir na temu u listi ručnog izbora automatski prebacuje režim na ručni izbor.

Prva u listi je ugrađena tema **Православац**: originalne boje aplikacije (modul ih ne dira). Ona je samo za
izbor, nema dugme **⋮** (nema uređivanja, preimenovanja, kopiranja ni brisanja). Fontovi, levo poravnanje i ostale opcije
rade i uz nju. Prelaz između nje i ostalih tema ponovo pravi ekran aplikacije. Ako je ranije bio isključen prekidač „Teme“,
izabrana je „Православац“.

Dodir na ostale teme bira ih, a dugme **⋮** pored njih otvara meni:

- **Uredi boje** – dodir na kvadrat boje otvara birač boje (ili upišite hex šifru),
- **Preimenuj**,
- **Kopiraj**,
- **Obriši** (mora ostati bar jedna tema).

Traka s ikonicama ispod liste:

| Ikonica | Akcija |
| --- | --- |
| + | **Nova tema** – pravi kopiju odabrane teme i odmah otvara uređivanje boja |
| Kocka sa + | **Nova nasumična tema** – svetla, tamna, ili iz vaše boje (vidi dole) |
| Kružna strelica | **Ponovo generiši** odabranu nasumičnu temu |
| Dva lista | **Kopiraj sve teme** u klipbord (JSON) |
| Lepljenje | **Učitaj kopirane teme** iz klipborda (već postojeće se preskaču) |

U uređivaču boja dugme **Vrati** vraća jednu boju unazad (čuva se do 300 koraka po temi).

## Teme

Ugrađena je jedna tema, **Tamna**, a sve ostale pravite sami.

| Grupa | Boje |
| --- | --- |
| Pozadine | kalendar, meni, knjige i žitija, tabovi |
| Kalendar | neparni dani, okvir današnjeg dana |
| Tekst | kalendar i podmeniji, naslovi/praznici/postovi, oznake verzija (Srpski, Crkvenoslovenski), liste knjiga i molitvi, slova na tabovima, linkovi, posećeni linkovi |
| Elementi | traka meseca i godine, klizač |
| Linije | ispod aktivnog taba, ispod datuma u kalendaru, razdelnici kalendara i menija, liste molitvi i knjiga |

### Nasumične teme

Izbor iz menija „Nasumična tema“:

- **Svetla** / **Tamna** – potpuno nasumična tema.

**Zaključavanje boja:** u uređivaču boja svaka boja ima katanac. Zaključana boja se ne menja pri **Ponovo generiši**:
sve ostale boje se prave ponovo, a zaključane ostaju kakve jesu (i dalje zaključane). Ako je zaključana pozadina,
tema se pravi oko nje (svetla/tamna po njenoj svetlini), a ako je zaključana boja praznika, naslovi i praznici prate
njenu nijansu. Ako je zaključana pozadina morala biti prilagođena radi čitljivosti, ostale boje se računaju prema
prilagođenoj, ali zaključana vrednost se čuva tačno. Zaključane boje se čuvaju uz temu (i u rezervnoj kopiji).

Generisane teme dobijaju nazive tipa „boja + imenica“ (npr. *rubinska …*). Zato **Ponovo generiši** radi samo na
temama koje nisu preimenovane.
