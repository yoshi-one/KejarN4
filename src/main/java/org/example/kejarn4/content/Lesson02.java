package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.ArrayList;
import java.util.List;

/** Seluruh isi Bab 2. */
public class Lesson02 implements LessonContent {

    // 0-27 dipakai juga untuk latihan kosakata
    private static final String[][] WORDS = {
            {"ほん", "buku"}, {"じしょ", "kamus"}, {"ざっし", "majalah"}, {"しんぶん", "koran"},
            {"ノート", "buku tulis"}, {"てちょう", "buku agenda"}, {"めいし", "kartu nama"},
            {"カード", "kartu"}, {"えんぴつ", "pensil"}, {"ボールペン", "bolpoin"},
            {"シャープペンシル", "pensil mekanik"}, {"かぎ", "kunci"}, {"とけい", "jam"},
            {"かさ", "payung"}, {"かばん", "tas"}, {"テレビ", "televisi"}, {"ラジオ", "radio"},
            {"カメラ", "kamera"}, {"コンピューター", "komputer"}, {"くるま", "mobil"},
            {"つくえ", "meja"}, {"いす", "kursi"}, {"チョコレート", "cokelat"},
            {"コーヒー", "kopi"}, {"おみやげ", "oleh-oleh"}, {"えいご", "bahasa Inggris"},
            {"にほんご", "bahasa Jepang"}, {"なん", "apa"}
    };

    @Override
    public List<Sentence> vocabulary() {
        List<Sentence> list = new ArrayList<>(List.of(
                s("これ", "ini (benda dekat pembicara)"),
                s("それ", "itu (benda dekat lawan bicara)"),
                s("あれ", "itu (benda jauh dari keduanya)"),
                s("この ～", "~ ini"), s("その ～", "~ itu (dekat lawan bicara)"),
                s("あの ～", "~ itu (jauh dari keduanya)")));
        for (String[] word : WORDS) {
            list.add(s(word[0], word[1]));
        }
        list.addAll(List.of(
                s("CD", "CD"), s("～ご（語）", "bahasa ..."), s("そう", "begitu"),
                s("あのう", "anu... (saat ragu memulai)"), s("えっ", "eh? (terkejut)"),
                s("あ", "oh (baru sadar)"), s("どうぞ", "silakan"),
                s("どうも ありがとう ございます", "terima kasih banyak"),
                s("そうですか", "oh, begitu"), s("ちがいます", "bukan, salah"),
                s("これから おせわに なります", "mulai sekarang mohon bimbingannya"),
                s("こちらこそ よろしく おねがいします", "sama-sama, mohon bantuannya")));
        return list;
    }

