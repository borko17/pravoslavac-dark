package patch.kalendar;

import java.util.Random;
import java.util.Set;

/**
 * Nazivi generisanih tema: "<Pridjev boje> <imenica>" (pridjev pocinje velikim slovom). Pridjev je ime boje iz tabele COLORS koje je najblize
 * boji pozadine (npr. "рубинска", "пудераста", "тегет"). Imenica se bira iz svih rodova (muski, zenski, srednji),
 * a pridjev se slaze sa njenim rodom. Bez Android/Xposed zavisnosti.
 */
final class NameGen {
    private NameGen() {}

    /** Prefiks naziva generisane teme (prazan = nema prefiksa). */
    static final String PREFIX = "";

    // gramaticki rod imenice (indeks u NOUNS)
    static final int MASC = 0;
    static final int FEM = 1;
    static final int NEUT = 2;

    /** Ispod ove zasicenosti boja se smatra sivom (bez nijanse). */
    private static final float NEUTRAL = 0.04f;

    private static final String[][] NOUNS = {
            // MASC
            {
            "пас", "вук", "лав", "орао", "соко", "коњ", "јеж", "зец",
            "паун", "делфин", "јелен", "слон", "кит", "тигар", "леопард", "кенгур",
            "пингвин", "јастреб", "лептир", "крокодил", "камен", "облак", "дуб", "бор",
            "храст", "кестен", "јавор", "мост", "торањ", "брод", "воз", "балон",
            "вулкан", "океан", "поток", "талас", "чаробњак", "витез", "пират", "морнар",
            "ковач", "мајстор", "астронаут", "кактус", "фењер", "сат", "кишобран", "мрав",
            "пуж", "скакавац", "кос", "славуј", "лабуд", "голуб", "врабац", "детлић",
            "фазан", "бик", "миш", "хрчак", "дабар", "јазавац", "рис", "јагуар",
            "гепард", "носорог", "лемур", "мајмун", "вомбат", "сурикат", "шаран", "сом",
            "октопод", "корал", "цврчак", "бумбар", "гуштер", "камелеон", "змај", "феникс",
            "једнорог", "вилењак", "патуљак", "див", "мађионичар", "путник", "ормар", "тепих",
            "јастук", "прозор", "кључ", "прстен", "бисер", "дијамант", "чамац", "сплав",
            "извор", "водопад", "врх", "гусар", "капетан", "истраживач", "краљ", "принц", "цар",
            "лист", "бубањ", "клавир", "свитац", "медењак", "колачић", "сладолед", "пудинг", "џем", "ранац",
            "цртеж", "робот", "аутобус", "трамвај", "авион", "хеликоптер", "бицикл", "трактор",
            "камион", "багер", "акваријум", "сок", "чај", "колач", "сендвич", "кекс",
            "бисквит", "шећер", "мед", "сир", "јогурт", "орах", "лешник", "бадем",
            "парадајз", "кромпир", "грашак", "лук", "кукуруз", "краставац", "тобоган",
            "пешкир", "чешаљ", "шешир", "шал", "џемпер", "капут", "поклон",
            "хипопотам", "лавић", "тигрић", "слончић", "мајмунчић", "зечић", "пилић", "пужић",
            "коњић", "морж", "ирвас", "лос", "срндаћ", "мрмот", "папагај", "сокол",
            "пеликан", "фламинго", "тукан", "петао", "чворак", "кобац", "црвендаћ", "рак",
            "јастог", "комарац", "стршљен", "паук", "црв", "алигатор", "жабац",
            "диносаурус", "трицератопс", "тиранозаурус", "птеродактил", "мамут", "бизон", "пони", "јарац",
            "лисац", "мравојед", "орангутан", "павијан", "скунс", "ракун", "твор", "козорог",
            "мачак", "булдог", "лабрадор", "хрт",
            "аутомобил", "крем", "лимун",
            "грејпфрут", "ананас", "кокос", "саксофон", "микрофон", "телефон", "компјутер",
            "лаптоп", "таблет", "телевизор", "чајник", "лонац",
            "тањир", "шестар", "лењир", "замак", "дворац", "тунел", "парк", "врт",
            "стадион", "хотел", "циркус", "сателит", "метеор", "астероид", "телескоп",
            "микроскоп", "гром", "мраз", "ледењак", "залив", "гребен", "кањон", "шатор",
            "падобран", "лифт", "кофер", "новчаник", "сто", "сунђер", "сапун",
            "подрум", "таван", "зид", "кров", "праг", "димњак", "камин", "оџак",
            "пут", "тротоар", "семафор", "аутопут", "аеродром", "пароброд", "једрењак", "камп",
            "роштиљ", "пикник", "излет", "календар", "дневник", "стрип", "филм",
            "пасуљ", "купус", "карфиол", "спанаћ"
            },
            // FEM
            {
            "мачка", "лисица", "сова", "рода", "веверица", "жирафа", "патка", "зебра",
            "корњача", "пчела", "ласта", "риба", "медуза", "планета", "шума", "планина",
            "долина", "пећина", "обала", "кула", "тврђава", "кућа", "соба", "лампа",
            "ружа", "јабука", "крушка", "купина", "малина", "јагода", "трешња", "дуња",
            "лубеница", "чаролија", "мелодија", "бура", "магла", "олуја", "дуга", "јесен",
            "зора", "ноћ", "капља", "пахуља", "пустиња", "лопта", "коза", "овца",
            "жаба", "сврака", "срна", "видра", "камила", "лама", "горила", "панда",
            "коала", "хоботница", "бубамара", "шимпанза", "голубица", "ластавица", "чапља", "кртица",
            "сеница", "ласица", "књига", "колиба", "вила", "палуба", "једрилица", "подморница",
            "локомотива", "виолина", "гитара", "ливада", "стена", "роса", "киша", "пара",
            "ватра", "искра", "липа", "топола", "врба", "јела", "смрча", "бреза",
            "буква", "љубичица", "лала", "лаванда", "камилица", "нана", "маслина", "кајсија",
            "шаргарепа", "паприка", "пшеница", "тишина", "радост", "слобода", "тајна", "бајка",
            "легенда", "нота", "прича", "авантура", "загонетка", "машта", "идеја", "магија",
            "нада", "срећа", "дружба", "храброст", "доброта", "ракета", "лизалица", "кифла",
            "бојица", "торта", "палачинка", "чоколада", "крофна", "пица", "банана", "поморанџа",
            "мандарина", "лимунада", "лопата", "канта", "играчка", "лутка", "корпица", "слагалица",
            "принцеза", "птица", "свеска", "оловка", "торба", "кутија", "школа", "табла",
            "гумица", "капа", "чарапа", "чизма", "ципела", "јакна", "кошница", "пахуљица",
            "капљица", "тратинчица", "краљица", "царица", "рибица", "жабица", "мравица", "пчелица",
            "кућица", "лађица", "причица", "салата", "змија",
            "кобра", "врана", "кукавица", "гусеница", "мува", "оса", "фока", "орка",
            "пастрмка", "кока", "кошута", "антилопа", "газела", "маца", "лавица", "тигрица",
            "слоница", "мајмуница", "зечица", "кобила", "свињица", "сирена", "орлица", "лабудица",
            "ровка", "крастача", "саламандра", "игуана", "лигња",
            "бомбона", "лазања", "тестенина", "чаша", "шоља",
            "кашика", "виљушка", "чинија", "флаша", "четка", "четкица", "клупа", "столица",
            "кухиња", "учионица", "капија", "ограда", "стаза", "улица", "чесма", "фонтана",
            "љуљашка", "клацкалица", "тераса", "степеница", "палата", "летелица", "плажа", "муња",
            "зима", "комета", "галаксија", "васиона", "кугла", "коцка", "труба", "фрула",
            "хармоника", "харфа", "тамбура", "пекара", "библиотека", "радионица", "болница", "продавница",
            "пијаца", "станица", "пруга", "кеса", "рукавица", "кошуља", "сукња", "хаљина",
            "патика", "маска", "круна", "бакља", "забава", "журка", "игра", "трка",
            "утакмица", "награда", "медаља", "мапа", "ризница", "звиждаљка", "пиштаљка", "позорница",
            "сцена", "улазница", "карта", "камера", "антена", "батерија", "сијалица", "боца",
            "тегла", "гаража",
            "башта", "леја", "дизалица", "цистерна", "капсула", "орбита", "мећава",
            "лавина", "поплава", "бара", "локва", "дина", "палма", "шала",
            "креда", "спужва", "када", "славина", "сапуница", "јелка", "шишарка",
            "печурка", "вишња", "мачица", "стонога", "пилица", "вага", "пумпа", "врећа",
            "грана", "гранчица", "флаута", "марка", "порука", "честитка", "разгледница"
            },
            // NEUT
            {
            "маче", "пиле", "јагње", "теле", "паче", "куче", "лане", "младунче",
            "дрво", "језеро", "море", "поље", "брдо", "небо", "сунце", "огледало",
            "перо", "крило", "срце", "зрно", "јаје", "дугме", "острво", "стакло",
            "злато", "сребро", "јутро", "вече", "подне", "чудо", "јато", "стадо",
            "једро", "весло", "звоно", "воће", "лишће", "камење", "блато", "дрвеће",
            "јаре", "орле", "језерце", "царство", "краљевство", "село", "жбуње", "грмље",
            "биље", "поврће", "грожђе", "перје", "крзно", "ћебе", "одело", "звонце",
            "ехо", "благо", "весеље", "путовање", "лутање", "откриће", "обећање", "игралиште", "поподне", "изненађење",
            "стабло", "срнче", "лавче", "слонче", "мајмунче", "пингвинче",
            "делфинче", "лисиче", "парче", "огледалце", "дрвце", "острвце", "облаче", "сунашце",
            "стабалце", "одмаралиште", "купалиште", "тесто",
            "јело", "пиће", "кино", "сито", "клупко", "сидро", "позориште",
            "другарство", "пријатељство",
            "кенгурче", "жирафче", "слово", "писмо", "коло",
            "славље", "зеленило", "пециво",
            "зече", "штене",
            "слатко", "кормило", "возило", "јастуче", "ведро", "обданиште", "одмориште",
            "скровиште", "двориште", "крдо",
            "скакутање", "шапутање", "свирање", "рибарење", "размишљање", "сањање", "маштање", "знање",
            "зрнце", "брдашце"
            }
    };

