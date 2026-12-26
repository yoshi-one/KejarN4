package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.ArrayList;
import java.util.List;

/** Seluruh isi Bab 1. */
public class Lesson01 implements LessonContent {

    @Override
    public List<Sentence> vocabulary() {
        return List.of(
                s("わたし", "saya"), s("あなた", "Anda"),
                s("あの ひと／あの かた", "orang itu (biasa／sopan)"),
                s("～さん／～ちゃん", "sapaan sopan／sapaan anak kecil"),
                s("～じん（人）", "orang (kebangsaan)"),
                s("せんせい（先生）", "guru (menyebut orang lain)"),
                s("きょうし（教師）", "guru (profesi sendiri)"),
                s("がくせい（学生）", "pelajar, mahasiswa"),
                s("かいしゃいん（会社員）", "karyawan perusahaan"),
                s("しゃいん（社員）", "karyawan perusahaan tertentu"),
                s("ぎんこういん（銀行員）", "pegawai bank"),
                s("いしゃ（医者）", "dokter"),
                s("けんきゅうしゃ（研究者）", "peneliti"),
                s("エンジニア", "insinyur"),
                s("だいがく（大学）", "universitas"),
                s("びょういん（病院）", "rumah sakit"),
                s("だれ／どなた", "siapa (biasa／sopan)"),
                s("～さい（歳）", "umur ... tahun"),
                s("なんさい／おいくつ", "umur berapa (biasa／sopan)"),
                s("はい／いいえ", "ya／tidak"),
                s("インドネシア", "Indonesia"), s("にほん（日本）", "Jepang"),
                s("ちゅうごく（中国）", "Tiongkok"), s("かんこく（韓国）", "Korea"),
                s("アメリカ", "Amerika"), s("イギリス", "Inggris"),
                s("インド", "India"), s("タイ", "Thailand"),
                s("ドイツ", "Jerman"), s("フランス", "Prancis"),
                s("ブラジル", "Brasil"),
                s("はじめまして", "salam kenal (pertama bertemu)"),
                s("～から きました", "saya datang dari ..."),
                s("どうぞ よろしく おねがいします", "mohon bantuannya"),
                s("しつれいですが", "maaf (sebelum bertanya)"),
                s("おなまえは？", "siapa nama Anda?"),
                s("こちらは ～さんです", "ini Sdr. ... (memperkenalkan orang lain)")
        );
    }

