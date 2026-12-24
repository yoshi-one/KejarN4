package org.example.kejarn4.service;

import org.example.kejarn4.model.QuizItem;

import java.util.ArrayList;
import java.util.List;

/** Bank soal. Bab 1 berisi 90 soal. */
public class QuizService {

    public List<QuizItem> getQuiz(int lessonNumber) {
        List<QuizItem> quiz = new ArrayList<>();
        if (lessonNumber != 1) {
            return quiz;
        }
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

    private QuizItem q(String prompt, String japanese, String correct,
                       String wrong1, String wrong2, String explanation) {
        return new QuizItem(prompt, japanese, correct, wrong1, wrong2, explanation);
    }
}