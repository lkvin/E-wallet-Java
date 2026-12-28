package domain.tx;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public class TransferTransaction extends Transaction {
    private final String sourceAccountId;
    private final String targetAccountId;

    public TransferTransaction(
            String txId,
            Instant createdAt,
            BigDecimal amount,
            BigDecimal fee,
            String referenceNote,
            String sourceAccountId,
            String targetAccountId
    ) {
        super(txId, createdAt, amount, fee, referenceNote);
        this.sourceAccountId = Objects.requireNonNull(sourceAccountId, "sourceAccountId must not be null");
        this.targetAccountId = Objects.requireNonNull(targetAccountId, "targetAccountId must not be null");
    }

    public String getSourceAccountId() {
        return sourceAccountId;
    }

    public String getTargetAccountId() {
        return targetAccountId;
    }
}
