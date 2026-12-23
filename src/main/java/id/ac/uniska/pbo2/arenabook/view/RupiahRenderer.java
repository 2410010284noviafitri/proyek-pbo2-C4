package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.util.Format;
import javax.swing.table.DefaultTableCellRenderer;

public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai == null ? "" : Format.rupiah(((Number) nilai).doubleValue()));
    }
}