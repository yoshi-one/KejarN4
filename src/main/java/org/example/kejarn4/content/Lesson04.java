package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.ArrayList;
import java.util.List;

/** Seluruh isi Bab 4. */
public class Lesson04 implements LessonContent {

    private static final String[][] VERBS = {
            {"おきます", "bangun"}, {"ねます", "tidur"}, {"はたらきます", "bekerja"},
            {"やすみます", "beristirahat"}, {"べんきょうします", "belajar"}, {"おわります", "selesai"}
    };

    private static final String[][] WORDS = {
            {"デパート", "toserba"}, {"ぎんこう", "bank"}, {"ゆうびんきょく", "kantor pos"},
            {"としょかん", "perpustakaan"}, {"びじゅつかん", "galeri seni"}, {"いま", "sekarang"},
            {"～じ", "pukul ..."}, {"～ふん／～ぷん", "... menit"}, {"はん", "setengah"},
            {"なんじ", "pukul berapa"}, {"なんぷん", "menit berapa"}, {"ごぜん", "sebelum pukul 12 siang"},
            {"ごご", "setelah pukul 12 siang"}, {"あさ", "pagi"}, {"ひる", "siang"},
            {"ばん／よる", "malam"}, {"おととい", "kemarin lusa"}, {"きのう", "kemarin"},
            {"きょう", "hari ini"}, {"あした", "besok"}, {"あさって", "lusa"}, {"けさ", "tadi pagi"},
            {"こんばん", "nanti malam"}, {"やすみ", "libur, istirahat"}, {"ひるやすみ", "istirahat siang"},
            {"しけん", "ujian"}, {"かいぎ", "rapat"}, {"えいが", "film"}, {"まいあさ", "setiap pagi"},
            {"まいばん", "setiap malam"}, {"まいにち", "setiap hari"}, {"げつようび", "hari Senin"},
            {"かようび", "hari Selasa"}, {"すいようび", "hari Rabu"}, {"もくようび", "hari Kamis"},
            {"きんようび", "hari Jumat"}, {"どようび", "hari Sabtu"}, {"にちようび", "hari Minggu"},
            {"なんようび", "hari apa"}, {"～から", "dari ..."}, {"～まで", "sampai ..."},
            {"～と～", "... dan ..."}, {"たいへんですね", "wah, berat ya"}, {"ばんごう", "nomor"},
            {"なんばん", "nomor berapa"}, {"そちら", "tempat Anda (di situ)"}, {"ニューヨーク", "New York"},
            {"ペキン", "Beijing"}, {"ロサンゼルス", "Los Angeles"}, {"ロンドン", "London"}
    };

    @Override
    public List<Sentence> vocabulary() {
        List<Sentence> list = new ArrayList<>();
        for (String[] verb : VERBS) {
            list.add(s(verb[0], verb[1]));
        }
        for (String[] word : WORDS) {
            list.add(s(word[0], word[1]));
        }
        return list;
    }

