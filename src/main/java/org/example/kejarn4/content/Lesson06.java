package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.ArrayList;
import java.util.List;

/** Seluruh isi Bab 6. */
public class Lesson06 implements LessonContent {

    // Satu baris = satu kelompok. Pengecoh soal diambil dari kelompok yang sama.
    private static final String[][][] GROUPS = {
            { // kata kerja
                    {"たべます", "makan"}, {"のみます", "minum"}, {"すいます", "mengisap (rokok)"},
                    {"みます", "melihat, menonton"}, {"ききます", "mendengar"}, {"よみます", "membaca"},
                    {"かきます", "menulis"}, {"かいます", "membeli"}, {"とります", "mengambil (foto)"},
                    {"します", "melakukan"}, {"あいます", "bertemu"}},
            { // makanan
                    {"ごはん", "nasi, makanan"}, {"あさごはん", "sarapan"}, {"ひるごはん", "makan siang"},
                    {"ばんごはん", "makan malam"}, {"パン", "roti"}, {"たまご", "telur"}, {"にく", "daging"},
                    {"さかな", "ikan"}, {"やさい", "sayur"}, {"くだもの", "buah-buahan"}},
            { // minuman dan rokok
                    {"みず", "air"}, {"おちゃ", "teh Jepang"}, {"こうちゃ", "teh hitam"},
                    {"ぎゅうにゅう", "susu sapi"}, {"ミルク", "susu"}, {"ジュース", "jus"}, {"ビール", "bir"},
                    {"おさけ", "minuman keras"}, {"たばこ", "rokok"}},
            { // benda dan tempat
                    {"てがみ", "surat"}, {"レポート", "laporan"}, {"しゃしん", "foto"}, {"ビデオ", "video"},
                    {"みせ", "toko"}, {"にわ", "halaman rumah"}, {"メキシコ", "Meksiko"}},
            { // kegiatan
                    {"しゅくだい", "pekerjaan rumah (PR)"}, {"テニス", "tenis"}, {"サッカー", "sepak bola"},
                    {"おはなみ", "menikmati bunga sakura"}},
            { // keterangan dan ungkapan
                    {"なに", "apa"}, {"いっしょに", "bersama-sama"}, {"ちょっと", "sebentar, sedikit"},
                    {"いつも", "selalu"}, {"ときどき", "kadang-kadang"}, {"それから", "setelah itu"},
                    {"ええ", "ya"}, {"いいですね", "bagus, ya"}, {"わかりました", "baik, saya mengerti"},
                    {"なんですか", "ada apa?"}, {"じゃ、また", "sampai jumpa"}}
    };

    @Override
    public List<Sentence> vocabulary() {
        List<Sentence> list = new ArrayList<>();
        for (String[][] group : GROUPS) {
            for (String[] word : group) {
                list.add(s(word[0], word[1]));
            }
        }
        return list;
    }

