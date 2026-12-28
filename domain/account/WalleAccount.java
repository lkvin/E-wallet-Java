package domain.account;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;
import domain.Money;
import domain.exception.InsufficientFundsException;

public abstract class WalleAccount {
    private final String accountId;
    private final String ownerName;
    private final Currency currency;
    private AccountStatus status = AccountStatus.ACTIVE;
    private BigDecimal balance = BigDecimal.ZERO;

    //Constructor
    protected WalleAccount(String accountId, String ownerName,Currency currency, BigDecimal initialBalance){
        this.accountId = Objects.requireNonNull(accountId);
        this.ownerName = Objects.requireNonNull(ownerName);
        this.currency = Objects.requireNonNull(currency);
        this.balance = Money.requirePositive(balance,"balance");
    }

  
    
    private void requireActive(){
        if (status != AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account "+ accountId+" is "+ status);
        }
    }
    //Money out
    public final void debit(BigDecimal amount, BigDecimal fee){
        requireActive();
        BigDecimal total = Money.requirePositive(amount,"total").add(Money.requireNonNegative(fee,"fee"));
        if (balance.compareTo(total)<0){
            throw new InsufficientFundsException(accountId);
        }
        balance.subtract(total);
        onAfterDebit(total);
    }
    //Money in
    public final void credit(BigDecimal amount){
        requireActive();
        balance = balance.add(Money.requirePositive(amount,"balance"));

    }

    public AccountStatus getAccountStatus () {
        return status;
    }
    public void getAccountDetail () {
        System.out.println("Account ID  :"+ accountId);
        System.out.println("Holder name :"+ ownerName);
        System.out.println("Status      :"+ status);
        System.out.println("Currency    :"+ currency);
        System.out.println("Balance     :"+ balance);
    }


    protected void onAfterDebit(BigDecimal totalDebited){}
    protected void onAfterCredit(BigDecimal credited){}

    public abstract BigDecimal calculateTransferFee(BigDecimal amount);
    public abstract BigDecimal calculateWithdrawalFee(BigDecimal amount);
    public abstract BigDecimal getDialyTransferLimit();

    public String getAccountId() {
        return accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public Currency getCurrency() {
        return currency;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void freeze() {
        if (status == AccountStatus.CLOSED) {
            throw new IllegalStateException("Cannot freeze a closed account: " + accountId);
        }
        status = AccountStatus.FROZEN;
    }

    public void activate() {
        if (status == AccountStatus.CLOSED) {
            throw new IllegalStateException("Cannot activate a closed account: " + accountId);
        }
        status = AccountStatus.ACTIVE;
    }

    public void close() {
        status = AccountStatus.CLOSED;
    }

    public static BigDecimal scaleForCurrency(BigDecimal value, Currency currency) {
        Objects.requireNonNull(value, "value must not be null");
        Objects.requireNonNull(currency, "currency must not be null");
        int digits = currency.getDefaultFractionDigits();
        if (digits < 0) {
            return value;
        }
        return value.setScale(digits, RoundingMode.HALF_UP);
    }



}