    @Override
    public List<GrammarPoint> grammarPoints() {
        return List.of(
                g("1. いま ～じ ～ふんです (menyebut waktu)",
                        "ARTI\n"
                                + "Sekarang pukul ... lewat ... menit.\n\n"
                                + "RUMUS\n"
                                + "angka + じ (jam), angka + ふん／ぷん (menit). はん berarti 30 menit.\n"
                                + "Tanya: いま なんじですか。\n\n"
                                + "JAM YANG BACAANNYA KHUSUS\n"
                                + "4 = よじ, 7 = しちじ, 9 = くじ.\n\n"
                                + "MENIT\n"
                                + "ふん untuk 2, 5, 7, 9. ぷん untuk 1, 3, 4, 6, 8, 10: いっぷん, さんぷん, "
                                + "よんぷん, ろっぷん, はっぷん, じゅっぷん.\n\n"
                                + "URUTAN\n"
                                + "ごぜん atau ごご diletakkan sebelum jam: ごご さんじ.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "よんじ, ななじ, dan きゅうじ salah.",
                        s("いま よじ ごふんです。", "Sekarang pukul 4 lewat 5 menit."),
                        s("いま なんじですか。 …しちじ はんです。", "Pukul berapa sekarang? …Setengah delapan."),
                        s("ごご くじ じゅっぷんです。", "Pukul 9.10 malam."),
                        s("ニューヨークは いま なんじですか。", "Di New York sekarang pukul berapa?")),
                g("2. Kata kerja ます (empat bentuk)",
                        "FUNGSI\n"
                                + "Kata kerja diletakkan di akhir kalimat. ます membuatnya sopan.\n\n"
                                + "EMPAT BENTUK\n"
                                + "• ～ます: kebiasaan atau akan datang, positif.\n"
                                + "• ～ません: tidak (bukan lampau).\n"
                                + "• ～ました: sudah (lampau).\n"
                                + "• ～ませんでした: tidak (lampau).\n\n"
                                + "PERBANDINGAN\n"
                                + "Bahasa Jepang tidak membedakan kebiasaan dan masa depan. Lihat kata waktunya: "
                                + "まいにち (kebiasaan), あした (akan).\n\n"
                                + "KESALAHAN UMUM\n"
                                + "Memakai ます untuk kejadian kemarin. Yang benar ました.",
                        s("まいあさ ろくじに おきます。", "Setiap pagi saya bangun pukul 6."),
                        s("あした はたらきません。", "Besok saya tidak bekerja."),
                        s("きのう べんきょうしました。", "Kemarin saya belajar."),
                        s("おととい やすみませんでした。", "Kemarin lusa saya tidak beristirahat.")),
                g("3. Bertanya dan menjawab dengan kata kerja",
                        "CARA BERTANYA\n"
                                + "Tambahkan か di akhir. Urutan kata tidak berubah.\n\n"
                                + "CARA MENJAWAB\n"
                                + "Ulangi kata kerjanya: はい、～ます。 atau いいえ、～ません。\n"
                                + "Samakan waktunya: ditanya ました, dijawab ました atau ませんでした.\n\n"
                                + "PERBANDINGAN DENGAN BAB 2\n"
                                + "そうです dan ちがいます hanya untuk kalimat kata benda, tidak untuk kata kerja.",
                        s("きのう べんきょうしましたか。 …はい、べんきょうしました。",
                                "Apakah kemarin belajar? …Ya, belajar."),
                        s("どようび はたらきますか。 …いいえ、はたらきません。",
                                "Apakah hari Sabtu bekerja? …Tidak."),
                        s("まいばん なんじに ねますか。 …じゅういちじに ねます。",
                                "Tiap malam tidur pukul berapa? …Pukul 11.")),
                g("4. N (waktu) に ＋ kata kerja",
                        "FUNGSI\n"
                                + "に menandai titik waktu terjadinya kegiatan.\n\n"
                                + "PAKAI に\n"
                                + "Waktu yang berangka: ろくじに, くじ はんに, tanggal.\n\n"
                                + "TANPA に\n"
                                + "いま, きょう, あした, あさって, きのう, おととい, けさ, こんばん, "
                                + "まいあさ, まいばん, まいにち.\n\n"
                                + "BOLEH PAKAI ATAU TIDAK\n"
                                + "Nama hari (～ようび), あさ, ひる, ばん, よる.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "あしたに おきます salah.",
                        s("くじに ねます。", "Saya tidur pukul 9."),
                        s("にちようびに やすみます。", "Saya libur hari Minggu."),
                        s("あした べんきょうします。", "Besok saya akan belajar.")),
                g("5. N1 から N2 まで",
                        "ARTI\n"
                                + "Dari N1 sampai N2. Untuk waktu atau tempat.\n\n"
                                + "CARA PAKAI\n"
                                + "• Bersama kata kerja: くじから ごじまで はたらきます。\n"
                                + "• Bersama です: ぎんこうは くじから さんじまでです。\n"
                                + "• Boleh dipakai salah satu saja.\n\n"
                                + "PERBANDINGAN\n"
                                + "に menunjuk satu titik waktu. から dan まで menunjuk awal dan akhir rentang.\n\n"
                                + "TANYA\n"
                                + "なんじから なんじまでですか。",
                        s("くじから ごじまで はたらきます。", "Saya bekerja dari pukul 9 sampai 5."),
                        s("としょかんは なんじから なんじまでですか。",
                                "Perpustakaan buka dari pukul berapa sampai pukul berapa?"),
                        s("ひるやすみは じゅうにじからです。", "Istirahat siang mulai pukul 12.")),
                g("6. N1 と N2",
                        "ARTI\n"
                                + "N1 dan N2.\n\n"
                                + "ATURAN\n"
                                + "と hanya menghubungkan kata benda, tidak untuk kalimat atau kata kerja.\n\n"
                                + "PERBANDINGAN\n"
                                + "の membuat satu benda menerangkan yang lain. と menyebut keduanya setara.",
                        s("やすみは どようびと にちようびです。", "Liburnya hari Sabtu dan Minggu."),
                        s("ぎんこうと ゆうびんきょくは やすみです。", "Bank dan kantor pos libur.")),
                g("7. ～ね",
                        "FUNGSI\n"
                                + "Diletakkan di akhir kalimat untuk menunjukkan rasa simpati, meminta "
                                + "persetujuan, atau memastikan informasi.\n\n"
                                + "PERBANDINGAN\n"
                                + "か bertanya karena tidak tahu. ね mencari persetujuan atas hal yang sudah "
                                + "diketahui.",
                        s("まいにち じゅうじまで べんきょうします。 …たいへんですね。",
                                "Setiap hari belajar sampai pukul 10. …Berat, ya."),
                        s("ばんごうは はちななの いちにさんですね。", "Nomornya 87-123, ya.")),
                g("8. Nama hari dan nomor telepon",
                        "HARI\n"
                                + "Senin sampai Minggu: げつ, か, すい, もく, きん, ど, にち + ようび.\n"
                                + "Tanya: なんようびですか。\n\n"
                                + "NOMOR TELEPON\n"
                                + "Dibaca angka per angka. Tanda hubung dibaca の.\n"
                                + "Tanya: でんわばんごうは なんばんですか。",
                        s("きょうは なんようびですか。 …すいようびです。", "Hari ini hari apa? …Rabu."),
                        s("ぜろさんの よんごろく", "03-456"))
        );
    }