    @Override
    public List<GrammarPoint> grammarPoints() {
        return List.of(
                g("1. これ／それ／あれ",
                        "ARTI\n"
                                + "• これ = ini, benda dekat pembicara.\n"
                                + "• それ = itu, benda dekat lawan bicara.\n"
                                + "• あれ = itu, benda jauh dari keduanya.\n\n"
                                + "CARA PAKAI\n"
                                + "Berdiri sendiri sebagai kata benda: これは N です。\n\n"
                                + "TANYA JAWAB\n"
                                + "Jika ditanya dengan それ, benda itu dekat Anda, jadi jawab dengan これ. "
                                + "Jika keduanya dekat benda itu, sama-sama memakai これ.",
                        s("これは じしょです。", "Ini kamus."),
                        s("それは なんですか。 …これは カメラです。", "Itu apa? …Ini kamera."),
                        s("あれは くるまです。", "Itu mobil. (jauh)")),
                g("2. この／その／あの ＋ N",
                        "ARTI\n"
                                + "N ini, N itu. Jaraknya sama dengan これ, それ, あれ.\n\n"
                                + "BEDANYA\n"
                                + "この harus diikuti kata benda. これ tidak boleh.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "• これ ほん salah, yang benar この ほん.\n"
                                + "• このは salah, karena tidak ada kata bendanya.",
                        s("この ほんは わたしのです。", "Buku ini punya saya."),
                        s("その かばんは だれのですか。", "Tas itu punya siapa?"),
                        s("あの ひとは だれですか。", "Siapa orang itu?")),
                g("3. そうです／ちがいます",
                        "DIPAKAI KAPAN\n"
                                + "Menjawab pertanyaan ya atau tidak yang berakhiran kata benda.\n\n"
                                + "JAWABAN\n"
                                + "• Benar: はい、そうです。\n"
                                + "• Salah: いいえ、ちがいます。\n"
                                + "• Atau sebutkan yang benar: いいえ、ノートです。\n\n"
                                + "CATATAN\n"
                                + "そうです tidak dipakai untuk menjawab pertanyaan kata sifat atau kata kerja.",
                        s("それは じしょですか。 …はい、そうです。", "Apakah itu kamus? …Ya, betul."),
                        s("それは ボールペンですか。 …いいえ、ちがいます。", "Apakah itu bolpoin? …Bukan.")),
                g("4. S1 か、S2 か (pilihan)",
                        "ARTI\n"
                                + "Apakah S1 atau S2?\n\n"
                                + "CARA PAKAI\n"
                                + "Ucapkan dua kalimat tanya berurutan.\n\n"
                                + "CARA MENJAWAB\n"
                                + "Langsung sebut pilihannya. Tanpa はい atau いいえ.",
                        s("これは ほんですか、ノートですか。 …ノートです。",
                                "Ini buku atau buku tulis? …Buku tulis."),
                        s("あれは テレビですか、コンピューターですか。 …テレビです。",
                                "Itu televisi atau komputer? …Televisi.")),
                g("5. N1 の N2 (isi dan pemilik)",
                        "DUA ARTI\n"
                                + "A. Isi atau jenis: くるまの ざっし = majalah tentang mobil.\n"
                                + "B. Pemilik: わたしの かぎ = kunci saya.\n\n"
                                + "PERTANYAANNYA\n"
                                + "• Isi atau jenis: なんの\n"
                                + "• Pemilik: だれの",
                        s("これは なんの ざっしですか。 …カメラの ざっしです。",
                                "Ini majalah apa? …Majalah kamera."),
                        s("それは だれの かぎですか。 …わたしの かぎです。",
                                "Itu kunci siapa? …Kunci saya.")),
                g("6. の sebagai pengganti benda",
                        "FUNGSI\n"
                                + "Jika bendanya sudah jelas, tidak perlu diulang: pemilik + の.\n\n"
                                + "PERUBAHAN\n"
                                + "わたしの かさです menjadi わたしのです.\n\n"
                                + "BATASAN\n"
                                + "Hanya untuk benda, tidak untuk orang.",
                        s("この かさは サリさんのです。", "Payung ini punya Sari."),
                        s("それは わたしのじゃ ありません。", "Itu bukan punya saya.")),
                g("7. お～",
                        "FUNGSI\n"
                                + "Ditambahkan di depan kata benda agar ucapan terdengar sopan dan halus.\n\n"
                                + "CONTOH\n"
                                + "みやげ menjadi おみやげ.\n\n"
                                + "CATATAN\n"
                                + "Tidak semua kata bisa diberi お, jadi hafalkan per kata.",
                        s("おみやげです。どうぞ。", "Ini oleh-oleh. Silakan.")),
                g("8. そうですか",
                        "ARTI\n"
                                + "Oh, begitu.\n\n"
                                + "CARA PAKAI\n"
                                + "Menanggapi informasi yang baru diketahui. Intonasinya turun.\n\n"
                                + "BEDAKAN\n"
                                + "• そうです = betul (membenarkan).\n"
                                + "• そうですか = oh, begitu (menerima informasi).",
                        s("この かさは アリさんのです。 …そうですか。",
                                "Payung ini punya Ali. …Oh, begitu."))
        );
    }

