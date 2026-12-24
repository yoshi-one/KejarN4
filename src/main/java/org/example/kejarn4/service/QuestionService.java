package org.example.kejarn4.service;

import org.example.kejarn4.model.Question;

import java.util.List;

public class QuestionService {

    public List<Question> getQuestions(int lessonNumber) {
        if (lessonNumber != 1) return List.of();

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

    private Question q(String category, String question, String answer) {
        return new Question(category, question, answer);
    }
}