    @Override
    public List<GrammarPoint> grammarPoints() {
        return List.of(
                g("1. N を ＋ kata kerja",
                        "ARTI\n"
                                + "を menandai objek, yaitu benda yang dikenai kegiatan.\n\n"
                                + "RUMUS\n"
                                + "N (objek) を kata kerja ます。\n\n"
                                + "BACAAN\n"
                                + "を dibaca \"o\" dan hanya dipakai sebagai partikel.\n\n"
                                + "PERBANDINGAN\n"
                                + "へ tujuan, で cara atau tempat kegiatan, を objek.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "あいます memakai に, bukan を: ともだちに あいます。",
                        s("パンを たべます。", "Saya makan roti."),
                        s("てがみを かきました。", "Saya sudah menulis surat."),
                        s("たばこを すいません。", "Saya tidak merokok."),
                        s("えきで ともだちに あいます。", "Saya bertemu teman di stasiun.")),
                g("2. N を します",
                        "ARTI\n"
                                + "Melakukan N. します bisa dipasangkan dengan banyak kata benda.\n\n"
                                + "OLAHRAGA\n"
                                + "テニスを します, サッカーを します.\n\n"
                                + "KEGIATAN\n"
                                + "しゅくだいを します (mengerjakan PR), かいぎを します (mengadakan rapat).\n\n"
                                + "PERBANDINGAN DENGAN BAB 4\n"
                                + "べんきょうします adalah satu kata kerja. しゅくだいを します memakai を.",
                        s("にちようびに テニスを します。", "Hari Minggu saya bermain tenis."),
                        s("ばん しゅくだいを します。", "Malam saya mengerjakan PR.")),
                g("3. なにを しますか",
                        "ARTI\n"
                                + "Melakukan apa?\n\n"
                                + "CARA PAKAI\n"
                                + "Menanyakan kegiatan. Jawabannya boleh memakai kata kerja apa saja, "
                                + "tidak harus します.\n\n"
                                + "URUTAN\n"
                                + "Waktu + なにを + しますか。\n\n"
                                + "SETELAH ITU\n"
                                + "それから menyambung kegiatan berikutnya.",
                        s("どようび なにを しましたか。 …にほんごを べんきょうしました。それから えいがを みました。",
                                "Sabtu melakukan apa? …Belajar bahasa Jepang. Setelah itu menonton film.")),
                g("4. なん dan なに",
                        "ARTI\n"
                                + "Keduanya berarti apa. Tulisannya sama (何), bacaannya berbeda.\n\n"
                                + "DIBACA なん\n"
                                + "• Sebelum bunyi baris た, だ, dan な: なんですか, なんの.\n"
                                + "• Sebelum kata bantu bilangan: なんさい, なんじ.\n\n"
                                + "DIBACA なに\n"
                                + "Selain itu: なにを, なにが.\n\n"
                                + "CATATAN\n"
                                + "なんで bisa berarti naik apa atau kenapa. なにで jelas menanyakan cara.",
                        s("それは なんですか。", "Itu apa?"),
                        s("なにを かいますか。", "Mau membeli apa?"),
                        s("なにで とうきょうへ いきますか。", "Naik apa ke Tokyo?")),
                g("5. N (tempat) で ＋ kata kerja",
                        "ARTI\n"
                                + "で menunjukkan tempat berlangsungnya kegiatan: di.\n\n"
                                + "PERBANDINGAN\n"
                                + "• で pada Bab 5: cara atau kendaraan (でんしゃで).\n"
                                + "• で di sini: tempat kegiatan (えきで).\n"
                                + "• へ: tujuan perpindahan.\n\n"
                                + "TANYA\n"
                                + "どこで しますか。\n\n"
                                + "KESALAHAN UMUM\n"
                                + "みせへ パンを かいます salah. Pakai で.",
                        s("えきで しんぶんを かいます。", "Saya membeli koran di stasiun."),
                        s("どこで その かばんを かいましたか。 …メキシコで かいました。",
                                "Di mana membeli tas itu? …Di Meksiko.")),
                g("6. ～ませんか (mengajak)",
                        "ARTI\n"
                                + "Maukah ...? Bagaimana kalau ...?\n\n"
                                + "RUMUS\n"
                                + "Ganti ます dengan ませんか. Sering dengan いっしょに.\n\n"
                                + "JAWABAN\n"
                                + "Setuju: ええ、いいですね。\n"
                                + "Menolak halus: すみません、ちょっと…\n\n"
                                + "CATATAN\n"
                                + "Bentuknya negatif, tetapi maksudnya ajakan yang sopan.",
                        s("いっしょに おちゃを のみませんか。 …ええ、いいですね。",
                                "Mau minum teh bersama? …Ya, boleh.")),
                g("7. ～ましょう (ayo)",
                        "ARTI\n"
                                + "Ayo, mari.\n\n"
                                + "DIPAKAI UNTUK\n"
                                + "Mengusulkan dengan tegas atau menyambut ajakan.\n\n"
                                + "PERBANDINGAN\n"
                                + "• ませんか: menanyakan keinginan lawan bicara, lebih hati-hati.\n"
                                + "• ましょう: mengajak langsung.\n\n"
                                + "CONTOH ALUR\n"
                                + "Ajakan ませんか, lalu dijawab ましょう.",
                        s("ちょっと やすみましょう。", "Ayo istirahat sebentar."),
                        s("ひるごはんを たべませんか。 …ええ、たべましょう。",
                                "Mau makan siang? …Ya, ayo makan.")),
                g("8. ～か (menanggapi informasi)",
                        "ARTI\n"
                                + "Oh, ... ya.\n\n"
                                + "CARA PAKAI\n"
                                + "Mengulang informasi baru ditambah か untuk menunjukkan sudah menerimanya. "
                                + "Intonasi turun.\n\n"
                                + "PERBANDINGAN\n"
                                + "Sama fungsinya dengan そうですか pada Bab 2. Bukan pertanyaan.",
                        s("にちようび きょうとへ いきました。 …きょうとですか。いいですね。",
                                "Minggu saya ke Kyoto. …Oh, Kyoto. Asyik, ya."))
        );
    }