    @Override
    public List<GrammarPoint> grammarPoints() {
        return List.of(
                new GrammarPoint("1. N1 は N2 です",
                        "ARTI\n"
                                + "N1 adalah N2.\n\n"
                                + "BAGIAN KALIMAT\n"
                                + "• は menandai topik, yaitu hal yang dibicarakan. Dibaca \"wa\".\n"
                                + "• です diletakkan di akhir, membuat kalimat sopan.\n\n"
                                + "DIPAKAI UNTUK\n"
                                + "Menyebut nama, pekerjaan, kebangsaan, dan umur.\n\n"
                                + "TIPS\n"
                                + "Jika topiknya sudah jelas, わたしは sering dihilangkan.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "Urutan Jepang: topik dulu, です paling akhir. です tidak diletakkan di tengah.",
                        List.of(s("わたしは サリです。", "Saya Sari."),
                                s("わたしは がくせいです。", "Saya pelajar."),
                                s("サリさんは インドネシアじんです。", "Sari orang Indonesia."),
                                s("わたしは はたちです。", "Saya 20 tahun."))),
                new GrammarPoint("2. N1 は N2 じゃ ありません",
                        "ARTI\n"
                                + "N1 bukan N2. Ini bentuk negatif dari です.\n\n"
                                + "DUA BENTUK\n"
                                + "• じゃ ありません: percakapan sehari-hari.\n"
                                + "• では ありません: resmi atau tulisan. では dibaca \"dewa\".\n\n"
                                + "CARA MEMBUAT\n"
                                + "Ganti です dengan じゃ ありません.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "じゃ ありません です salah, karena です sudah diganti.",
                        List.of(s("わたしは せんせいじゃ ありません。", "Saya bukan guru."),
                                s("アリさんは いしゃでは ありません。", "Ali bukan dokter."))),
                new GrammarPoint("3. N1 は N2 ですか",
                        "ARTI\n"
                                + "Apakah N1 itu N2?\n\n"
                                + "CARA MEMBUAT\n"
                                + "Tambahkan か di akhir. Urutan kata tidak berubah. Intonasi naik.\n\n"
                                + "A. PERTANYAAN YA ATAU TIDAK\n"
                                + "Ya: はい、N2 です。\n"
                                + "Tidak: いいえ、N2 じゃ ありません。\n\n"
                                + "B. PERTANYAAN DENGAN KATA TANYA\n"
                                + "Kata tanya (だれ, どなた, なんさい) diletakkan di posisi jawabannya. "
                                + "Jawabannya tanpa はい atau いいえ.",
                        List.of(s("サリさんは がくせいですか。 …はい、がくせいです。",
                                        "Apakah Sari pelajar? …Ya, pelajar."),
                                s("アリさんは いしゃですか。 …いいえ、いしゃじゃ ありません。",
                                        "Apakah Ali dokter? …Bukan."),
                                s("あの かたは どなたですか。 …たなかさんです。",
                                        "Siapa beliau? …Sdr. Tanaka."))),
                new GrammarPoint("4. N も",
                        "ARTI\n"
                                + "N juga.\n\n"
                                + "CARA PAKAI\n"
                                + "も menggantikan は ketika keterangannya sama dengan kalimat sebelumnya.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "• わたしはも salah, は harus dibuang.\n"
                                + "• Jika keterangannya berbeda, tetap pakai は.",
                        List.of(s("サリさんは がくせいです。アリさんも がくせいです。",
                                        "Sari pelajar. Ali juga pelajar."),
                                s("サリさんは がくせいです。アリさんは いしゃです。",
                                        "Sari pelajar. Ali dokter. (berbeda, pakai は)"))),
                new GrammarPoint("5. N1 の N2",
                        "ARTI\n"
                                + "の menghubungkan dua kata benda. N1 menerangkan N2.\n\n"
                                + "DI BAB INI\n"
                                + "N1 adalah lembaga atau perusahaan tempat N2 berada.\n\n"
                                + "URUTAN\n"
                                + "Terbalik dari bahasa Indonesia: だいがくの せんせい = dosen universitas. "
                                + "Kata pokoknya ada di belakang.",
                        List.of(s("わたしは だいがくの がくせいです。", "Saya mahasiswa universitas."),
                                s("ブディさんは IMCの しゃいんです。", "Budi karyawan IMC."))),
                new GrammarPoint("6. ～さん",
                        "FUNGSI\n"
                                + "Panggilan sopan di belakang nama, untuk laki-laki maupun perempuan.\n\n"
                                + "ATURAN\n"
                                + "• Tidak dipakai untuk diri sendiri.\n"
                                + "• Anak kecil bisa dipanggil ～ちゃん.\n"
                                + "• Jika tahu namanya, sebut nama + さん, jangan あなた.",
                        List.of(s("こちらは たなかさんです。", "Ini Sdr. Tanaka."),
                                s("サリさんは がくせいですか。",
                                        "Apakah Anda pelajar? (berbicara kepada Sari)")))
        );
    }

    @Override
    public List<Sentence> conversation() {
        return List.of(
                s("やまだ：ディアさん、こちらは たなかさんです。",
                        "Dia, ini Sdr. Tanaka."),
                s("ディア：はじめまして。ディアです。インドネシアから きました。どうぞ よろしく おねがいします。",
                        "Salam kenal. Saya Dia, dari Indonesia. Mohon bantuannya."),
                s("たなか：はじめまして。たなかです。こちらこそ よろしく おねがいします。",
                        "Salam kenal. Saya Tanaka. Saya juga mohon bantuannya."),
                s("たなか：ディアさんは がくせいですか。", "Apakah Anda pelajar?"),
                s("ディア：いいえ、がくせいじゃ ありません。エンジニアです。",
                        "Bukan, saya insinyur."),
                s("たなか：そうですか。わたしも エンジニアです。",
                        "Begitu, ya. Saya juga insinyur.")
        );
    }