    @Override
    public List<Sentence> conversation() {
        return List.of(
                s("サリ：たなかさんは まいあさ なんじに おきますか。", "Tiap pagi Anda bangun pukul berapa?"),
                s("たなか：ろくじに おきます。", "Pukul 6."),
                s("サリ：なんじから なんじまで はたらきますか。", "Bekerja dari pukul berapa sampai berapa?"),
                s("たなか：くじから ろくじまでです。", "Dari pukul 9 sampai 6."),
                s("サリ：たいへんですね。どようびも はたらきますか。", "Berat ya. Sabtu juga bekerja?"),
                s("たなか：いいえ、はたらきません。やすみは どようびと にちようびです。",
                        "Tidak. Liburnya Sabtu dan Minggu."));
    }

    @Override
    public List<QuizItem> quiz() {
        List<QuizItem> quiz = new ArrayList<>();
        // Kosakata: setiap kata diuji satu kali
        List<Sentence> words = vocabulary();
        for (int i = 0; i < words.size(); i++) {
            Sentence word = words.get(i);
            quiz.add(q("Apa artinya?", word.japanese(), word.meaning(),
                    words.get((i + 9) % words.size()).meaning(),
                    words.get((i + 23) % words.size()).meaning(),
                    word.japanese() + " berarti " + word.meaning() + "."));
        }
        // Bentuk kata kerja: 18 soal
        for (String[] verb : VERBS) {
            String stem = verb[0].substring(0, verb[0].length() - 2);
            String no = stem + "ません";
            String past = stem + "ました";
            String pastNo = stem + "ませんでした";
            String note = verb[0] + " → " + no + ", " + past + ", " + pastNo;
            quiz.add(q("Bentuk negatif (bukan lampau):", verb[0], no, past, pastNo, note));
            quiz.add(q("Bentuk lampau positif:", verb[0], past, no, pastNo, note));
            quiz.add(q("Bentuk lampau negatif:", verb[0], pastNo, no, past, note));
        }
        // Pemakaian kata kerja: 10 soal
        add(quiz, new String[][]{
                {"Isi sesuai waktunya:", "きのう じゅうじに ___ 。", "ねました", "ねます", "ねません"},
                {"Isi sesuai waktunya:", "あした くじから ___ 。", "はたらきます", "はたらきました", "はたらきませんでした"},
                {"Isi sesuai waktunya:", "まいあさ ろくじに ___ 。", "おきます", "おきました", "おきませんでした"},
                {"Isi sesuai waktunya:", "おととい べんきょう___ 。", "しませんでした", "しません", "します"},
                {"Jawab \"ya\":", "きのう はたらきましたか。", "はい、はたらきました。", "はい、はたらきます。", "はい、そうです。"},
                {"Jawab \"tidak\":", "きのう べんきょうしましたか。", "いいえ、べんきょうしませんでした。", "いいえ、べんきょうしません。", "いいえ、ちがいます。"},
                {"Jawab \"tidak\":", "どようびに はたらきますか。", "いいえ、はたらきません。", "いいえ、はたらきました。", "いいえ、そうじゃ ありません。"},
                {"Jawaban yang tepat:", "まいばん なんじに ねますか。", "じゅういちじに ねます。", "じゅういちじに ねました。", "じゅういちじからです。"},
                {"\"Besok saya tidak belajar.\"", "", "あした べんきょうしません。", "あした べんきょうしませんでした。", "あしたに べんきょうしません。"},
                {"\"Rapat selesai pukul 5.\"", "", "かいぎは ごじに おわります。", "かいぎは ごじから おわります。", "かいぎは ごじと おわります。"}
        }, "Samakan bentuk kata kerja dengan waktunya.");
        // Menyebut waktu: 20 soal
        add(quiz, new String[][]{
                {"Pukul 1:", "", "いちじ", "ひとじ", "いっじ"}, {"Pukul 4:", "", "よじ", "よんじ", "しじ"},
                {"Pukul 7:", "", "しちじ", "ななじ", "しじ"}, {"Pukul 9:", "", "くじ", "きゅうじ", "ここじ"},
                {"Pukul 10:", "", "じゅうじ", "じゅっじ", "とおじ"}, {"1 menit:", "", "いっぷん", "いちふん", "いちぷん"},
                {"2 menit:", "", "にふん", "にぷん", "ふたふん"}, {"3 menit:", "", "さんぷん", "さんふん", "みふん"},
                {"4 menit:", "", "よんぷん", "よふん", "しふん"}, {"5 menit:", "", "ごふん", "ごぷん", "いつふん"},
                {"6 menit:", "", "ろっぷん", "ろくふん", "ろくぷん"}, {"7 menit:", "", "ななふん", "なっぷん", "しっぷん"},
                {"8 menit:", "", "はっぷん", "はちぷん", "やふん"}, {"9 menit:", "", "きゅうふん", "きゅっぷん", "くぷん"},
                {"10 menit:", "", "じゅっぷん", "じゅうふん", "とおふん"},
                {"Pukul 2.30:", "", "にじ はん", "はん にじ", "にはん じ"},
                {"Pukul 3 sore:", "", "ごご さんじ", "ごぜん さんじ", "さんじ ごご"},
                {"Pukul 8 pagi:", "", "ごぜん はちじ", "ごご はちじ", "はちじ ごぜん"},
                {"Menanyakan jam sekarang:", "", "いま なんじですか。", "いま なんぷんじですか。", "いま なんようびですか。"},
                {"\"Sekarang pukul 4.10.\"", "", "いま よじ じゅっぷんです。", "いま よんじ じゅっぷんです。", "いま よじ じゅうふんです。"}
        }, "Perhatikan bunyi khusus pada jam dan menit.");
        // Partikel に, から, まで, と, ね: 22 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "ろくじ ___ おきます。", "に", "の", "と"},
                {"Isi bagian kosong.", "くじ はん ___ ねます。", "に", "と", "の"},
                {"Pilih yang benar:", "", "あした おきます。", "あしたに おきます。", "あしたと おきます。"},
                {"Pilih yang benar:", "", "まいにち べんきょうします。", "まいにちに べんきょうします。", "まいにちと べんきょうします。"},
                {"Pilih yang benar:", "", "きのう はたらきました。", "きのうに はたらきました。", "きのうは はたらきますた。"},
                {"Kata waktu yang boleh memakai に atau tidak:", "", "にちようび", "きょう", "あした"},
                {"Kata waktu yang wajib memakai に:", "", "しちじ", "こんばん", "まいあさ"},
                {"Isi bagian kosong.", "くじ ___ ごじまで はたらきます。", "から", "に", "と"},
                {"Isi bagian kosong.", "くじから ごじ ___ はたらきます。", "まで", "に", "と"},
                {"\"Bank buka sampai pukul 3.\"", "", "ぎんこうは さんじまでです。", "ぎんこうは さんじからです。", "ぎんこうは さんじにです。"},
                {"\"Film mulai dari pukul 7.\"", "", "えいがは しちじからです。", "えいがは しちじまでです。", "えいがは しちじとです。"},
                {"Menanyakan jam buka sampai tutup:", "", "なんじから なんじまでですか。", "なんじに なんじですか。", "なんじと なんじですか。"},
                {"Jawaban yang tepat:", "ひるやすみは なんじからですか。", "じゅうにじからです。", "じゅうにじまでです。", "どようびです。"},
                {"Isi bagian kosong.", "どようび ___ にちようびは やすみです。", "と", "に", "まで"},
                {"Isi: \"bank dan kantor pos\"", "ぎんこう ___ ゆうびんきょく", "と", "の", "ね"},
                {"\"Liburnya Sabtu dan Minggu.\"", "", "やすみは どようびと にちようびです。", "やすみは どようびの にちようびです。", "やすみは どようびから にちようびに です。"},
                {"Teman bekerja sampai larut. Tanggapan Anda:", "", "たいへんですね。", "そうですか、ちがいます。", "どうぞ。"},
                {"Memastikan nomor yang baru didengar:", "", "ごの ろくですね。", "ごの ろくですよに。", "ごと ろくまで。"},
                {"Tanda hubung pada nomor telepon dibaca:", "", "の", "と", "に"},
                {"Menanyakan nomor telepon:", "", "でんわばんごうは なんばんですか。", "でんわばんごうは なんじですか。", "でんわばんごうは いくらですか。"},
                {"Jawaban yang tepat:", "きょうは なんようびですか。", "もくようびです。", "もくじです。", "ごごです。"},
                {"Jawaban yang tepat:", "やすみは なんようびですか。", "にちようびです。", "にちじです。", "ごごまでです。"}
        }, "に titik waktu, から awal, まで akhir, と dan, ね minta persetujuan.");
        return quiz;
    }

    @Override
    public List<Question> questions() {
        return List.of(
                a("Waktu", "Kenapa pukul 4 dibaca よじ?", "Bacaan khusus. Pukul 7 しちじ dan pukul 9 くじ juga khusus."),
                a("Waktu", "Kapan ふん dan kapan ぷん?", "ぷん untuk 1, 3, 4, 6, 8, 10. ふん untuk 2, 5, 7, 9."),
                a("Waktu", "Apakah はん bisa diganti さんじゅっぷん?", "Bisa, artinya sama."),
                a("Waktu", "Di mana meletakkan ごぜん?", "Sebelum jam: ごぜん くじ."),
                a("Waktu", "Apa beda なんじ dan なんぷん?", "なんじ menanyakan jam, なんぷん menanyakan menit."),
                a("Kata kerja", "Apakah ます berubah menurut subjek?", "Tidak. Saya, Anda, atau mereka memakai bentuk yang sama."),
                a("Kata kerja", "Bagaimana menyatakan masa depan?", "Pakai ます dengan kata waktu, misalnya あした."),
                a("Kata kerja", "Apa beda ません dan ませんでした?", "ませんでした untuk masa lampau."),
                a("Kata kerja", "Bolehkah menjawab そうです untuk kata kerja?", "Tidak. Ulangi kata kerjanya."),
                a("Kata kerja", "Apa beda やすみます dan やすみ?", "やすみます kata kerja, やすみ kata benda."),
                a("Kata kerja", "Apa beda ねます dan おきます?", "ねます tidur, おきます bangun."),
                a("Partikel", "Kapan に tidak dipakai?", "Pada kata waktu relatif seperti きょう, あした, まいにち."),
                a("Partikel", "Bagaimana dengan nama hari?", "に boleh dipakai atau tidak."),
                a("Partikel", "Bolehkah から dipakai tanpa まで?", "Boleh."),
                a("Partikel", "Apakah と bisa menghubungkan kalimat?", "Tidak, hanya kata benda."),
                a("Partikel", "Apa beda ね dan か?", "ね meminta persetujuan, か bertanya."),
                a("Ungkapan", "Kapan memakai たいへんですね?", "Untuk bersimpati atas hal yang berat."),
                a("Ungkapan", "Apa arti そちら di telepon?", "Tempat lawan bicara."),
                a("Hari", "Apa urutan hari?", "げつ, か, すい, もく, きん, ど, にち."),
                a("Hari", "Apa beda こんばん dan まいばん?", "こんばん malam ini, まいばん setiap malam."),
                a("Hari", "Apa beda けさ dan まいあさ?", "けさ tadi pagi, まいあさ setiap pagi."),
                a("Hari", "Bagaimana urutan おととい sampai あさって?", "おととい, きのう, きょう, あした, あさって."),
                a("Telepon", "Bagaimana membaca angka 0?", "ぜろ atau れい."),
                a("Telepon", "Bagaimana membaca nomor telepon?", "Satu per satu, tanda hubung dibaca の.")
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