    // ------------------------------------------------------------------ imena boja

    /**
     * Imena boja: {osnova pridjeva, RRGGBB}. Osnova sa "=" ispred je nepromjenljiva rijec (бордо, беж, крем...)
     * pa ne dobija nastavke.
     */
    private static final String[][] COLORS = {
            {"црвен", "FF0000"},
            {"гримизн", "DC143C"},
            {"скерлетн", "FF2400"},
            {"карминск", "960018"},
            {"рубинск", "E0115F"},
            {"=бордо", "800020"},
            {"вишњаст", "C2185B"},
            {"трешњаст", "DE3163"},
            {"малинаст", "E30B5C"},
            {"коралн", "FF7F50"},
            {"лососов", "FA8072"},
            {"цигластоцрвен", "CB4154"},
            {"ружичаст", "FFC0CB"},
            {"пудераст", "FADADD"},
            {"=циклама", "C71585"},
            {"=фуксија", "FF00FF"},
            {"=магента", "FF00A8"},
            {"љубичаст", "800080"},
            {"пурпурн", "9B30FF"},
            {"лавандаст", "B57EDC"},
            {"јоргованаст", "C8A2C8"},
            {"аметистн", "9966CC"},
            {"шљиваст", "8E4585"},
            {"=индиго", "4B0082"},
            {"плав", "0000FF"},
            {"модр", "00008B"},
            {"азурн", "007FFF"},
            {"небескоплав", "87CEEB"},
            {"тиркизн", "40E0D0"},
            {"=аквамарин", "7FFFD4"},
            {"сафирн", "0F52BA"},
            {"кобалтн", "0047AB"},
            {"=ултрамарин", "120A8F"},
            {"краљевскоплав", "4169E1"},
            {"пруск", "003153"},
            {"петролејск", "005F6A"},
            {"леден", "D6F1F5"},
            {"зелен", "008000"},
            {"смарагдн", "50C878"},
            {"маслинаст", "808000"},
            {"жадаст", "00A86B"},
            {"пистацијаст", "93C572"},
            {"ментолн", "98FF98"},
            {"маховинаст", "8A9A5B"},
            {"папратаст", "4F7942"},
            {"лиметаст", "BFFF00"},
            {"травнат", "4CBB17"},
            {"малахитн", "0BDA51"},
            {"жалфијаст", "9CAF88"},
            {"боров", "01796F"},
            {"жут", "FFFF00"},
            {"лимунаст", "FFF44F"},
            {"златн", "FFD700"},
            {"ћилибарн", "FFBF00"},
            {"=окер", "CC7722"},
            {"шафранаст", "F4C430"},
            {"медн", "E6B422"},
            {"сенфаст", "FFDB58"},
            {"сламнат", "E4D96F"},
            {"наранџаст", "FFA500"},
            {"кајсијаст", "FBCEB1"},
            {"брескваст", "FFE5B4"},
            {"бакрен", "B87333"},
            {"рђаст", "B7410E"},
            {"=теракота", "E2725B"},
            {"=бундева", "FF7518"},
            {"смеђ", "A52A2A"},
            {"кестењаст", "954535"},
            {"чоколадн", "7B3F00"},
            {"карамелн", "C68E17"},
            {"лешникаст", "A67B5B"},
            {"орашаст", "654321"},
            {"=махагони", "C04000"},
            {"=сепија", "704214"},
            {"=беж", "F5F5DC"},
            {"=крем", "FFFDD0"},
            {"слоновачаст", "FFFFF0"},
            {"бисерн", "EAE0C8"},
            {"бел", "FFFFFF"},
            {"сив", "808080"},
            {"пепељаст", "B2BEB5"},
            {"сребрн", "C0C0C0"},
            {"графитн", "383838"},
            {"антрацитн", "293133"},
            {"челичн", "71797E"},
            {"црн", "000000"},
            {"винск", "722F37"},
            {"гранатн", "6C2B2B"},
            {"купинаст", "5B1F42"},
            {"патлиџанаст", "5A2A60"},
            {"=тегет", "1F2A44"},
            {"јелов", "014421"},
            {"шумск", "228B22"},
            {"маслинастозелен", "556B2F"},
            {"морскозелен", "2E8B57"},
            {"морскоплав", "006994"},
            {"кафен", "4B3621"},
            {"циметаст", "D2691E"},
            {"различкаст", "6495ED"},
            {"зумбуласт", "B8A9E8"},
            {"орхидејск", "DA70D6"},
            {"бомбонаст", "FF69B4"},
            {"крушкаст", "E1EC6A"},
            {"пролећн", "A8E6A1"},
            {"=цијан", "00FFFF"},
            {"перуникаст", "5A4FCF"},
            {"кукурузаст", "FBEC5D"},
            {"=шартрез", "DFFF00"},
            {"јабукаст", "8DB600"},
            {"шампањск", "F7E7CE"},
            {"нефритн", "6CD9A0"},
            {"бронзан", "CD7F32"},
            {"платинаст", "E5E4E2"},
            {"седефаст", "FFF5EE"}
    };