    @Override
    public List<QuizItem> quiz() {
        List<QuizItem> quiz = new ArrayList<>();
        addVocabulary(quiz);   // 29 soal
        addParticles(quiz);    // 14 soal
        addSentences(quiz);    // 12 soal
        addAges(quiz);         // 10 soal
        addUsage(quiz);        // 8 soal
        addExtra(quiz);        // 17 soal
        return quiz;
    }

    private void addVocabulary(List<QuizItem> quiz) {
        String[][] words = {
                {"わたし", "saya"}, {"がくせい", "pelajar"}, {"せんせい", "guru"},
                {"かいしゃいん", "karyawan perusahaan"}, {"ぎんこういん", "pegawai bank"},
                {"いしゃ", "dokter"}, {"けんきゅうしゃ", "peneliti"}, {"エンジニア", "insinyur"},
                {"だいがく", "universitas"}, {"びょういん", "rumah sakit"}, {"だれ", "siapa"},
                {"なんさい", "umur berapa"}, {"はじめまして", "salam kenal"},
                {"あの ひと", "orang itu"}, {"あなた", "Anda"}, {"にほん", "Jepang"},
                {"ちゅうごく", "Tiongkok"}, {"かんこく", "Korea"},
                {"インドネシア", "Indonesia"}, {"アメリカ", "Amerika"}
        };
        for (int i = 0; i < words.length; i++) {
            String[] word = words[i];
            String[] other1 = words[(i + 3) % words.length];
            String[] other2 = words[(i + 7) % words.length];
            String note = word[0] + " berarti " + word[1] + ".";

            quiz.add(q("Apa artinya?", word[0], word[1], other1[1], other2[1], note));
            // Arah sebaliknya hanya untuk 9 kata pertama
            if (i < 9) {
                quiz.add(q("Bahasa Jepang untuk \"" + word[1] + "\"?", "",
                        word[0], other1[0], other2[0], note));
            }
        }
    }

    private void addParticles(List<QuizItem> quiz) {
        String[][] items = {
                {"わたし ___ がくせいです。", "は", "の", "か", "は menandai topik."},
                {"アリさんは いしゃです ___ 。", "か", "は", "も", "か membuat pertanyaan."},
                {"サリさんは がくせいです。わたし ___ がくせいです。", "も", "の", "か", "も berarti juga."},
                {"わたしは だいがく ___ せんせいです。", "の", "も", "か", "の menghubungkan kata benda."},
                {"あの ひとは びょういん ___ いしゃです。", "の", "は", "か", "の menunjukkan tempat bekerja."},
                {"あの かた ___ どなたですか。", "は", "の", "か", "は menandai topik."},
                {"わたしは IMC ___ しゃいんです。", "の", "か", "も", "Nama perusahaan + の しゃいん."},
                {"ミラーさん ___ アメリカじんです。", "は", "か", "の", "は menandai topik."},
                {"ブディさんは エンジニアです。アリさん ___ エンジニアです。", "も", "の", "か", "Keterangannya sama, pakai も."},
                {"リナさんは かいしゃいんです ___ 。 …はい、かいしゃいんです。", "か", "の", "も", "Dijawab はい, jadi ini pertanyaan."},
                {"さくらだいがく ___ せんせいは どなたですか。", "の", "か", "も", "Guru dari universitas itu."},
                {"しつれいですが、おなまえ ___ ？", "は", "の", "か", "Menanyakan nama."},
                {"わたし ___ インドネシアじんです。", "は", "の", "か", "は menandai topik."},
                {"ディアさんは がくせいです ___ 。 …いいえ、がくせいじゃ ありません。", "か", "の", "は", "Dijawab いいえ, jadi ini pertanyaan."}
        };
        for (String[] item : items) {
            quiz.add(q("Isi bagian kosong.", item[0], item[1], item[2], item[3], item[4]));
        }
    }

