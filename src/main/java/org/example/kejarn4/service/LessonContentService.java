package org.example.kejarn4.service;

import org.example.kejarn4.model.GrammarPoint;
import org.example.kejarn4.model.Sentence;

import java.util.List;

public class LessonContentService {

    public List<Sentence> getVocabulary(int lessonNumber) {
        if (lessonNumber != 1) return List.of();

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

    public List<GrammarPoint> getGrammarPoints(int lessonNumber) {
        if (lessonNumber != 1) return List.of();

        return List.of(
                new GrammarPoint("N1 は N2 です",
                        "Artinya \"N1 adalah N2\". は menandai topik dan dibaca \"wa\". "
                                + "です membuat kalimat terdengar sopan.",
                        List.of(s("わたしは がくせいです。", "Saya pelajar."),
                                s("サリさんは いしゃです。", "Sari dokter."))),
                new GrammarPoint("N1 は N2 じゃ ありません",
                        "Bentuk negatif です. じゃ dipakai dalam percakapan, では lebih resmi.",
                        List.of(s("わたしは せんせいじゃ ありません。", "Saya bukan guru."),
                                s("リナさんは がくせいでは ありません。", "Rina bukan pelajar."))),
                new GrammarPoint("N1 は N2 ですか",
                        "か menjadikan kalimat sebagai pertanyaan. Jawab dengan はい atau いいえ. "
                                + "Kata tanya seperti だれ diletakkan di posisi jawabannya.",
                        List.of(s("アリさんは エンジニアですか。 …はい、エンジニアです。",
                                        "Apakah Ali insinyur? …Ya, insinyur."),
                                s("あの かたは どなたですか。", "Siapa beliau?"),
                                s("ディアさんは なんさいですか。 …はたちです。",
                                        "Berapa umur Dia? …20 tahun. (はたち bacaan khusus)"))),
                new GrammarPoint("N も",
                        "Berarti \"juga\". も menggantikan は jika keterangannya sama.",
                        List.of(s("ブディさんは がくせいです。わたしも がくせいです。",
                                "Budi pelajar. Saya juga pelajar."))),
                new GrammarPoint("N1 の N2",
                        "の menghubungkan dua kata benda. Di sini N1 menunjukkan "
                                + "lembaga atau kelompok tempat N2 berada.",
                        List.of(s("わたしは だいがくの がくせいです。", "Saya mahasiswa universitas."),
                                s("あの ひとは びょういんの いしゃです。",
                                        "Orang itu dokter di rumah sakit."))),
                new GrammarPoint("～さん",
                        "Dipakai setelah nama orang lain, tidak untuk diri sendiri. "
                                + "Jika tahu namanya, さん lebih sopan daripada あなた.",
                        List.of(s("サリさんは かいしゃいんですか。",
                                "Apakah Sari karyawan perusahaan?")))
        );
    }

    public List<Sentence> getConversation(int lessonNumber) {
        if (lessonNumber != 1) return List.of();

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

    private Sentence s(String japanese, String meaning) {
        return new Sentence(japanese, meaning);
    }
}