    @Override
    public List<Sentence> conversation() {
        return List.of(
                s("サリ：どようび なにを しましたか。", "Hari Sabtu melakukan apa?"),
                s("たなか：ともだちに あいました。それから えいがを みました。",
                        "Bertemu teman. Setelah itu menonton film."),
                s("サリ：えいがですか。いいですね。", "Oh, film. Asyik, ya."),
                s("たなか：あした いっしょに テニスを しませんか。", "Besok mau main tenis bersama?"),
                s("サリ：ええ、しましょう。どこで しますか。", "Ya, ayo. Main di mana?"),
                s("たなか：おおさかじょうの にわで しましょう。", "Di taman Istana Osaka."),
                s("サリ：わかりました。じゃ、また あした。", "Baik. Sampai besok."));
    }

    @Override
    public List<QuizItem> quiz() {
        List<QuizItem> quiz = new ArrayList<>();
        // Kosakata: setiap kata diuji, pengecoh dari kelompok yang sama
        for (String[][] group : GROUPS) {
            for (int i = 0; i < group.length; i++) {
                quiz.add(q("Apa artinya?", group[i][0], group[i][1],
                        group[(i + 1) % group.length][1], group[(i + 2) % group.length][1],
                        group[i][0] + " berarti " + group[i][1] + "."));
            }
        }
        // を dan pasangan kata kerja: 14 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "ジュース ___ のみます。", "を", "で", "へ"},
                {"Isi bagian kosong.", "ともだち ___ あいます。", "に", "を", "で"},
                {"Lengkapi:", "ほんを ___ 。", "よみます", "のみます", "すいます"},
                {"Lengkapi:", "てがみを ___ 。", "かきます", "ききます", "たべます"},
                {"Lengkapi:", "しゃしんを ___ 。", "とります", "のみます", "あいます"},
                {"Lengkapi:", "たばこを ___ 。", "すいます", "よみます", "かきます"},
                {"Lengkapi:", "ラジオを ___ 。", "ききます", "よみます", "のみます"},
                {"Lengkapi:", "テレビを ___ 。", "みます", "かきます", "あいます"},
                {"Lengkapi:", "サッカーを ___ 。", "します", "のみます", "あいます"},
                {"Lengkapi:", "しゅくだいを ___ 。", "します", "のみます", "すいます"},
                {"\"Saya membeli ikan.\"", "", "さかなを かいます。", "さかなで かいます。", "さかなへ かいます。"},
                {"\"Tadi pagi saya tidak makan apa pun.\"", "", "けさ なにも たべませんでした。", "けさ なにを たべませんでした。", "けさ なにも たべました。"},
                {"Partikel を dibaca:", "", "o", "wo-wo", "e"},
                {"Bentuk lampau:", "かいます", "かいました", "かいません", "かいませんでした"}
        }, "を menandai objek. あいます memakai に.");
        // Tanya apa, なん / なに, tempat で: 20 soal
        add(quiz, new String[][]{
                {"Menanyakan kegiatan besok:", "", "あした なにを しますか。", "あした なんで しますか。", "あした なにへ しますか。"},
                {"Jawaban yang tepat:", "きのう なにを しましたか。", "テニスを しました。", "テニスです。", "はい、しました。"},
                {"Menyambung dua kegiatan:", "えいがを みました。___ パンを かいました。", "それから", "いっしょに", "ときどき"},
                {"Pilih bacaan:", "___ ですか。(apa?)", "なん", "なに", "なの"},
                {"Pilih bacaan:", "___ を かいますか。", "なに", "なん", "なの"},
                {"Pilih bacaan:", "___ の ほんですか。", "なん", "なに", "どこへ"},
                {"Pilih bacaan:", "___ さいですか。", "なん", "なに", "どれ"},
                {"Jelas menanyakan kendaraan:", "", "なにで いきますか。", "なにを いきますか。", "なにが いきますか。"},
                {"Isi bagian kosong.", "みせ ___ パンを かいます。", "で", "へ", "を"},
                {"Isi bagian kosong.", "にわ ___ しゃしんを とります。", "で", "を", "へ"},
                {"Isi bagian kosong.", "うち ___ かえります。", "へ", "を", "で"},
                {"Isi bagian kosong.", "うち ___ レポートを かきます。", "で", "へ", "に"},
                {"\"Saya membeli koran di stasiun.\"", "", "えきで しんぶんを かいます。", "えきへ しんぶんを かいます。", "えきを しんぶんで かいます。"},
                {"Menanyakan tempat membeli:", "", "どこで かいましたか。", "どこへ かいましたか。", "どこを かいましたか。"},
                {"Jawaban yang tepat:", "どこで ひるごはんを たべますか。", "しょくどうで たべます。", "パンを たべます。", "じゅうにじに たべます。"},
                {"Arti で pada バスで:", "", "cara atau kendaraan", "tempat kegiatan", "objek"},
                {"Arti で pada にわで:", "", "tempat kegiatan", "tujuan", "objek"},
                {"Frekuensi paling sering:", "", "いつも", "ときどき", "ちょっと"},
                {"\"Kadang-kadang saya minum bir.\"", "", "ときどき ビールを のみます。", "いつも ビールを のみます。", "ときどき ビールで のみます。"},
                {"Jawaban yang tepat:", "いつも なにを のみますか。", "おちゃを のみます。", "えきで のみます。", "いいえ、のみません。"}
        }, "なん sebelum た, だ, な dan kata bilangan. Tempat kegiatan memakai で.");
        // Mengajak dan menanggapi: 20 soal
        add(quiz, new String[][]{
                {"Mengajak minum teh dengan hati-hati:", "", "おちゃを のみませんか。", "おちゃを のみましたか。", "おちゃを のみませんでしたか。"},
                {"\"Ayo istirahat.\"", "", "やすみましょう。", "やすみました。", "やすみません。"},
                {"Bentuk ajakan:", "いきます", "いきませんか", "いきましたか", "いきませんでしたか"},
                {"Bentuk ayo:", "たべます", "たべましょう", "たべました", "たべません"},
                {"Bentuk ayo:", "のみます", "のみましょう", "のみません", "のみましたか"},
                {"Bentuk ayo:", "します", "しましょう", "しません", "しました"},
                {"Bentuk ajakan:", "みます", "みませんか", "みましたか", "みませんでした"},
                {"Menerima ajakan:", "いっしょに えいがを みませんか。", "ええ、みましょう。", "いいえ、みました。", "そうですか、みません。"},
                {"Menolak dengan halus:", "サッカーを しませんか。", "すみません、ちょっと…", "いいえ、しませんよ。", "ちがいます。"},
                {"\"Bersama-sama\":", "___ きょうとへ いきませんか。", "いっしょに", "ひとりで", "ときどき"},
                {"Menanggapi informasi baru:", "メキシコで かいました。", "メキシコですか。", "メキシコですよ。", "メキシコでした。"},
                {"か pada \"きょうとですか。いいですね。\" berfungsi:", "", "menerima informasi", "menanyakan pilihan", "mengajak"},
                {"Perbedaan ませんか dan ましょう:", "", "ませんか menanyakan keinginan", "ましょう lebih ragu", "ませんか bentuk lampau"},
                {"Ungkapan tanda mengerti:", "", "わかりました。", "なんですか。", "いいですね。"},
                {"Dipanggil nama, Anda menjawab:", "サリさん。", "はい、なんですか。", "じゃ、また。", "わかりました。"},
                {"Berpisah sampai besok:", "", "じゃ、また あした。", "じゃ、また きのう。", "はじめまして。"},
                {"Memuji usul teman:", "おはなみを しませんか。", "いいですね。", "わかりません。", "ちがいます。"},
                {"\"Mau makan siang bersama?\"", "", "いっしょに ひるごはんを たべませんか。", "いっしょに ひるごはんを たべましたか。", "ひるごはんと たべませんか。"},
                {"\"Ayo bertemu pukul 10 di stasiun.\"", "", "じゅうじに えきで あいましょう。", "じゅうじで えきに あいましょう。", "じゅうじに えきを あいましょう。"},
                {"Jawaban yang tepat:", "ちょっと やすみませんか。", "ええ、やすみましょう。", "ええ、やすみました。", "いいえ、やすみでした。"}
        }, "ませんか mengajak dengan sopan, ましょう berarti ayo.");
        return quiz;
    }

    @Override
    public List<Question> questions() {
        return List.of(
                a("Partikel", "Apa fungsi を?", "Menandai objek kegiatan."),
                a("Partikel", "Kenapa ともだちに, bukan ともだちを?", "Kata kerja あいます memakai に untuk orang yang ditemui."),
                a("Partikel", "Apa saja arti で sejauh ini?", "Cara atau alat, dan tempat kegiatan."),
                a("Partikel", "Apa beda へ dan で?", "へ arah perpindahan, で tempat kegiatan."),
                a("Partikel", "Apakah を dipakai di dalam kata?", "Tidak, hanya sebagai partikel."),
                a("Kata tanya", "Kapan dibaca なん?", "Sebelum bunyi た, だ, な dan kata bantu bilangan."),
                a("Kata tanya", "Apa beda なんで dan なにで?", "なんで bisa berarti kenapa. なにで menanyakan cara."),
                a("Kata kerja", "Apa beda みます dan ききます?", "みます melihat, ききます mendengar."),
                a("Kata kerja", "Apa beda よみます dan のみます?", "よみます membaca, のみます minum."),
                a("Kata kerja", "Apakah すいます hanya untuk rokok?", "Artinya mengisap. Di bab ini dipakai untuk rokok."),
                a("Kata kerja", "Apakah かきます bisa berarti menggambar?", "Bisa."),
                a("Ajakan", "Apa beda ませんか dan ましょう?", "ませんか menanyakan keinginan lawan, ましょう mengajak langsung."),
                a("Ajakan", "Bagaimana menolak ajakan?", "すみません、ちょっと… tanpa perlu kalimat lengkap."),
                a("Ajakan", "Apakah ませんか berarti tidak?", "Dalam ajakan, tidak. Artinya maukah."),
                a("Kosakata", "Apa beda ごはん dan こめ?", "ごはん nasi matang atau makanan. こめ beras."),
                a("Kosakata", "Apa beda おちゃ dan こうちゃ?", "おちゃ teh Jepang, こうちゃ teh hitam."),
                a("Kosakata", "Apa beda ぎゅうにゅう dan ミルク?", "Keduanya susu. ぎゅうにゅう susu sapi segar."),
                a("Kosakata", "Apa arti おさけ?", "Minuman beralkohol, juga sake Jepang."),
                a("Kosakata", "Apa itu おはなみ?", "Menikmati bunga sakura, biasanya sambil piknik."),
                a("Kosakata", "Apa beda いつも dan ときどき?", "いつも selalu, ときどき kadang-kadang."),
                a("Ungkapan", "Kapan memakai それから?", "Untuk menyambung kegiatan berikutnya."),
                a("Ungkapan", "Apa beda はい dan ええ?", "ええ lebih santai daripada はい."),
                a("Ungkapan", "Apa arti じゃ、また?", "Sampai jumpa.")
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