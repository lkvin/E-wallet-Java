package domain.tx;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public class WithdrawTransaction extends Transaction {
    private final String destinationRef;

    public WithdrawTransaction(
            String txId,
            Instant createdAt,
            BigDecimal amount,
            BigDecimal fee,
            String referenceNote,
            String destinationRef
    ) {
        super(txId, createdAt, amount, fee, referenceNote);
        this.destinationRef = Objects.requireNonNull(destinationRef, "destinationRef must not be null");
    }

    public String getDestinationRef() {
        return destinationRef;
    }
}
