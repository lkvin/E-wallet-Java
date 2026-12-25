package domain.exception;

public class InsufficientFundsException extends RuntimeException {
    private final String accountId;

    public InsufficientFundsException(String accountId) {
        super("Insufficient funds in account: " + accountId);
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }
}
