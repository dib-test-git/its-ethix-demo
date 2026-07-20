package ws.its.ethix.core.statements;

import java.util.Locale;

/**
 * Statement PDF renderer.
 * Related: KAN-62 — Arabic RTL column-order bug.
 */
public class StatementPdfRenderer {

    public byte[] render(Statement s, Locale locale) {
        boolean rtl = locale.getLanguage().equals("ar");

        // Text direction is flipped based on locale — correct.
        setTextDirection(rtl ? "rtl" : "ltr");

        // BUG (KAN-62): Table columns are always rendered left-to-right,
        // even in RTL locales. Debit column ends up on the left, but Arabic
        // banking convention places debit on the right.
        String[] columns = {"Date", "Description", "Debit", "Credit", "Balance"};
        renderTable(columns, s.getRows());

        return finalize();
    }

    // helpers stubbed for demo
    private void setTextDirection(String dir) {}
    private void renderTable(String[] cols, Object rows) {}
    private byte[] finalize() { return new byte[0]; }
}

// touch for KAN-71
