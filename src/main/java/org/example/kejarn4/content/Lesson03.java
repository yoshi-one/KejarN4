package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.ArrayList;
import java.util.List;

/** Seluruh isi Bab 3. */
public class Lesson03 implements LessonContent {

    private static final String[][] WORDS = {
            {"ここ", "sini"}, {"そこ", "situ"}, {"あそこ", "sana"}, {"どこ", "di mana"},
            {"こちら", "sini (sopan)"}, {"そちら", "situ (sopan)"}, {"あちら", "sana (sopan)"},
            {"どちら", "di mana (sopan)"}, {"きょうしつ", "ruang kelas"}, {"しょくどう", "kantin"},
            {"じむしょ", "kantor"}, {"かいぎしつ", "ruang rapat"}, {"うけつけ", "meja informasi"},
            {"ロビー", "lobi"}, {"へや", "kamar"}, {"トイレ", "toilet"}, {"おてあらい", "kamar kecil"},
            {"かいだん", "tangga"}, {"エレベーター", "lift"}, {"エスカレーター", "eskalator"},
            {"じどうはんばいき", "mesin jual otomatis"}, {"でんわ", "telepon"},
            {"おくに", "negara (lawan bicara)"}, {"かいしゃ", "perusahaan"}, {"うち", "rumah"},
            {"くつ", "sepatu"}, {"ネクタイ", "dasi"}, {"ワイン", "anggur (minuman)"},
            {"うりば", "tempat penjualan"}, {"ちか", "bawah tanah"}, {"～かい", "lantai ke-..."},
            {"なんがい", "lantai berapa"}, {"～えん", "... yen"}, {"いくら", "berapa harganya"},
            {"ひゃく", "ratus"}, {"せん", "ribu"}, {"まん", "puluh ribu"},
            {"すみません", "maaf, permisi"}, {"どうも", "terima kasih"},
            {"いらっしゃいませ", "selamat datang (di toko)"},
            {"～を みせて ください", "tolong perlihatkan ..."}, {"じゃ", "kalau begitu"},
            {"～を ください", "saya minta ..."}, {"イタリア", "Italia"}, {"スイス", "Swiss"},
            {"フランス", "Prancis"}, {"ジャカルタ", "Jakarta"}, {"バンコク", "Bangkok"},
            {"ベルリン", "Berlin"}, {"しんおおさか", "Shin-Osaka (nama stasiun)"}
    };

    @Override
    public List<Sentence> vocabulary() {
        List<Sentence> list = new ArrayList<>();
        for (String[] word : WORDS) {
            list.add(s(word[0], word[1]));
        }
        return list;
    }

    @Override
    public List<GrammarPoint> grammarPoints() {
        return List.of(
                g("ここ／そこ／あそこ",
                        "Menunjuk tempat. ここ tempat pembicara, そこ tempat lawan bicara, あそこ jauh dari "
                                + "keduanya. Jika berada di area yang sama, tempat itu disebut ここ.",
                        s("ここは きょうしつです。", "Di sini ruang kelas.")),
                g("こちら／そちら／あちら／どちら",
                        "Menunjuk arah. Dipakai juga sebagai bentuk sopan untuk tempat.",
                        s("エレベーターは あちらです。", "Lift ada di sebelah sana.")),
                g("N は ＋ tempat です",
                        "Menyatakan di mana benda atau orang berada.",
                        s("でんわは にかいです。", "Telepon ada di lantai dua."),
                        s("サリさんは じむしょです。", "Sari ada di kantor.")),
                g("どこ／どちら",
                        "Kata tanya tempat. どちら lebih sopan. Untuk nama negara, sekolah, atau "
                                + "perusahaan, pakai どこ atau どちら, bukan なん.",
                        s("おてあらいは どこですか。 …あそこです。", "Di mana kamar kecil? …Di sana."),
                        s("おくには どちらですか。 …インドネシアです。", "Anda dari negara mana? …Indonesia.")),
                g("N1 の N2 (asal barang)",
                        "N1 berupa negara atau perusahaan pembuat. Tanyakan dengan どこの.",
                        s("これは どこの くつですか。 …イタリアの くつです。",
                                "Ini sepatu buatan mana? …Buatan Italia.")),
                g("こ・そ・あ・ど",
                        "こ dekat pembicara, そ dekat lawan bicara, あ jauh dari keduanya, ど untuk bertanya.",
                        s("これ、それ、あれ、どれ", "benda"),
                        s("ここ、そこ、あそこ、どこ", "tempat"),
                        s("こちら、そちら、あちら、どちら", "arah atau tempat (sopan)")),
                g("お～",
                        "お menunjukkan rasa hormat pada hal milik lawan bicara.",
                        s("おくに", "negara Anda")),
                g("いくら (harga)",
                        "Menanyakan harga. Angka dibaca lalu ditambah えん.",
                        s("この ワインは いくらですか。 …せんごひゃくえんです。",
                                "Anggur ini berapa? …1.500 yen.")),
                g("Bilangan dan lantai",
                        "Sebagian bunyinya berubah, jadi perlu dihafal.",
                        s("さんびゃく、ろっぴゃく、はっぴゃく", "300, 600, 800"),
                        s("さんぜん、はっせん、いちまん", "3.000, 8.000, 10.000"),
                        s("いっかい、さんがい、ろっかい、はっかい", "lantai 1, 3, 6, 8"))
        );
    }