    private void addSentences(List<QuizItem> quiz) {
        String[][] people = {
                {"サリ", "いしゃ", "Sari", "dokter"},
                {"アリ", "がくせい", "Ali", "pelajar"},
                {"リナ", "かいしゃいん", "Rina", "karyawan perusahaan"},
                {"ブディ", "エンジニア", "Budi", "insinyur"}
        };
        for (String[] person : people) {
            String start = person[0] + "さんは " + person[1];
            String yes = start + "です。";
            String no = start + "じゃ ありません。";
            String ask = start + "ですか。";

            quiz.add(q("Pilih: \"" + person[2] + " adalah " + person[3] + ".\"", "",
                    yes, no, ask, "です dipakai untuk kalimat positif."));
            quiz.add(q("Pilih: \"" + person[2] + " bukan " + person[3] + ".\"", "",
                    no, yes, ask, "じゃ ありません adalah bentuk negatif."));
            quiz.add(q("Pilih: \"Apakah " + person[2] + " " + person[3] + "?\"", "",
                    ask, yes, no, "か di akhir membuat pertanyaan."));
        }
    }

    private void addAges(List<QuizItem> quiz) {
        String[][] ages = {
                {"1", "いっさい", "いちさい", "ひとさい"},
                {"4", "よんさい", "しさい", "よさい"},
                {"7", "ななさい", "ななつさい", "なさい"},
                {"8", "はっさい", "はちさい", "やっさい"},
                {"9", "きゅうさい", "くさい", "きゅっさい"},
                {"10", "じゅっさい", "じゅうさい", "とおさい"},
                {"20", "はたち", "にさい", "ふたさい"},
                {"25", "にじゅうごさい", "はたちごさい", "にごさい"},
                {"32", "さんじゅうにさい", "さんにさい", "みっじゅうにさい"},
                {"40", "よんじゅっさい", "よんじゅうさい", "よじゅっさい"}
        };
        for (String[] age : ages) {
            quiz.add(q("Bacaan umur " + age[0] + " tahun?", "", age[1], age[2], age[3],
                    "Umur " + age[0] + " tahun dibaca " + age[1] + "."));
        }
    }

    private void addUsage(List<QuizItem> quiz) {
        quiz.add(q("Menyebut profesi sendiri sebagai guru:", "", "きょうし", "せんせい", "がくせい",
                "せんせい dipakai untuk orang lain."));
        quiz.add(q("Yang tidak boleh dipakai untuk diri sendiri:", "", "～さん", "～じん", "～さい",
                "さん hanya untuk orang lain."));
        quiz.add(q("Bentuk lebih resmi dari じゃ ありません:", "", "では ありません",
                "です ありません", "も ありません", "では dibaca dewa."));
        quiz.add(q("Diucapkan saat pertama bertemu:", "", "はじめまして", "こちらこそ", "しつれいですが",
                "はじめまして membuka perkenalan."));
        quiz.add(q("Diucapkan sebelum bertanya hal pribadi:", "", "しつれいですが", "はじめまして",
                "こちらこそ", "Ini membuat pertanyaan lebih halus."));
        quiz.add(q("Balasan untuk よろしく おねがいします:", "", "こちらこそ よろしく おねがいします。",
                "いいえ、ちがいます。", "はたちです。", "こちらこそ berarti saya juga."));
        quiz.add(q("\"Orang Indonesia\" dalam bahasa Jepang:", "", "インドネシアじん",
                "インドネシアご", "インドネシアさん", "じん berarti orang."));
        quiz.add(q("Bentuk sopan dari だれ:", "", "どなた", "おいくつ", "あなた",
                "どなた dipakai untuk bertanya dengan sopan."));
    }

