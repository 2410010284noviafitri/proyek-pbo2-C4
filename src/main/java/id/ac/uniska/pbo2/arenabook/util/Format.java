package id.ac.uniska.pbo2.arenabook.util;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

public final class Format {
    private static final DateTimeFormatter TANGGAL =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter JAM =
            DateTimeFormatter.ofPattern("HH:mm");

    private Format() { }

    public static String tanggal(LocalDate t) {
        return TANGGAL.format(t);
    }

    public static LocalDate parseTanggal(String s) {
        return LocalDate.parse(s.trim(), TANGGAL);
    }

    public static String jam(LocalTime t) {
        return JAM.format(t);
    }

    public static LocalTime parseJam(String s) {
        return LocalTime.parse(s.trim(), JAM);
    }

    public static String rupiah(double nilai) {
        return "Rp" + NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID")).format(nilai);
    }
}