    @Override
    public List<Sentence> conversation() {
        return List.of(
                s("サリ：あのう、この かさは ブディさんのですか。", "Anu, apakah payung ini punya Budi?"),
                s("ブディ：いいえ、ちがいます。わたしのじゃ ありません。", "Bukan. Itu bukan punya saya."),
                s("サリ：じゃ、だれのですか。", "Lalu, punya siapa?"),
                s("ブディ：たなかさんのです。", "Punya Tanaka."),
                s("サリ：そうですか。ありがとう ございます。", "Oh, begitu. Terima kasih."));
    }

    @Override
    public List<QuizItem> quiz() {
        List<QuizItem> quiz = new ArrayList<>();
        // Kosakata: 28 soal + 12 soal arah sebaliknya
        for (int i = 0; i < WORDS.length; i++) {
            String[] word = WORDS[i];
            String[] a = WORDS[(i + 5) % WORDS.length];
            String[] b = WORDS[(i + 11) % WORDS.length];
            String note = word[0] + " berarti " + word[1] + ".";
            quiz.add(q("Apa artinya?", word[0], word[1], a[1], b[1], note));
            if (i < 12) {
                quiz.add(q("Bahasa Jepang untuk \"" + word[1] + "\"?", "",
                        word[0], a[0], b[0], note));
            }
        }
        // これ / それ / あれ: 8 soal
        String near = "Benda di dekat Anda sendiri:";
        String other = "Benda di dekat lawan bicara:";
        String far = "Benda jauh dari Anda dan lawan bicara:";
        add(quiz, new String[][]{
                {near, "___ は ほんです。", "これ", "それ", "あれ"},
                {other, "___ は ほんです。", "それ", "これ", "あれ"},
                {far, "___ は ほんです。", "あれ", "これ", "それ"},
                {near, "___ は とけいです。", "これ", "あれ", "それ"},
                {other, "___ は かぎですか。", "それ", "あれ", "これ"},
                {far, "___ は くるまです。", "あれ", "それ", "これ"},
                {"Lawan bicara bertanya これは なんですか (bendanya di dekat dia). Jawab:", "",
                        "それは じしょです。", "これは じしょです。", "あれは じしょです。"},
                {"Lawan bicara bertanya それは なんですか (bendanya di dekat Anda). Jawab:", "",
                        "これは カメラです。", "それは カメラです。", "あれは カメラです。"}
        }, "これ dekat pembicara, それ dekat lawan bicara, あれ jauh.");
        // この / その / あの: 8 soal
        add(quiz, new String[][]{
                {near, "___ かばんは わたしのです。", "この", "これ", "その"},
                {other, "___ かばんは だれのですか。", "その", "それ", "この"},
                {far, "___ ひとは だれですか。", "あの", "あれ", "この"},
                {near, "___ は いすです。", "これ", "この", "その"},
                {other, "___ は つくえですか。", "それ", "その", "この"},
                {far, "___ は テレビです。", "あれ", "あの", "これ"},
                {near, "___ カードは なんですか。", "この", "これ", "あの"},
                {far, "___ くるまは サリさんのです。", "あの", "あれ", "その"}
        }, "この, その, あの diikuti kata benda. これ, それ, あれ berdiri sendiri.");
        // Partikel: 10 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "これは くるま ___ ざっしです。", "の", "は", "か"},
                {"Isi bagian kosong.", "それは わたし ___ かさです。", "の", "か", "も"},
                {"Isi bagian kosong.", "あれは だれ ___ かばんですか。", "の", "は", "も"},
                {"Isi bagian kosong.", "これ ___ てちょうです。", "は", "の", "か"},
                {"Isi bagian kosong.", "それは なんです ___ 。", "か", "の", "は"},
                {"Isi bagian kosong.", "これは にほんご ___ じしょです。", "の", "も", "か"},
                {"Isi bagian kosong.", "これは ほんです。それ ___ ほんです。", "も", "の", "か"},
                {"Isi bagian kosong.", "この とけい ___ わたしのです。", "は", "か", "の"},
                {"Isi bagian kosong.", "その かぎは サリさん ___ です。", "の", "は", "も"},
                {"Isi bagian kosong.", "あれは コンピューター ___ ほんです。", "の", "は", "か"}
        }, "の menghubungkan atau menyatakan milik, は topik, か tanya, も juga.");
        // Menjawab: 8 soal
        add(quiz, new String[][]{
                {"Itu memang kamus:", "それは じしょですか。", "はい、そうです。", "いいえ、そうです。", "はい、ちがいます。"},
                {"Itu bukan bolpoin:", "それは ボールペンですか。", "いいえ、ちがいます。", "はい、ちがいます。", "いいえ、そうです。"},
                {"Itu pensil mekanik:", "それは えんぴつですか。", "いいえ、シャープペンシルです。", "はい、シャープペンシルです。", "はい、そうです。"},
                {"Payung itu punya Anda:", "この かさは あなたのですか。", "はい、わたしのです。", "いいえ、わたしのです。", "はい、ちがいます。"},
                {"Payung itu bukan punya Anda:", "その かさは あなたのですか。", "いいえ、わたしのじゃ ありません。", "はい、わたしのじゃ ありません。", "いいえ、わたしのです。"},
                {"Jawaban yang tepat:", "これは なんですか。", "めいしです。", "はい、そうです。", "サリさんです。"},
                {"Jawaban yang tepat:", "それは だれの ノートですか。", "アリさんのです。", "えいごのです。", "はい、ノートです。"},
                {"Jawaban yang tepat:", "それは なんの ざっしですか。", "カメラの ざっしです。", "わたしのです。", "はい、そうです。"}
        }, "Perhatikan apakah yang ditanya benda, pemilik, isi, atau ya dan tidak.");
        // Pilihan: 4 soal
        add(quiz, new String[][]{
                {"Jawaban yang tepat:", "これは ほんですか、ノートですか。", "ノートです。", "はい、ノートです。", "いいえ、ノートです。"},
                {"Jawaban yang tepat:", "それは コーヒーですか、チョコレートですか。", "チョコレートです。", "はい、そうです。", "いいえ、ちがいます。"},
                {"Jawaban yang tepat:", "あれは テレビですか、コンピューターですか。", "テレビです。", "はい、テレビです。", "そうですか。"},
                {"\"Ini kartu atau kartu nama?\"", "", "これは カードですか、めいしですか。",
                        "これは カードの めいしですか。", "これは カードも めいしですか。"}
        }, "Pertanyaan pilihan dijawab langsung, tanpa はい atau いいえ.");
        // Kalimat: 8 soal
        add(quiz, new String[][]{
                {"\"Ini buku saya.\"", "", "これは わたしの ほんです。", "これは ほんの わたしです。", "この わたしは ほんです。"},
                {"\"Buku ini punya saya.\"", "", "この ほんは わたしのです。", "これは わたしの ほんですか。", "この ほんの わたしです。"},
                {"\"Itu kamus bahasa Inggris.\"", "", "それは えいごの じしょです。", "それは じしょの えいごです。", "その えいごは じしょです。"},
                {"\"Itu tas siapa?\"", "", "あれは だれの かばんですか。", "あれは なんの かばんですか。", "あれは かばんの だれですか。"},
                {"\"Ini majalah apa?\" (menanyakan isinya)", "", "これは なんの ざっしですか。", "これは だれの ざっしですか。", "これは なんですか、ざっしですか。"},
                {"\"Kursi itu bukan punya Sari.\"", "", "その いすは サリさんのじゃ ありません。", "その いすは サリさんのです。", "その いすは サリさんじゃ ありません。"},
                {"\"Mobil itu punya Tanaka.\"", "", "あの くるまは たなかさんのです。", "あの くるまは たなかさんです。", "あれ くるまは たなかさんのです。"},
                {"\"Meja ini juga punya saya.\"", "", "この つくえも わたしのです。", "この つくえは わたしもです。", "これ つくえも わたしのです。"}
        }, "Urutannya: pemilik atau penjelas + の + benda.");
        // Ungkapan: 4 soal
        add(quiz, new String[][]{
                {"Diucapkan saat menyerahkan sesuatu:", "", "どうぞ。", "どうも。", "ちがいます。"},
                {"Menanggapi informasi baru:", "", "そうですか。", "そうです。", "どうぞ。"},
                {"Memulai pembicaraan dengan ragu:", "", "あのう", "そう", "どうぞ"},
                {"Salam kepada tetangga atau rekan baru:", "", "これから おせわに なります。", "そうですか。", "ちがいます。"}
        }, "Pilih ungkapan sesuai situasinya.");
        // Tambahan: 15 soal
        add(quiz, new String[][]{
                {"Bentuk lebih halus dari みやげ (oleh-oleh):", "", "おみやげ", "ごみやげ", "みやげお"},
                {"Apa fungsi お pada kata ini?", "おみやげ", "membuat ucapan lebih halus", "membuat pertanyaan", "menyatakan milik"}
        }, "お di depan kata benda membuat ucapan lebih sopan.");
        add(quiz, new String[][]{
                {"Apa arti akhiran ini?", "～ご", "bahasa", "orang", "umur"},
                {"\"Kamus bahasa Jepang\":", "", "にほんごの じしょ", "にほんじんの じしょ", "じしょの にほんご"}
        }, "ご berarti bahasa, じん berarti orang.");
        add(quiz, new String[][]{
                {"Jawaban yang tepat:", "これは CDですか、ラジオですか。", "CDです。", "はい、CDです。", "はい、そうです。"}
        }, "Pertanyaan pilihan dijawab langsung dengan pilihannya.");
        add(quiz, new String[][]{
                {"Apa artinya?", "そう", "begitu", "bukan", "silakan"}
        }, "そう berarti begitu, seperti pada そうです.");
        add(quiz, new String[][]{
                {"Diucapkan saat terkejut mendengar sesuatu:", "", "えっ", "どうぞ", "そう"},
                {"Apa artinya?", "えっ", "eh? (terkejut)", "silakan", "terima kasih"}
        }, "えっ menunjukkan rasa terkejut.");
        add(quiz, new String[][]{
                {"Diucapkan saat tiba-tiba menyadari sesuatu:", "", "あ", "どうも", "そう"}
        }, "あ diucapkan saat baru sadar.");
        add(quiz, new String[][]{
                {"Ucapan terima kasih yang paling sopan:", "", "どうも ありがとう ございます。", "どうも。", "どうぞ。"},
                {"Menerima oleh-oleh, Anda berkata:", "おみやげです。どうぞ。", "どうも ありがとう ございます。", "ちがいます。", "こちらこそ。"}
        }, "どうも ありがとう ございます dipakai untuk berterima kasih dengan sopan.");
        add(quiz, new String[][]{
                {"Membalas salam ini:", "どうぞ よろしく おねがいします。", "こちらこそ よろしく おねがいします。", "そうですか。", "ちがいます。"},
                {"Apa artinya?", "こちらこそ", "saya juga (membalas salam)", "yang ini saja", "silakan masuk"}
        }, "こちらこそ dipakai untuk membalas salam.");
        add(quiz, new String[][]{
                {"Teman memberi tahu bahwa payung itu milik Ali. Tanggapan Anda:", "それは アリさんの かさです。", "そうですか。", "どうぞ。", "これから おせわに なります。"},
                {"Mempersilakan tamu minum kopi:", "", "コーヒーです。どうぞ。", "コーヒーです。どうも。", "コーヒーですか。そうです。"}
        }, "そうですか menerima informasi, どうぞ mempersilakan.");
        return quiz;
    }

    @Override
    public List<Question> questions() {
        return List.of(
                a("Kata tunjuk", "Apa beda これ, それ, dan あれ?", "これ dekat pembicara, それ dekat lawan bicara, あれ jauh dari keduanya."),
                a("Kata tunjuk", "Apa beda これ dan この?", "これ berdiri sendiri. この harus diikuti kata benda: この ほん."),
                a("Kata tunjuk", "Bolehkah mengatakan これ ほん?", "Tidak. Yang benar この ほん."),
                a("Kata tunjuk", "Apakah これ bisa untuk orang?", "Hindari menunjuk orang dengan これ. Pakai この ひと atau こちら."),
                a("Kata tunjuk", "Jika ditanya これは, apakah dijawab これ?", "Tergantung posisi. Benda dekat penanya menjadi それ bagi penjawab."),
                a("Kata tunjuk", "Bagaimana jika keduanya berdiri di dekat benda itu?", "Keduanya bisa memakai これ."),
                a("Kata tunjuk", "Kapan memakai あの ひと?", "Untuk orang yang jauh dari pembicara dan lawan bicara."),
                a("Partikel", "Apa saja fungsi の di bab ini?", "Menjelaskan isi, menyatakan milik, dan menggantikan benda."),
                a("Partikel", "Apa arti くるまの ざっし?", "Majalah tentang mobil."),
                a("Partikel", "Apa arti わたしのです?", "Punya saya."),
                a("Partikel", "Kapan benda boleh dihilangkan setelah の?", "Jika sudah jelas dari pembicaraan."),
                a("Partikel", "Bisakah の menggantikan orang?", "Tidak. Ulangi kata untuk orangnya, misalnya IMCの しゃいんです。"),
                a("Partikel", "Apa beda なんの dan だれの?", "なんの menanyakan jenis atau isi, だれの menanyakan pemilik."),
                a("Jawaban", "Kapan memakai そうです?", "Saat membenarkan pertanyaan berakhiran kata benda."),
                a("Jawaban", "Bagaimana mengatakan bukan?", "いいえ、ちがいます。 atau sebutkan jawaban yang benar."),
                a("Jawaban", "Apa beda そうです dan そうですか?", "そうです berarti betul. そうですか berarti oh, begitu."),
                a("Jawaban", "Bagaimana intonasi そうですか?", "Nada turun, karena bukan benar-benar bertanya."),
                a("Jawaban", "Bagaimana menjawab pertanyaan pilihan?", "Langsung sebut pilihannya, tanpa はい atau いいえ."),
                a("Kalimat", "Bagaimana bertanya benda apa ini?", "これは なんですか。"),
                a("Kalimat", "Kenapa なに dibaca なん di sini?", "Di depan です dan の, 何 biasanya dibaca なん."),
                a("Kalimat", "Bagaimana membuat kalimat negatif?", "Sama seperti Bab 1: これは ほんじゃ ありません。"),
                a("Kosakata", "Apa beda ノート dan てちょう?", "ノート untuk mencatat pelajaran, てちょう buku agenda kecil."),
                a("Kosakata", "Apa beda えんぴつ dan シャープペンシル?", "えんぴつ pensil kayu, シャープペンシル pensil mekanik."),
                a("Kosakata", "Apa beda ほん dan ざっし?", "ほん buku, ざっし majalah."),
                a("Kosakata", "Bagaimana menyebut nama bahasa?", "Nama negara + ご, misalnya にほんご. Bahasa Inggris khusus: えいご."),
                a("Kosakata", "Mengapa sebagian kata ditulis katakana?", "Katakana dipakai untuk kata serapan, misalnya テレビ dan カメラ."),
                a("Ungkapan", "Kapan memakai どうぞ?", "Saat mempersilakan atau menawarkan sesuatu."),
                a("Ungkapan", "Apa beda どうも dan ありがとう ございます?", "どうも lebih singkat. Gabungannya terdengar paling sopan."),
                a("Ungkapan", "Apa fungsi あのう?", "Membuka pembicaraan dengan halus."),
                a("Ungkapan", "Apa arti おせわに なります?", "Ungkapan bahwa kita akan merepotkan atau memerlukan bantuan orang itu."),
                a("Ungkapan", "Apa fungsi お pada おみやげ?", "Membuat ucapan lebih halus.")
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