    private void addExtra(List<QuizItem> quiz) {
        String[][] countries = {
                {"イギリス", "Inggris"}, {"インド", "India"}, {"タイ", "Thailand"},
                {"ドイツ", "Jerman"}, {"フランス", "Prancis"}, {"ブラジル", "Brasil"}
        };
        for (int i = 0; i < countries.length; i++) {
            quiz.add(q("Negara apa ini?", countries[i][0], countries[i][1],
                    countries[(i + 1) % countries.length][1],
                    countries[(i + 3) % countries.length][1],
                    countries[i][0] + " berarti " + countries[i][1] + "."));
        }
        quiz.add(q("\"Saya datang dari Jepang.\"", "", "にほんから きました。",
                "にほんじんから きました。", "にほんの きました。", "Pola: negara + から きました."));
        quiz.add(q("Isi bagian kosong.", "タイ ___ きました。", "から", "の", "も",
                "から berarti dari."));
        quiz.add(q("\"Karyawan perusahaan IMC\":", "", "IMCの しゃいん", "IMCの せんせい",
                "IMCの がくせい", "Nama perusahaan + の しゃいん."));
        quiz.add(q("Apa artinya?", "しゃいん", "karyawan (dari perusahaan tertentu)", "dokter",
                "universitas", "しゃいん disebut bersama nama perusahaan."));
        quiz.add(q("Akhiran sapaan untuk anak kecil:", "", "～ちゃん", "～じん", "～さい",
                "ちゃん dipakai untuk anak kecil."));
        quiz.add(q("Jawab dengan \"ya\":", "サリさんは いしゃですか。", "はい、いしゃです。",
                "いいえ、いしゃです。", "はい、いしゃじゃ ありません。", "はい diikuti kalimat positif."));
        quiz.add(q("Jawab dengan \"bukan\":", "アリさんは ぎんこういんですか。",
                "いいえ、ぎんこういんじゃ ありません。", "はい、ぎんこういんです。",
                "いいえ、ぎんこういんです。", "いいえ diikuti kalimat negatif."));
        quiz.add(q("Jawaban yang tepat:", "あの かたは どなたですか。", "サリさんです。",
                "はい、そうです。", "はたちです。", "どなた menanyakan orangnya."));
        quiz.add(q("Menanyakan nama dengan sopan:", "", "しつれいですが、おなまえは？",
                "しつれいですが、おいくつですか。", "はじめまして、どなたじゃ ありません。",
                "おなまえ berarti nama Anda."));
        quiz.add(q("Memperkenalkan Sari kepada orang lain:", "", "こちらは サリさんです。",
                "わたしは サリさんです。", "こちらは サリさんですか。", "こちらは ～さんです."));
        quiz.add(q("Apa artinya?", "こちらは ディアさんです。", "Ini Sdr. Dia.",
                "Saya Dia.", "Apakah ini Sdr. Dia?", "こちら dipakai untuk memperkenalkan orang."));
    }


