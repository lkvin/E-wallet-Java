package domain.tx;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

import domain.Money;

public class Transaction {

    private final String txId;
    private final Instant createdAt;
    private final BigDecimal amount;
    private final BigDecimal fee;
    private final String referenceNote;
    private TransactionStatus status =  TransactionStatus.PENDING;

    protected Transaction(String txId, Instant createdAt, BigDecimal amount, BigDecimal fee, String referenceNote){
        this.txId = Objects.requireNonNull(txId,"txId must not be null");
        this.createdAt = Objects.requireNonNull(createdAt,"createdAt must not be null");
        this.amount = Money.requirePositive(amount, "amount");
        this.fee = Money.requireNonNegative(fee, "fee");
        this.referenceNote = referenceNote == null ? "":referenceNote;
    }
    
    public String getTxId() {
        return txId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public String getReferenceNote() {
        return referenceNote;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void markCompleted() {
        status = TransactionStatus.COMPLETED;
    }

    public void markFailed() {
        status = TransactionStatus.FAILED;
    }








}
