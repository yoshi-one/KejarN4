package org.example.kejarn4.service;
import java.util.*;
import java.util.regex.*;

public final class Romaji {
    private static final Map<String, String> TABLE = new HashMap<>();
    private static final Pattern WORD = Pattern.compile("[\\u3041-\\u309F]+|[\\u30A1-\\u30FA\\u30FC]+");
    private static final Pattern JAPANESE = Pattern.compile("[\\u3041-\\u30FF]+(?: [\\u3041-\\u30FF]+)*");

    static {
        String data = "あ a い i う u え e お o か ka き ki く ku け ke こ ko さ sa し shi す su せ se そ so "
                + "た ta ち chi つ tsu て te と to な na に ni ぬ nu ね ne の no は ha ひ hi ふ fu へ he ほ ho "
                + "ま ma み mi む mu め me も mo や ya ゆ yu よ yo ら ra り ri る ru れ re ろ ro わ wa を o ん n "
                + "が ga ぎ gi ぐ gu げ ge ご go ざ za じ ji ず zu ぜ ze ぞ zo だ da ぢ ji づ zu で de ど do "
                + "ば ba び bi ぶ bu べ be ぼ bo ぱ pa ぴ pi ぷ pu ぺ pe ぽ po "
                + "きゃ kya きゅ kyu きょ kyo しゃ sha しゅ shu しょ sho ちゃ cha ちゅ chu ちょ cho "
                + "にゃ nya にゅ nyu にょ nyo ひゃ hya ひゅ hyu ひょ hyo みゃ mya みゅ myu みょ myo "
                + "りゃ rya りゅ ryu りょ ryo ぎゃ gya ぎゅ gyu ぎょ gyo じゃ ja じゅ ju じょ jo "
                + "びゃ bya びゅ byu びょ byo ぴゃ pya ぴゅ pyu ぴょ pyo "
                + "てぃ ti でぃ di ふぁ fa ふぃ fi ふぇ fe ふぉ fo うぃ wi うぇ we うぉ wo しぇ she じぇ je ちぇ che";
        String[] parts = data.split(" ");
        for (int i = 0; i < parts.length; i += 2) {
            TABLE.put(parts[i], parts[i + 1]);
        }
    }

    private Romaji() {
    }

    /** Untuk teks yang seluruhnya bahasa Jepang. */
    public static String convert(String text) {
        // Kanji di dalam kurung tidak ikut dibaca ulang
        String source = text.replaceAll("（[^）]*[\\u4E00-\\u9FFF][^）]*）", "");
        Matcher matcher = WORD.matcher(source);
        StringBuilder result = new StringBuilder();
        int last = 0;
        while (matcher.find()) {
            result.append(source, last, matcher.start());
            if (!result.isEmpty() && Character.isLetterOrDigit(result.charAt(result.length() - 1))) {
                result.append(' ');
            }
            result.append(readWord(matcher.group()));
            last = matcher.end();
        }
        result.append(source.substring(last));

        return result.toString()
                .replace("。", ". ").replace("、", ", ").replace("？", "?")
                .replace("：", ": ").replace("／", " / ").replace("…", "... ")
                .replace("～", "~").replaceAll("\\s+", " ").trim();
    }

    /** Untuk teks Indonesia yang berisi sedikit bahasa Jepang. */
    public static String annotate(String text) {
        return JAPANESE.matcher(text).replaceAll(match ->
                Matcher.quoteReplacement(match.group() + " (" + convert(match.group()) + ")"));
    }

    private static String readWord(String word) {
        // Pisahkan partikel dan akhiran agar mudah dibaca
        String spaced = word
                .replaceAll("(?<=ます|ません|ました|でした)か$", " か")
                .replaceAll("へも$", " へ も")
                .replaceAll("(?<=しゃ|てつ|せん|ひこうき|ふね|えき|みせ|にわ|うち|どう|どこ)で$", " で")
                .replaceAll("(?<=ともだち|かぞく|だれ|かれ|かのじょ)と$", " と")
                .replaceAll("(?<=っか|つか|のか|たち|がつ|にち|ともだち)に$", " に")
                .replaceAll("(?<=.)です", " です")
                .replace("ですか", "です か")
                .replaceAll("(?<=.)では$", " では")
                .replaceAll("(?<=.)ください$", " ください")
                .replaceAll("(?<=.)じゃ$", " じゃ")
                .replaceAll("(?<=..)(から|まで)(?=$| です)", " $1")
                .replaceAll("(?<=じ|ふん|ぷん|はん|び)に$", " に")
                .replaceAll("(?<=び)と$", " と")
                .replaceAll("(?<=.)[はへを]$", " $0")
                .replaceAll("(?<=..)[のも]$", " $0")
                .replaceAll("(?<=..)の(?= です|じゃ| じゃ)", " の");

        List<String> words = new ArrayList<>();
        for (String part : spaced.split(" ")) {
            words.add(switch (part) {
                case "は" -> "wa";
                case "へ" -> "e";
                default -> readKana(part);
            });
        }
        return String.join(" ", words);
    }

    private static String readKana(String kana) {
        StringBuilder chars = new StringBuilder();
        for (char c : kana.toCharArray()) {
            // Katakana diubah dulu menjadi hiragana
            chars.append(c >= 'ァ' && c <= 'ヶ' ? (char) (c - 0x60) : c);
        }

        StringBuilder result = new StringBuilder();
        boolean doubleNext = false;
        for (int i = 0; i < chars.length(); i++) {
            char c = chars.charAt(i);
            if (c == 'っ') {
                doubleNext = true;
                continue;
            }
            if (c == 'ー') {
                if (!result.isEmpty()) {
                    result.append(result.charAt(result.length() - 1));
                }
                continue;
            }
            String romaji = null;
            if (i + 1 < chars.length()) {
                romaji = TABLE.get(chars.substring(i, i + 2));
                if (romaji != null) {
                    i++;
                }
            }
            if (romaji == null) {
                romaji = TABLE.getOrDefault(String.valueOf(c), String.valueOf(c));
            }
            // ん sebelum vokal atau y ditulis n' agar tidak salah baca
            if (!result.isEmpty() && result.charAt(result.length() - 1) == 'n'
                    && "aiueoy".indexOf(romaji.charAt(0)) >= 0) {
                result.append('\'');
            }
            if (doubleNext) {
                result.append(romaji.startsWith("ch") ? 't' : romaji.charAt(0));
                doubleNext = false;
            }
            result.append(romaji);
        }
        return result.toString();
    }
}