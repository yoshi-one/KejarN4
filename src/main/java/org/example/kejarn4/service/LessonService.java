package org.example.kejarn4.service;

import org.example.kejarn4.model.Lesson;

import java.util.List;

public class LessonService {

    public List<Lesson> getLessons() {
        return List.of(
                new Lesson(1, "Memperkenalkan diri", "～は～です, ～も, ～の"),
                new Lesson(2, "Menunjuk benda", "これ/それ/あれ, この～"),
                new Lesson(3, "Menunjuk tempat", "ここ/そこ/あそこ"),
                new Lesson(4, "Jam dan kegiatan harian", "～ます, から～まで"),
                new Lesson(5, "Bepergian", "へ行きます, で, と"),
                new Lesson(6, "Kegiatan dan ajakan", "を, ～ませんか, ～ましょう"),
                new Lesson(7, "Alat, memberi dan menerima", "で, あげます, もらいます"),
                new Lesson(8, "Kata sifat", "Kata sifat い dan な"),
                new Lesson(9, "Kesukaan, kemampuan, alasan", "が好きです, ～から"),
                new Lesson(10, "Keberadaan dan posisi", "あります, います"),
                new Lesson(11, "Jumlah dan lama waktu", "Kata bantu bilangan"),
                new Lesson(12, "Bentuk lampau dan perbandingan", "より, いちばん"),
                new Lesson(13, "Keinginan dan tujuan", "ほしい, ～たい"),
                new Lesson(14, "Bentuk て: permintaan", "～てください, ～ています"),
                new Lesson(15, "Izin dan larangan", "～てもいい, ～てはいけません"),
                new Lesson(16, "Menghubungkan kalimat", "～て, ～てから"),
                new Lesson(17, "Bentuk ない", "～ないでください, ～なければなりません"),
                new Lesson(18, "Bentuk kamus", "～ことができます, まえに"),
                new Lesson(19, "Bentuk た", "～たことがあります, ～たり"),
                new Lesson(20, "Gaya bahasa biasa", "Bentuk biasa"),
                new Lesson(21, "Pendapat dan kutipan", "と思います, と言います"),
                new Lesson(22, "Kalimat penjelas kata benda", "Anak kalimat + kata benda"),
                new Lesson(23, "Waktu dan syarat pasti", "～とき, ～と"),
                new Lesson(24, "Memberi dan menerima bantuan", "～てあげます, ～てもらいます, ～てくれます"),
                new Lesson(25, "Pengandaian", "～たら, ～ても")
        );
    }
}