    private static final int N = COLORS.length;
    private static final String[] STEM = new String[N];
    private static final boolean[] FIXED = new boolean[N];
    private static final float[][] HSL = new float[N][];

    static {
        for (int i = 0; i < N; i++) {
            String st = COLORS[i][0];
            FIXED[i] = st.startsWith("=");
            STEM[i] = FIXED[i] ? st.substring(1) : st;
            HSL[i] = RandomTheme.rgbToHsl(0xFF000000 | Integer.parseInt(COLORS[i][1], 16));
        }
    }

    private static int idx(String stem) {
        for (int i = 0; i < N; i++) {
            if (STEM[i].equals(stem)) return i;
        }
        throw new IllegalStateException(stem);
    }

    private static String ending(int gender, String stem) {
        if (gender == MASC) return stem.endsWith("ов") ? "" : "и"; // присвојни: "лососов", "боров"
        if (gender == FEM) return "а";
        char c = stem.charAt(stem.length() - 1);
        return "љњжшчћџђј".indexOf(c) >= 0 ? "е" : "о";
    }

    private static String form(int gender, int i) {
        return FIXED[i] ? STEM[i] : STEM[i] + ending(gender, STEM[i]);
    }

    private static float hueDist(float a, float b) {
        float d = Math.abs(a - b) % 360f;
        return d > 180f ? 360f - d : d;
    }

