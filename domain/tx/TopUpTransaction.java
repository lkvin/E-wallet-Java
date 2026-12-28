package domain.tx;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public class TopUpTransaction extends Transaction {
    private final String sourceRef;

    public TopUpTransaction(String txId, Instant createdAt, BigDecimal amount, BigDecimal fee, String referenceNote,String sourceRef){
        super(txId, createdAt, amount, fee, referenceNote);
        this.sourceRef = Objects.requireNonNull(sourceRef,"sourceRef must not be null");
    }

    public String getSourceRef(){
        return sourceRef;
    }

}
