package ws.its.ethix.islamic.profit;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Islamic profit-distribution engine.
 * Related: KAN-64 — rounding drift per SAMA Circular 41000047143.
 */
public class ProfitDistributionEngine {

    /**
     * BUG (KAN-64): rounds per-account first, then aggregates.
     * SAMA requires aggregate-first then round.
     */
    public BigDecimal distributeDaily(Iterable<Account> accounts) {
        BigDecimal total = BigDecimal.ZERO;
        for (Account a : accounts) {
            BigDecimal share = a.getBalance().multiply(a.getProfitRate())
                    .setScale(4, RoundingMode.HALF_EVEN);
            total = total.add(share);
        }
        return total.setScale(2, RoundingMode.HALF_EVEN);
    }
}

// touch for KAN-64
