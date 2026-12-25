package id.ac.uniska.pbo2.arenabook.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.TableModel;

public final class EksporCsv {

    private EksporCsv() {
    }

    public static void tulis(TableModel model, Path file) throws IOException {
        StringBuilder isi = new StringBuilder("\uFEFF");
        for (int b = -1; b < model.getRowCount(); b++) {
            List<String> sel = new ArrayList<>();
            for (int k = 0; k < model.getColumnCount(); k++) {
                sel.add(sel(b < 0 ? model.getColumnName(k) : model.getValueAt(b, k)));
            }
            isi.append(String.join(";", sel)).append("\r\n");
        }
        Files.writeString(file, isi.toString(), StandardCharsets.UTF_8);
    }

    static String sel(Object nilai) {
        String teks = nilai == null ? "" : nilai.toString();
        if (teks.contains(";") || teks.contains("\"") || teks.contains("\n")) {
            return "\"" + teks.replace("\"", "\"\"") + "\"";
        }
        return teks;
    }
}