    private static final int POOL_DARK = 0;     // tamne pozadine: tamna imena (svjetlina do 0.45)
    private static final int POOL_LIGHT = 1;    // svijetle pozadine: svijetla i pastelna imena (od 0.55)

    private static boolean inPool(int pool, int i) {
        float s = HSL[i][1];
        float l = HSL[i][2];
        if (s < 0.25f) return false;
        return pool == POOL_LIGHT ? l >= 0.55f : l <= 0.45f;
    }

    /** Boja iz skupa sa najblizom nijansom; izmedju skoro jednako blizih bira nasumicno. -1 ako je skup prazan. */
    private static int nearest(int pool, float hue, Random r) {
        float best = 1000f;
        for (int i = 0; i < N; i++) {
            if (inPool(pool, i)) best = Math.min(best, hueDist(hue, HSL[i][0]));
        }
        if (best >= 1000f) return -1;
        int[] ok = new int[N];
        int n = 0;
        for (int i = 0; i < N; i++) {
            if (inPool(pool, i) && hueDist(hue, HSL[i][0]) <= best + 8f) ok[n++] = i;
        }
        return ok[r.nextInt(n)];
    }

    /** Pridjev za pozadinu: ime najblize boje (tamna imena za tamne, svijetla za svijetle pozadine). */
    private static String bgAdjective(int gender, int bg, Random r) {
        float[] hsl = RandomTheme.rgbToHsl(bg);
        boolean light = hsl[2] >= 0.5f;
        if (hsl[1] < NEUTRAL) {
            if (!light) {
                if (hsl[2] < 0.05f) return form(gender, idx("црн"));
                return form(gender, idx(r.nextBoolean() ? "антрацитн" : "графитн"));
            }
            if (hsl[2] >= 0.985f) return form(gender, idx("бел"));
            return form(gender, idx(r.nextBoolean() ? "сребрн" : "пепељаст"));
        }
        int i = nearest(light ? POOL_LIGHT : POOL_DARK, hsl[0], r);
        return form(gender, i < 0 ? idx("сив") : i);
    }

