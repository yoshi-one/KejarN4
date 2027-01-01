package org.example.kejarn4.content;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Question;
import org.example.kejarn4.model.QuizItem;
import org.example.kejarn4.model.Sentence;

import java.util.ArrayList;
import java.util.List;

/** Seluruh isi Bab 5. */
public class Lesson05 implements LessonContent {

    private static final String[][] WORDS = {
            {"いきます", "pergi"}, {"きます", "datang"}, {"かえります", "pulang"},
            {"がっこう", "sekolah"}, {"スーパー", "pasar swalayan"}, {"えき", "stasiun"},
            {"ひこうき", "pesawat terbang"}, {"ふね", "kapal laut"}, {"でんしゃ", "kereta listrik"},
            {"ちかてつ", "kereta bawah tanah"}, {"しんかんせん", "Shinkansen (kereta cepat)"}, {"バス", "bus"},
            {"タクシー", "taksi"}, {"じてんしゃ", "sepeda"}, {"あるいて", "berjalan kaki"},
            {"ひと", "orang"}, {"ともだち", "teman"}, {"かれ", "dia (laki-laki)"},
            {"かのじょ", "dia (perempuan)"}, {"かぞく", "keluarga"}, {"ひとりで", "sendirian"},
            {"せんしゅう", "minggu lalu"}, {"こんしゅう", "minggu ini"}, {"らいしゅう", "minggu depan"},
            {"せんげつ", "bulan lalu"}, {"こんげつ", "bulan ini"}, {"らいげつ", "bulan depan"},
            {"きょねん", "tahun lalu"}, {"ことし", "tahun ini"}, {"らいねん", "tahun depan"},
            {"～ねん", "tahun ..."}, {"なんねん", "tahun berapa"}, {"～がつ", "bulan (nama bulan)"},
            {"なんがつ", "bulan apa"}, {"ついたち", "tanggal 1"}, {"ふつか", "tanggal 2, dua hari"},
            {"みっか", "tanggal 3, tiga hari"}, {"よっか", "tanggal 4, empat hari"},
            {"いつか", "tanggal 5, lima hari"}, {"むいか", "tanggal 6, enam hari"},
            {"なのか", "tanggal 7, tujuh hari"}, {"ようか", "tanggal 8, delapan hari"},
            {"ここのか", "tanggal 9, sembilan hari"}, {"とおか", "tanggal 10, sepuluh hari"},
            {"じゅうよっか", "tanggal 14, empat belas hari"}, {"はつか", "tanggal 20, dua puluh hari"},
            {"にじゅうよっか", "tanggal 24, dua puluh empat hari"}, {"～にち", "tanggal ..., ... hari"},
            {"なんにち", "tanggal berapa, berapa hari"}, {"いつ", "kapan"}, {"たんじょうび", "hari ulang tahun"},
            {"そうですね", "ya, betul"}, {"どうも ありがとう ございました", "terima kasih banyak (atas tadi)"},
            {"どう いたしまして", "sama-sama"}, {"～ばんせん", "peron nomor ..."}, {"つぎの", "yang berikutnya"},
            {"ふつう", "kereta biasa"}, {"きゅうこう", "ekspres"}, {"とっきゅう", "super ekspres"},
            {"こうしえん", "Koshien (kota dekat Osaka)"}, {"おおさかじょう", "Istana Osaka"}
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
                g("1. N (tempat) へ いきます／きます／かえります",
                        "ARTI\n"
                                + "Pergi, datang, atau pulang ke N.\n\n"
                                + "PARTIKEL へ\n"
                                + "Menunjukkan arah perpindahan. Sebagai partikel dibaca \"e\".\n\n"
                                + "TIGA KATA KERJA\n"
                                + "• いきます: menjauh dari tempat pembicara sekarang.\n"
                                + "• きます: menuju tempat pembicara sekarang.\n"
                                + "• かえります: kembali ke rumah, negara, atau tempat asal.\n\n"
                                + "PERBANDINGAN\n"
                                + "Di Indonesia, ketika berada di Jepang kita mengatakan にほんへ きました, "
                                + "bukan いきました.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "うちへ いきます untuk pulang ke rumah sendiri. Pakai かえります.",
                        s("あした とうきょうへ いきます。", "Besok saya pergi ke Tokyo."),
                        s("きょねん にほんへ きました。", "Tahun lalu saya datang ke Jepang."),
                        s("ろくじに うちへ かえります。", "Pukul 6 saya pulang ke rumah.")),
                g("2. どこ［へ］も ～ません／ませんでした",
                        "ARTI\n"
                                + "Tidak ke mana pun.\n\n"
                                + "RUMUS\n"
                                + "Kata tanya + も + bentuk negatif.\n\n"
                                + "BENTUK LAIN\n"
                                + "• どこも (atau どこへも): tidak ke mana-mana.\n"
                                + "• なにも: tidak apa pun.\n"
                                + "• だれも: tidak seorang pun.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "Kata kerjanya wajib negatif. どこも いきます salah.",
                        s("にちようびは どこへも いきませんでした。", "Hari Minggu saya tidak ke mana-mana."),
                        s("だれも きませんでした。", "Tidak ada yang datang.")),
                g("3. N (kendaraan) で いきます",
                        "FUNGSI\n"
                                + "で menandai alat atau cara: dengan, naik.\n\n"
                                + "PENGECUALIAN\n"
                                + "Jalan kaki: あるいて, tanpa で.\n\n"
                                + "TANYA\n"
                                + "なんで いきますか。 Agar tidak dikira \"kenapa\", bisa memakai なにで.\n\n"
                                + "PERBANDINGAN\n"
                                + "へ menunjukkan tujuan, で menunjukkan cara.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "あるいてで salah.",
                        s("でんしゃで がっこうへ いきます。", "Saya pergi ke sekolah naik kereta."),
                        s("えきから あるいて かえりました。", "Saya pulang jalan kaki dari stasiun.")),
                g("4. N (orang／hewan) と kata kerja",
                        "ARTI\n"
                                + "Melakukan sesuatu bersama N.\n\n"
                                + "SENDIRIAN\n"
                                + "Pakai ひとりで, tanpa と.\n\n"
                                + "PERBANDINGAN DENGAN BAB 4\n"
                                + "N1 と N2 berarti \"dan\". N と いきます berarti \"bersama N\".\n\n"
                                + "TANYA\n"
                                + "だれと いきますか。\n\n"
                                + "KESALAHAN UMUM\n"
                                + "ひとりと salah.",
                        s("かぞくと にほんへ きました。", "Saya datang ke Jepang bersama keluarga."),
                        s("ひとりで とうきょうへ いきます。", "Saya pergi ke Tokyo sendirian.")),
                g("5. いつ",
                        "ARTI\n"
                                + "Kapan.\n\n"
                                + "ATURAN\n"
                                + "いつ tidak diberi に.\n\n"
                                + "PERBANDINGAN\n"
                                + "いつ menanyakan waktu secara umum. なんじ, なんようび, なんがつ, なんにち "
                                + "menanyakan satuan tertentu, dan boleh diikuti に.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "いつに salah.",
                        s("いつ にほんへ きましたか。 …さんがつ はつかに きました。",
                                "Kapan datang ke Jepang? …20 Maret."),
                        s("たんじょうびは いつですか。", "Kapan ulang tahunmu?")),
                g("6. ～よ",
                        "FUNGSI\n"
                                + "Di akhir kalimat untuk memberi tahu hal yang belum diketahui lawan bicara, "
                                + "atau menekankan pendapat.\n\n"
                                + "PERBANDINGAN\n"
                                + "• よ: memberi informasi baru.\n"
                                + "• ね: meminta persetujuan.\n\n"
                                + "CATATAN\n"
                                + "Jika berlebihan bisa terdengar memaksa.",
                        s("つぎの ふつうですよ。", "Yang biasa, kereta berikutnya.")),
                g("7. そうですね",
                        "ARTI\n"
                                + "Ya, betul. Dipakai saat setuju dengan lawan bicara.\n\n"
                                + "PERBANDINGAN\n"
                                + "• そうですね: setuju atas hal yang sudah diketahui.\n"
                                + "• そうですか: menerima informasi baru.\n"
                                + "• そうです: membenarkan pertanyaan.",
                        s("あしたは にちようびですね。 …そうですね。", "Besok hari Minggu, ya. …Iya, betul.")),
                g("8. Bulan dan tanggal",
                        "BULAN\n"
                                + "Angka + がつ. Khusus: しがつ (April), しちがつ (Juli), くがつ (September).\n\n"
                                + "TANGGAL\n"
                                + "Tanggal 1 sampai 10, 14, 20, dan 24 punya bacaan khusus. "
                                + "Lainnya angka + にち.\n\n"
                                + "URUTAN\n"
                                + "Tahun, bulan, lalu tanggal.\n\n"
                                + "KESALAHAN UMUM\n"
                                + "Tertukar antara よっか (4) dan ようか (8).",
                        s("しがつ ついたち", "1 April"),
                        s("くがつ はつか", "20 September"),
                        s("じゅういちがつ じゅうしちにち", "17 November"))
        );
    }

    @Override
    public List<Sentence> conversation() {
        return List.of(
                s("サリ：にちようび どこへ いきましたか。", "Hari Minggu pergi ke mana?"),
                s("たなか：どこも いきませんでした。", "Saya tidak ke mana-mana."),
                s("サリ：そうですか。らいしゅうは やすみですね。", "Begitu. Minggu depan libur, ya."),
                s("たなか：そうですね。", "Iya, betul."),
                s("サリ：いつ おおさかじょうへ いきますか。", "Kapan pergi ke Istana Osaka?"),
                s("たなか：どようびに かぞくと いきます。", "Hari Sabtu, bersama keluarga."),
                s("サリ：なんで いきますか。", "Naik apa?"),
                s("たなか：でんしゃで いきます。ごごは バスで かえりますよ。",
                        "Naik kereta. Sorenya saya pulang naik bus, lho."));
    }

    @Override
    public List<QuizItem> quiz() {
        List<QuizItem> quiz = new ArrayList<>();
        // Kosakata: setiap kata diuji satu kali
        for (int i = 0; i < WORDS.length; i++) {
            String[] word = WORDS[i];
            quiz.add(q("Apa artinya?", word[0], word[1],
                    WORDS[(i + 11) % WORDS.length][1], WORDS[(i + 29) % WORDS.length][1],
                    word[0] + " berarti " + word[1] + "."));
        }
        // Arah dan kata kerja: 16 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "がっこう ___ いきます。", "へ", "で", "と"},
                {"Isi bagian kosong.", "にほん ___ きました。", "へ", "を", "と"},
                {"Pulang ke rumah sendiri:", "うちへ ___ 。", "かえります", "いきます", "きます"},
                {"Anda di Jepang dan bercerita tentang kedatangan:", "きょねん にほんへ ___ 。", "きました", "いきました", "きます"},
                {"Pergi ke tempat lain besok:", "あした ぎんこうへ ___ 。", "いきます", "いきました", "きました"},
                {"Partikel へ dibaca:", "", "え", "へ", "べ"},
                {"Bentuk lampau:", "いきます", "いきました", "いきません", "いきませんでした"},
                {"Bentuk negatif:", "かえります", "かえりません", "かえりました", "かえりませんでした"},
                {"Bentuk lampau negatif:", "きます", "きませんでした", "きません", "きました"},
                {"\"Saya tidak pergi ke mana pun.\"", "", "どこへも いきません。", "どこへも いきます。", "どこへ いきません。"},
                {"\"Tidak ada yang datang.\"", "", "だれも きませんでした。", "だれも きました。", "だれと きませんでした。"},
                {"\"Tidak ada seorang pun\" memakai:", "", "だれも", "だれと", "だれで"},
                {"Jawaban yang tepat:", "どこへ いきますか。", "スーパーへ いきます。", "スーパーで いきます。", "スーパーと いきます。"},
                {"Tidak pergi:", "にちようび どこへ いきましたか。", "どこも いきませんでした。", "どこも いきました。", "どこへ いきません。"},
                {"Menanyakan tujuan:", "", "どこへ いきますか。", "どこで いきますか。", "いつへ いきますか。"},
                {"\"Pukul 6 saya pulang.\"", "", "ろくじに かえります。", "ろくじへ かえります。", "ろくじで かえります。"}
        }, "へ menunjukkan arah. Kata tanya + も diikuti bentuk negatif.");
        // Kendaraan, teman, dan waktu: 20 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "バス ___ いきます。", "で", "へ", "と"},
                {"Isi bagian kosong.", "ともだち ___ いきます。", "と", "で", "を"},
                {"Isi bagian kosong.", "タクシー ___ かえりました。", "で", "へ", "も"},
                {"Isi bagian kosong.", "かぞく ___ きました。", "と", "で", "へ"},
                {"\"Jalan kaki pulang.\"", "", "あるいて かえります。", "あるいてで かえります。", "あるいてと かえります。"},
                {"\"Pergi sendirian.\"", "", "ひとりで いきます。", "ひとりと いきます。", "ひとりへ いきます。"},
                {"Menanyakan kendaraan:", "", "なんで いきますか。", "なんと いきますか。", "なんへ いきますか。"},
                {"Menanyakan teman pergi:", "", "だれと いきますか。", "だれで いきますか。", "だれへ いきますか。"},
                {"Menanyakan waktu secara umum:", "", "いつ いきますか。", "いつに いきますか。", "いつで いきますか。"},
                {"Jawaban yang tepat:", "なんで きましたか。", "でんしゃで きました。", "ともだちと きました。", "きのう きました。"},
                {"Jawaban yang tepat:", "だれと きましたか。", "かのじょと きました。", "ふねで きました。", "えきへ きました。"},
                {"Jawaban yang tepat:", "いつ きましたか。", "せんしゅう きました。", "ひとりで きました。", "ひこうきで きました。"},
                {"Pilih yang benar:", "", "らいねん いきます。", "らいねんに いきます。", "らいねんへ いきます。"},
                {"Pilih yang benar:", "", "せんげつ かえりました。", "せんげつに かえりました。", "せんげつで かえりました。"},
                {"Memberi tahu informasi baru:", "", "つぎの でんしゃですよ。", "つぎの でんしゃですか。", "つぎの でんしゃですね。"},
                {"Setuju dengan \"besok libur, ya\":", "あしたは やすみですね。", "そうですね。", "そうですか。", "どう いたしまして。"},
                {"Menerima informasi baru:", "この でんしゃは こうしえんへ いきませんよ。", "そうですか。", "どう いたしまして。", "いつですか。"},
                {"Membalas terima kasih:", "どうも ありがとう ございました。", "どう いたしまして。", "そうですね。", "いらっしゃいませ。"},
                {"Kereta yang berhenti di setiap stasiun:", "", "ふつう", "とっきゅう", "きゅうこう"},
                {"\"Peron nomor 5\":", "", "ごばんせん", "ごばんごう", "ごがつせん"}
        }, "で cara, と bersama, いつ tanpa に.");
        // Bulan dan tanggal: 24 soal
        add(quiz, new String[][]{
                {"April:", "", "しがつ", "よんがつ", "よがつ"}, {"Juli:", "", "しちがつ", "なながつ", "なのがつ"},
                {"September:", "", "くがつ", "きゅうがつ", "ここのがつ"}, {"Januari:", "", "いちがつ", "ひとがつ", "ついがつ"},
                {"Tanggal 1:", "", "ついたち", "いちにち", "ひとか"}, {"Tanggal 2:", "", "ふつか", "ににち", "ふたか"},
                {"Tanggal 3:", "", "みっか", "さんにち", "よっか"}, {"Tanggal 4:", "", "よっか", "ようか", "よんにち"},
                {"Tanggal 5:", "", "いつか", "ごにち", "むいか"}, {"Tanggal 6:", "", "むいか", "ろくにち", "みっか"},
                {"Tanggal 7:", "", "なのか", "しちか", "ここのか"}, {"Tanggal 8:", "", "ようか", "よっか", "はちにち"},
                {"Tanggal 9:", "", "ここのか", "くにち", "なのか"}, {"Tanggal 10:", "", "とおか", "じゅうにち", "はつか"},
                {"Tanggal 14:", "", "じゅうよっか", "じゅうようか", "じゅうよんにち"},
                {"Tanggal 17:", "", "じゅうしちにち", "じゅうなのか", "じゅうしちか"},
                {"Tanggal 20:", "", "はつか", "にじゅうにち", "とおか"},
                {"Tanggal 24:", "", "にじゅうよっか", "にじゅうようか", "にじゅうよんか"},
                {"Menanyakan bulan:", "", "なんがつですか。", "なんにちですか。", "なんねんですか。"},
                {"Menanyakan tanggal:", "", "なんにちですか。", "なんようびですか。", "なんがつですか。"},
                {"\"3 Maret\":", "", "さんがつ みっか", "みっか さんがつ", "さんがつ よっか"},
                {"Urutan penulisan tanggal Jepang:", "", "tahun, bulan, tanggal", "tanggal, bulan, tahun", "bulan, tanggal, tahun"},
                {"\"Ulang tahun saya 8 Juni.\"", "", "たんじょうびは ろくがつ ようかです。", "たんじょうびは ろくがつ よっかです。", "たんじょうびは はちがつ むいかです。"},
                {"Jawaban yang tepat:", "たんじょうびは いつですか。", "ごがつ いつかです。", "ごじです。", "ごばんせんです。"}
        }, "Hafalkan bacaan khusus bulan dan tanggal.");
        // Tambahan どこも, よ, そうですね: 15 soal
        add(quiz, new String[][]{
                {"Isi bagian kosong.", "どこ ___ いきません。", "も", "で", "と"},
                {"Isi bagian kosong.", "だれ ___ きませんでした。", "も", "へ", "で"},
                {"Lengkapi:", "きのうは どこも ___ 。", "いきませんでした", "いきました", "いきます"},
                {"\"Besok saya tidak ke mana-mana.\"", "", "あした どこも いきません。", "あした どこも いきます。", "あした どこも いきませんでした。"},
                {"\"Kemarin tidak ada yang datang.\"", "", "きのう だれも きませんでした。", "きのう だれも きません。", "きのう だれと きませんでした。"},
                {"Lawan bicara belum tahu kereta itu ekspres:", "", "きゅうこうですよ。", "きゅうこうですか。", "きゅうこうですね。"},
                {"Lengkapi:", "この でんしゃは こうしえんへ いきます ___ 。 (memberi tahu)", "よ", "か", "も"},
                {"Fungsi よ:", "", "memberi informasi baru", "menanyakan pilihan", "menyatakan milik"},
                {"Fungsi ね:", "", "meminta persetujuan", "memberi informasi baru", "menandai kendaraan"},
                {"Tanggapan setuju:", "きょうは どようびですね。", "そうですね。", "そうですか。", "ちがいますか。"},
                {"Tanggapan atas informasi baru:", "たなかさんは きょねん きましたよ。", "そうですか。", "どう いたしまして。", "いいえ、いきません。"},
                {"Tanggapan setuju:", "らいしゅうは やすみですね。", "そうですね。", "いつですか。", "どこへも。"},
                {"Arti そうですね:", "", "ya, betul (setuju)", "oh, begitu (baru tahu)", "bukan begitu"},
                {"Menjawab pertanyaan:", "あの でんしゃは こうしえんへ いきますか。", "いいえ、いきません。つぎの ふつうですよ。", "はい、いきません。", "いいえ、いきます。"},
                {"Menjawab \"tidak ke mana-mana\":", "やすみに どこへ いきますか。", "どこも いきません。", "どこへ いきません。", "どこも いきます。"}
        }, "Kata tanya + も diikuti negatif. よ memberi tahu, ね meminta persetujuan.");
        return quiz;
    }

    @Override
    public List<Question> questions() {
        return List.of(
                a("Partikel", "Kenapa へ dibaca e?", "Sebagai partikel arah dibaca e. Di dalam kata dibaca he."),
                a("Partikel", "Apa beda へ dan で?", "へ tujuan atau arah, で cara atau alat."),
                a("Partikel", "Apa saja arti と sejauh ini?", "\"Dan\" di antara benda, dan \"bersama\" sebelum kata kerja."),
                a("Partikel", "Bolehkah へ dihilangkan pada どこも?", "Boleh. どこも dan どこへも sama."),
                a("Partikel", "Kenapa いつ tidak memakai に?", "いつ bukan titik waktu yang berangka."),
                a("Kata kerja", "Apa beda いきます dan きます?", "いきます menjauh, きます mendekat ke posisi pembicara."),
                a("Kata kerja", "Kapan memakai かえります?", "Saat kembali ke rumah atau negara asal."),
                a("Kata kerja", "Apa bentuk lampau きます?", "きました. Negatifnya きませんでした."),
                a("Kendaraan", "Bagaimana mengatakan jalan kaki?", "あるいて, tanpa で."),
                a("Kendaraan", "Apa beda なんで dan なにで?", "Keduanya bisa berarti naik apa. なんで juga berarti kenapa, なにで lebih jelas."),
                a("Kendaraan", "Apa beda でんしゃ, ちかてつ, dan しんかんせん?", "でんしゃ kereta listrik, ちかてつ kereta bawah tanah, しんかんせん kereta cepat."),
                a("Kendaraan", "Apa beda ふつう, きゅうこう, dan とっきゅう?", "Jumlah perhentiannya: ふつう paling banyak, とっきゅう paling sedikit."),
                a("Waktu", "Apa beda よっか dan ようか?", "よっか tanggal 4, ようか tanggal 8."),
                a("Waktu", "Apakah ふつか berarti dua hari juga?", "Ya. Bisa tanggal 2 atau lama dua hari."),
                a("Waktu", "Apakah ついたち bisa berarti satu hari?", "Tidak. Lama satu hari dibaca いちにち."),
                a("Waktu", "Bagaimana membaca tanggal 19?", "じゅうくにち."),
                a("Waktu", "Apa beda せんしゅう dan せんげつ?", "せんしゅう minggu lalu, せんげつ bulan lalu."),
                a("Waktu", "Apakah らいしゅう memakai に?", "Tidak."),
                a("Ungkapan", "Apa beda そうですね dan そうですか?", "そうですね setuju, そうですか menerima informasi baru."),
                a("Ungkapan", "Kapan memakai ございました?", "Untuk berterima kasih atas bantuan yang sudah selesai."),
                a("Ungkapan", "Apa beda よ dan ね?", "よ memberi tahu, ね meminta persetujuan."),
                a("Ungkapan", "Apa beda かれ dan かのじょ?", "かれ untuk laki-laki, かのじょ untuk perempuan. Keduanya juga bisa berarti pacar."),
                a("Ungkapan", "Bagaimana bertanya apakah kereta ini menuju suatu tempat?", "この でんしゃは こうしえんへ いきますか。")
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