    @Override
    public List<Question> questions() {
        return List.of(
                q("Partikel", "Kenapa は dibaca \"wa\"?", "Ini ejaan lama yang dipertahankan. Sebagai partikel dibaca wa, di dalam kata dibaca ha."),
                q("Partikel", "Apa fungsi は?", "Menandai topik, yaitu hal yang sedang dibicarakan."),
                q("Partikel", "Apa beda は dan も?", "は memperkenalkan topik. も berarti \"juga\" untuk keterangan yang sama."),
                q("Partikel", "Bolehkah はも dipakai bersama?", "Tidak. も menggantikan は: わたしも がくせいです。"),
                q("Partikel", "Apa fungsi の?", "Menghubungkan kata benda: だいがくの せんせい (dosen universitas)."),
                q("Partikel", "Apakah urutan N1 の N2 sama dengan bahasa Indonesia?", "Terbalik. Kata yang diterangkan ada di belakang: びょういんの いしゃ = dokter rumah sakit."),
                q("Partikel", "Apa fungsi か?", "Diletakkan di akhir kalimat untuk membuat pertanyaan."),
                q("Kalimat", "Apa arti です?", "Penutup kalimat yang sopan, mirip \"adalah\", tetapi posisinya di akhir."),
                q("Kalimat", "Apa beda じゃ ありません dan では ありません?", "Artinya sama. じゃ untuk percakapan, では lebih resmi."),
                q("Kalimat", "では di では ありません dibaca apa?", "Dibaca \"dewa\"."),
                q("Kalimat", "Apakah kalimat tanya perlu tanda tanya?", "Dalam tulisan baku cukup か dan tanda 。"),
                q("Kalimat", "Bagaimana intonasi pertanyaan?", "Suara dinaikkan di akhir kalimat."),
                q("Kalimat", "Apakah わたしは harus selalu diucapkan?", "Tidak. Jika sudah jelas, biasanya dihilangkan."),
                q("Kalimat", "Apakah ada bentuk jamak?", "Umumnya tidak. がくせい bisa berarti satu atau banyak pelajar."),
                q("Kalimat", "Kenapa ada spasi di antara kata?", "Untuk membantu pemula membaca. Tulisan Jepang biasa tidak memakai spasi."),
                q("Kalimat", "Bagaimana menjawab pertanyaan ya atau tidak?", "はい、がくせいです。 atau いいえ、がくせいじゃ ありません。"),
                q("Sapaan", "Kapan memakai はじめまして?", "Saat pertama kali bertemu, sebelum menyebut nama."),
                q("Sapaan", "Apa arti よろしく おねがいします?", "Ungkapan penutup perkenalan, kira-kira \"mohon bantuannya\"."),
                q("Sapaan", "Apa arti こちらこそ?", "\"Saya juga\" atau \"sayalah yang seharusnya\", untuk membalas salam."),
                q("Sapaan", "Apa urutan memperkenalkan diri?", "はじめまして → nama + です → asal + から きました → どうぞ よろしく おねがいします。"),
                q("Sapaan", "Kapan memakai しつれいですが?", "Sebelum menanyakan hal pribadi, misalnya nama."),
                q("Sapaan", "Bagaimana menanyakan nama?", "しつれいですが、おなまえは？"),
                q("Sapaan", "Kenapa おなまえ memakai お?", "お menambah kesopanan untuk milik lawan bicara. Untuk nama sendiri pakai なまえ."),
                q("Sebutan orang", "Bolehkah memakai さん untuk diri sendiri?", "Tidak boleh."),
                q("Sebutan orang", "Apakah さん untuk laki-laki atau perempuan?", "Keduanya."),
                q("Sebutan orang", "Kapan memakai ちゃん?", "Untuk anak kecil atau orang yang sangat akrab."),
                q("Sebutan orang", "Kenapa あなた jarang dipakai?", "Bisa terdengar kurang sopan. Lebih baik sebut nama + さん."),
                q("Sebutan orang", "Apa beda あの ひと dan あの かた?", "Sama-sama \"orang itu\". あの かた lebih sopan."),
                q("Sebutan orang", "Apa beda だれ dan どなた?", "Sama-sama \"siapa\". どなた lebih sopan."),
                q("Pekerjaan", "Apa beda せんせい dan きょうし?", "Sebut pekerjaan sendiri dengan きょうし. せんせい untuk menghormati orang lain."),
                q("Pekerjaan", "Apa beda かいしゃいん dan しゃいん?", "かいしゃいん berarti karyawan secara umum. しゃいん mengikuti nama perusahaan: IMCの しゃいん."),
                q("Pekerjaan", "Bagaimana mengatakan \"saya dokter\"?", "わたしは いしゃです。"),
                q("Negara", "Bagaimana menyebut kebangsaan?", "Nama negara + じん: インドネシアじん."),
                q("Negara", "Apa beda インドネシアじん dan インドネシアご?", "じん berarti orangnya, ご berarti bahasanya."),
                q("Negara", "Bagaimana mengatakan asal?", "インドネシアから きました。"),
                q("Umur", "Bagaimana menanyakan umur?", "なんさいですか。 Versi lebih sopan: おいくつですか。"),
                q("Umur", "Umur berapa yang bacaannya berubah?", "1 いっさい, 8 はっさい, 10 じゅっさい atau じっさい, 20 はたち."),
                q("Umur", "Bagaimana membaca 25 tahun?", "にじゅうごさい。"),
                q("Umur", "Bagaimana membaca 4, 7, dan 9 tahun?", "よんさい, ななさい, きゅうさい."),
                q("Umur", "Apakah sopan menanyakan umur?", "Hati-hati, terutama kepada orang yang baru dikenal.")
        );
    }

    private Sentence s(String japanese, String meaning) {
        return new Sentence(japanese, meaning);
    }

    private Question q(String category, String question, String answer) {
        return new Question(category, question, answer);
    }

    private QuizItem q(String prompt, String japanese, String correct,
                       String wrong1, String wrong2, String explanation) {
        return new QuizItem(prompt, japanese, correct, wrong1, wrong2, explanation);
    }
}