    private static boolean validBgAdjective(int gender, String adj) {
        for (int i = 0; i < N; i++) {
            String f = form(gender, i);
            if (adj.equals(f)) return true;
        }
        return false;
    }

    private static boolean validHolidayAdjective(int gender, String adj) {
        for (int i = 0; i < N; i++) {
            if (adj.equals(form(gender, i))) return true;
        }
        return false;
    }

    private static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static boolean validAdjective(int gender, String adj) {
        // pridjev mora poceti velikim slovom; ostalo se provjerava bez njega
        if (adj.isEmpty() || !Character.isUpperCase(adj.charAt(0))) return false;
        adj = Character.toLowerCase(adj.charAt(0)) + adj.substring(1);
        if (gender != NEUT) return validBgAdjective(gender, adj);
        int dash = adj.indexOf('-');
        if (dash < 0) return validBgAdjective(gender, adj);
        if (dash == 0) return false;
        return validBgAdjective(gender, adj.substring(0, dash))
                && validHolidayAdjective(gender, adj.substring(dash + 1));
    }

    // ------------------------------------------------------------------ nazivi

    private static String randomNoun(int gender, Random r) {
        String[] nouns = NOUNS[gender];
        return nouns[r.nextInt(nouns.length)];
    }

    /** Nasumican rod, srazmjerno broju imenica svakog roda (sve imenice imaju istu sansu). */
    private static int randomGender(Random r) {
        int total = 0;
        for (String[] n : NOUNS) total += n.length;
        int k = r.nextInt(total);
        for (int g = 0; g < NOUNS.length; g++) {
            if (k < NOUNS[g].length) return g;
            k -= NOUNS[g].length;
        }
        return MASC;
    }

    /** Naziv iz boje pozadine (0xRRGGBB ili 0xffRRGGBB): imenica bilo kog roda, pridjev se slaze sa njom. */
    static String make(Random r, int bg) {
        int gender = randomGender(r);
        String adj = bgAdjective(gender, bg, r);
        return PREFIX + capitalize(adj) + " " + randomNoun(gender, r);
    }

    /**
     * Naziv koji nije u skupu zauzetih: mijenja se samo imenica iz zadatog naziva (pridjev ostaje, pa i imenica
     * ostaje istog roda), a poslije 200 pokusaja dodaje broj.
     */
    static String unique(Random r, Set<String> taken, String name) {
        int gender = parse(name);
        if (gender < 0) gender = MASC;
        int sp = name.indexOf(' ', PREFIX.length());
        String start = sp < 0 ? name : name.substring(0, sp + 1);
        String n = name;
        for (int i = 0; i < 200 && taken.contains(n); i++) n = start + randomNoun(gender, r);
        int k = 2;
        String base = n;
        while (taken.contains(n)) n = base + " " + (k++);
        return n;
    }

    /**
     * Rod ako naziv izgleda kao naziv generisane teme (prefiks, pridjev boje i imenica iz spiska, rod se slaze),
     * inace -1. Preimenovana tema se zato ne prepoznaje.
     */
    static int parse(String name) {
        if (name == null) return -1;
        int sp = name.indexOf(' ');
        if (sp <= 0) return -1;
        String adj = name.substring(0, sp);
        // unique() moze dodati sufiks " 2", " 3"...
        String noun = name.substring(sp + 1).replaceFirst(" \\d+$", "");
        for (int g = 0; g < NOUNS.length; g++) {
            for (String n : NOUNS[g]) {
                if (n.equals(noun) && validAdjective(g, adj)) return g;
            }
        }
        return -1;
    }
}
