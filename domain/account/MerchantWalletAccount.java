package domain.account;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

import domain.Money;

public class MerchantWalletAccount extends WalleAccount {
    private static final BigDecimal DEFAULT_DIALY_LIMIT = new BigDecimal("50000.00");

    private final String businessName;
    private final String settlementBankAccount;
    private final BigDecimal feeRate;
    private BigDecimal pendingSettlement;

    public  MerchantWalletAccount(String accountId, String ownerName, Currency currency, BigDecimal initialBalance, 
                                    String businessName, String settlementBankAccount, BigDecimal feeRate) {
        super(accountId, ownerName, currency, initialBalance);
        this.businessName = Objects.requireNonNull(businessName,"businessName must not be null");
        this.settlementBankAccount = Objects.requireNonNull(settlementBankAccount,"SettlementBankAccount must not be null");
        this.feeRate = Money.requireNonNegative(feeRate, "feeRate");
        this.pendingSettlement = Money.scaleForCurrency(BigDecimal.ZERO, currency);

    }

    public String getBusinessName() {
        return businessName;
    }

    public String getSettlementBankAccount() {
        return settlementBankAccount;
    }

    public BigDecimal getFeeRate() {
        return feeRate;
    }

    public BigDecimal getPendingSettlement() {
        return pendingSettlement;
    }

    @Override
    public BigDecimal calculateTransferFee(BigDecimal amount) {
        Money.requirePositive(amount, "amount");
        return  Money.scaleForCurrency(amount.multiply(feeRate), getCurrency());
    }

    @Override
    public BigDecimal calculateWithdrawalFee(BigDecimal amount) {
        Money.requirePositive(amount, "amount");
        return Money.scaleForCurrency(BigDecimal.ZERO, getCurrency());
    }

    @Override
    public BigDecimal getDialyTransferLimit() {
        return Money.scaleForCurrency(DEFAULT_DIALY_LIMIT, getCurrency());
    }

}