    @Override
    public List<Sentence> conversation() {
        return List.of(
                s("てんいん：いらっしゃいませ。", "Selamat datang."),
                s("サリ：すみません。ネクタイうりばは どこですか。", "Permisi. Di mana bagian dasi?"),
                s("てんいん：さんがいです。", "Di lantai tiga."),
                s("サリ：どうも。", "Terima kasih."),
                s("サリ：その ネクタイを みせて ください。それは どこのですか。",
                        "Tolong perlihatkan dasi itu. Buatan mana?"),
                s("てんいん：フランスのです。さんぜんえんです。", "Buatan Prancis. 3.000 yen."),
                s("サリ：じゃ、これを ください。", "Kalau begitu, saya minta ini."));
    }

    @Override
    public List<QuizItem> quiz() {
        List<QuizItem> quiz = new ArrayList<>();
        // Semua kosakata diuji, 12 di antaranya juga arah sebaliknya
        for (int i = 0; i < WORDS.length; i++) {
            String[] word = WORDS[i];
            String[] a = WORDS[(i + 7) % WORDS.length];
            String[] b = WORDS[(i + 19) % WORDS.length];
            String note = word[0] + " berarti " + word[1] + ".";
            quiz.add(q("Apa artinya?", word[0], word[1], a[1], b[1], note));
            if (i >= 8 && i < 20) {
                quiz.add(q("Bahasa Jepang untuk \"" + word[1] + "\"?", "",
                        word[0], a[0], b[0], note));
            }
        }
        // Menunjuk tempat: 10 soal
        add(quiz, new String[][]{
                {"Tempat Anda sendiri:", "___ は しょくどうです。", "ここ", "そこ", "あそこ"},
                {"Tempat lawan bicara:", "___ は じむしょですか。", "そこ", "ここ", "あそこ"},
                {"Jauh dari keduanya:", "___ は かいぎしつです。", "あそこ", "ここ", "そこ"},
                {"Bentuk sopan dari ここ:", "", "こちら", "そちら", "あちら"},
                {"Bentuk sopan dari そこ:", "", "そちら", "こちら", "どちら"},
                {"Bentuk sopan dari あそこ:", "", "あちら", "どちら", "こちら"},
                {"Bentuk sopan dari どこ:", "", "どちら", "どなた", "どれ"},
                {"\"Di sini lobi.\"", "", "ここは ロビーです。", "これは ロビーです。", "この ロビーです。"},
                {"\"Sari ada di kantor.\"", "", "サリさんは じむしょです。", "じむしょは サリさんです。", "サリさんの じむしょです。"},
                {"\"Lift ada di sebelah sana.\"", "", "エレベーターは あちらです。", "エレベーターは あれです。", "あの エレベーターです。"}
        }, "ここ, そこ, あそこ menunjuk tempat; こちら dan kawannya lebih sopan.");
        // Pola kalimat: 12 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "でんわ ___ にかいです。", "は", "の", "か"},
                {"Isi bagian kosong.", "これは にほん ___ くつです。", "の", "は", "か"},
                {"Isi bagian kosong.", "おてあらいは どこです ___ 。", "か", "の", "も"},
                {"Isi bagian kosong.", "この ワイン ___ ください。", "を", "の", "か"},
                {"Menanyakan letak toilet:", "", "トイレは どこですか。", "トイレは なんですか。", "どこは トイレですか。"},
                {"Menanyakan asal barang:", "", "これは どこの ワインですか。", "これは だれの ワインですか。", "これは どこは ワインですか。"},
                {"Menanyakan nama perusahaan dengan sopan:", "", "かいしゃは どちらですか。", "かいしゃは なんさいですか。", "かいしゃは いくらですか。"},
                {"Jawaban yang tepat:", "おくには どちらですか。", "インドネシアです。", "あちらです。", "せんえんです。"},
                {"Jawaban yang tepat:", "エレベーターは どこですか。", "あそこです。", "エレベーターです。", "はい、そうです。"},
                {"Jawaban yang tepat:", "これは どこの コンピューターですか。", "にほんのです。", "わたしのです。", "じむしょです。"},
                {"Mengapa memakai お pada おくに?", "", "menghormati milik lawan bicara", "membuat bentuk lampau", "menandai pertanyaan"},
                {"Menyebut negara Anda sendiri:", "", "くに", "おくに", "おへや"}
        }, "Perhatikan partikel dan kata tanyanya.");
        // Harga, bilangan, dan lantai: 16 soal
        add(quiz, new String[][]{
                {"Menanyakan harga:", "", "いくらですか。", "いくつですか。", "どこですか。"},
                {"Bacaan 100:", "", "ひゃく", "いちひゃく", "びゃく"},
                {"Bacaan 300:", "", "さんびゃく", "さんひゃく", "さんぴゃく"},
                {"Bacaan 600:", "", "ろっぴゃく", "ろくひゃく", "ろっびゃく"},
                {"Bacaan 800:", "", "はっぴゃく", "はちひゃく", "はっびゃく"},
                {"Bacaan 1.000:", "", "せん", "いっぜん", "ひとせん"},
                {"Bacaan 3.000:", "", "さんぜん", "さんせん", "さんまん"},
                {"Bacaan 8.000:", "", "はっせん", "はちせん", "はっぜん"},
                {"Bacaan 10.000:", "", "いちまん", "まん", "じゅうせん"},
                {"Bacaan 2.500 yen:", "", "にせんごひゃくえん", "にひゃくごせんえん", "にまんごせんえん"},
                {"Lantai 1:", "", "いっかい", "いちかい", "ひとかい"},
                {"Lantai 3:", "", "さんがい", "みかい", "さんぱい"},
                {"Lantai 6:", "", "ろっかい", "ろくかい", "ろっがい"},
                {"Lantai 8:", "", "はっかい", "はちがい", "やかい"},
                {"Lantai 10:", "", "じゅっかい", "じゅうがい", "とおかい"},
                {"Menanyakan lantai:", "", "なんがいですか。", "いくらですか。", "なんさいですか。"}
        }, "Hafalkan bunyi yang berubah.");
        // Situasi di toko: 6 soal
        add(quiz, new String[][]{
                {"Ucapan pegawai saat tamu masuk:", "", "いらっしゃいませ。", "すみません。", "どうも。"},
                {"Memanggil pegawai:", "", "すみません。", "いらっしゃいませ。", "じゃ。"},
                {"Ingin melihat sepatu:", "", "くつを みせて ください。", "くつを ください。", "くつは どこですか。"},
                {"Memutuskan membeli:", "", "じゃ、これを ください。", "これは いくらですか。", "これを みせて ください。"},
                {"Berterima kasih secara singkat:", "", "どうも。", "じゃ。", "いくら。"},
                {"Jawaban yang tepat:", "この ネクタイは いくらですか。", "せんえんです。", "さんがいです。", "フランスのです。"}
        }, "Pilih ungkapan sesuai situasinya.");
        // Tabel こ・そ・あ・ど: 6 soal
        add(quiz, new String[][]{
                {"Kelompok untuk bertanya:", "", "ど", "こ", "そ"},
                {"Kelompok untuk yang dekat lawan bicara:", "", "そ", "こ", "あ"},
                {"Lengkapi urutan:", "これ、それ、あれ、___", "どれ", "どこ", "どちら"},
                {"Lengkapi urutan:", "ここ、そこ、___、どこ", "あそこ", "あれ", "あちら"},
                {"Lengkapi urutan:", "こちら、___、あちら、どちら", "そちら", "そこ", "それ"},
                {"Kata tanya untuk benda (tiga pilihan atau lebih):", "", "どれ", "どこ", "どちら"}
        }, "こ, そ, あ menunjukkan jarak; ど dipakai untuk bertanya.");
        return quiz;
    }

    @Override
    public List<Question> questions() {
        return List.of(
                a("Tempat", "Apa beda ここ, そこ, dan あそこ?", "ここ tempat pembicara, そこ tempat lawan bicara, あそこ jauh dari keduanya."),
                a("Tempat", "Apa beda これ dan ここ?", "これ menunjuk benda, ここ menunjuk tempat."),
                a("Tempat", "Kapan memakai こちら?", "Untuk arah, atau tempat dengan nuansa sopan."),
                a("Tempat", "Bisakah こちら dipakai untuk orang?", "Bisa, saat memperkenalkan: こちらは サリさんです。"),
                a("Tempat", "Bagaimana jika lawan bicara berdiri di tempat yang sama?", "Tempat itu disebut ここ oleh keduanya."),
                a("Tempat", "Apa arti ちか?", "Lantai bawah tanah."),
                a("Tempat", "Apa beda トイレ dan おてあらい?", "Artinya sama. おてあらい lebih halus."),
                a("Tempat", "Apa beda へや dan うち?", "へや kamar, うち rumah."),
                a("Tempat", "Apa beda かいしゃ dan じむしょ?", "かいしゃ perusahaan, じむしょ ruang atau gedung kantor."),
                a("Pertanyaan", "Apa beda どこ dan どちら?", "Keduanya menanyakan tempat. どちら lebih sopan."),
                a("Pertanyaan", "Kenapa tidak memakai なんの untuk asal barang?", "なんの menanyakan jenis. Untuk negara atau perusahaan pakai どこの."),
                a("Pertanyaan", "Bagaimana menanyakan sekolah seseorang?", "がっこうは どこですか。 atau lebih sopan どちら."),
                a("Pertanyaan", "Bagaimana menanyakan negara asal?", "おくには どちらですか。"),
                a("Pertanyaan", "Apa beda いくら dan いくつ?", "いくら harga. いくつ jumlah benda atau umur (dengan お)."),
                a("Partikel", "Apa fungsi を pada これを ください?", "Menandai benda yang diminta."),
                a("Partikel", "Bagaimana membaca を?", "Dibaca o."),
                a("Partikel", "Apa arti にほんの くるま?", "Mobil buatan Jepang."),
                a("Harga", "Bagaimana membaca 1.500 yen?", "せんごひゃくえん。"),
                a("Harga", "Kenapa 10.000 dibaca いちまん?", "Satuan まん selalu disertai angkanya, termasuk satu."),
                a("Harga", "Bagaimana membaca 4.000?", "よんせん。"),
                a("Harga", "Bagaimana membaca 700 dan 900?", "ななひゃく dan きゅうひゃく."),
                a("Harga", "Bagaimana membaca 25.000?", "にまんごせん。"),
                a("Lantai", "Bagaimana membaca lantai 2, 4, dan 5?", "にかい, よんかい, ごかい."),
                a("Lantai", "Kenapa lantai 3 dibaca さんがい?", "Bunyi か berubah menjadi が setelah さん."),
                a("Ungkapan", "Kapan memakai すみません?", "Untuk meminta maaf atau memanggil orang."),
                a("Ungkapan", "Apakah pembeli membalas いらっしゃいませ?", "Tidak perlu. Cukup mengangguk atau langsung bertanya."),
                a("Ungkapan", "Apa beda みせて ください dan ください?", "みせて ください minta diperlihatkan, ください meminta atau membeli."),
                a("Ungkapan", "Kapan memakai じゃ?", "Saat menyimpulkan keputusan: kalau begitu."),
                a("Ungkapan", "Apa arti お pada おくに?", "Penghormatan. Untuk negara sendiri pakai くに.")
        );
    }

    private void add(List<QuizItem> quiz, String[][] rows, String note) {
        for (String[] r : rows) {
            quiz.add(q(r[0], r[1], r[2], r[3], r[4], note));
        }
    }

    private Sentence s(String japanese, String meaning) {
        return new Sentence(japanese, meaning);
    }

    private GrammarPoint g(String pattern, String explanation, Sentence... examples) {
        return new GrammarPoint(pattern, explanation, List.of(examples));
    }

    private Question a(String category, String question, String answer) {
        return new Question(category, question, answer);
    }

    private QuizItem q(String prompt, String japanese, String correct,
                       String wrong1, String wrong2, String explanation) {
        return new QuizItem(prompt, japanese, correct, wrong1, wrong2, explanation);
    }
}