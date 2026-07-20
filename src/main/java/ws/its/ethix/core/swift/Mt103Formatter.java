package ws.its.ethix.core.swift;

/**
 * MT103 outbound formatter for correspondent-banking payments.
 * Related: KAN-60 — MUR field regression.
 */
public class Mt103Formatter {

    public String format(PaymentInstruction pi) {
        StringBuilder sb = new StringBuilder();
        sb.append(":20:").append(pi.getTxnRef()).append("\n");
        sb.append(":23B:").append(pi.getBankOpCode()).append("\n");
        sb.append(":32A:").append(pi.getValueDate()).append(pi.getCurrency()).append(pi.getAmount()).append("\n");
        sb.append(":50K:").append(pi.getOrderingCustomer()).append("\n");
        sb.append(":59:").append(pi.getBeneficiary()).append("\n");
        sb.append(":70:").append(pi.getRemittance()).append("\n");
        sb.append(":71A:").append(pi.getChargeCode()).append("\n");
        // TODO KAN-60: MUR field must be populated from pi.getMur()
        // Currently omitted — Standard Chartered NY rejects acks without MUR.
        return sb.toString();
    }
}

// touch for KAN-60
