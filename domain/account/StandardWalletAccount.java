package domain.account;

import java.math.BigDecimal;
import java.util.Currency;

import domain.Money;

public class StandardWalletAccount extends WalleAccount {
    private static final BigDecimal DEFAULT_DIALY_LIMIT = new BigDecimal("10000");
    private static final BigDecimal Flat_TRANSFER_FEE = new BigDecimal("1.5");


    protected StandardWalletAccount(String accountId, String ownerName, Currency currency, BigDecimal initialBalance) {
        super(accountId, ownerName, currency, initialBalance);
    }

    @Override
    public BigDecimal calculateTransferFee(BigDecimal amount) {
        return Money.scaleForCurrency(BigDecimal.ZERO, getCurrency());
    }

    @Override
    public BigDecimal calculateWithdrawalFee(BigDecimal amount) {
        Money.requirePositive(amount, "amount");
        return Money.scaleForCurrency(Flat_TRANSFER_FEE,getCurrency());
    }

    @Override
    public BigDecimal getDialyTransferLimit() {
        return Money.scaleForCurrency(DEFAULT_DIALY_LIMIT, getCurrency());
    }

}
