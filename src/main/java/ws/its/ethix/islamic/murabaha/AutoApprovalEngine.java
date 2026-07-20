package ws.its.ethix.islamic.murabaha;

import java.math.BigDecimal;

/**
 * Murabaha auto-approval — release-ready.
 * Related: KAN-70 — up to SAR 50,000 auto-approve if DBR<=33%, Nitaqat=green, SIMAH>=720.
 */
public class AutoApprovalEngine {

    private static final BigDecimal LIMIT = new BigDecimal("50000.00");

    public Decision evaluate(MurabahaApplication app) {
        if (app.getAmount().compareTo(LIMIT) > 0) return Decision.manual();
        if (app.getDbr() > 0.33) return Decision.manual();
        if (!"green".equalsIgnoreCase(app.getNitaqatColour())) return Decision.manual();
        if (app.getSimahScore() < 720) return Decision.manual();
        return Decision.autoApproved();
    }
}

// touch for KAN-70
