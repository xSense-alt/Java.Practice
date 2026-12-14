package semester1.homework;

interface CashbackCapable {
    double MAX_CASHBACK_UAH = 500.0;

    double getCashbackRate();

    default double calculateCashback(double baseAmount) {
        return Math.min(MAX_CASHBACK_UAH, baseAmount * getCashbackRate());
    }
}

interface Refundable {
    boolean requestRefund(String reason);

    boolean isRefunded();
}

interface BlockchainVerifiable {
    String getTxHash();

    int getConfirmations();

    default boolean isFinalized() {
        return getConfirmations() >= 12;
    }
}

abstract class AbstractPaymentTransaction {
    private final String txId;
    private final double baseAmountUah;
    private boolean processed;

    public AbstractPaymentTransaction(String txId, double baseAmountUah) {
        this.txId = txId;
        this.baseAmountUah = baseAmountUah;
        this.processed = false;
    }

    public String getTxId() {
        return txId;
    }

    public double getBaseAmountUah() {
        return baseAmountUah;
    }

    public boolean isProcessed() {
        return processed;
    }

    public abstract double calculateFee();

    public abstract String getPaymentChannel();

    public final boolean process() {
        if (baseAmountUah <= 0 || processed) {
            return false;
        }

        processed = true;
        return true;
    }

    public final double getTotalCharged() {
        return baseAmountUah + calculateFee();
    }
}

class PremiumCardPayment extends AbstractPaymentTransaction
        implements CashbackCapable, Refundable {
    private final String maskedPan;
    private boolean refunded;

    public PremiumCardPayment(String txId, double amount, String maskedPan) {
        super(txId, amount);
        this.maskedPan = maskedPan;
        this.refunded = false;
    }

    @Override
    public double calculateFee() {
        return getBaseAmountUah() * 0.01;
    }

    @Override
    public String getPaymentChannel() {
        return "Visa Infinite";
    }

    @Override
    public double getCashbackRate() {
        return 0.03;
    }

    @Override
    public boolean requestRefund(String reason) {
        if (!isProcessed() || refunded) {
            return false;
        }

        refunded = true;
        System.out.printf("    Причина: %s%n", reason);
        return true;
    }

    @Override
    public boolean isRefunded() {
        return refunded;
    }

    public String getMaskedPan() {
        return maskedPan;
    }
}

class CryptoUsdtPayment extends AbstractPaymentTransaction
        implements CashbackCapable, BlockchainVerifiable {
    private final String txHash;
    private final int confirmations;

    public CryptoUsdtPayment(String txId, double amount, String txHash, int confirmations) {
        super(txId, amount);
        this.txHash = txHash;
        this.confirmations = confirmations;
    }

    @Override
    public double calculateFee() {
        return 40.0;
    }

    @Override
    public String getPaymentChannel() {
        return "USDT TRC-20";
    }

    @Override
    public double getCashbackRate() {
        return 0.01;
    }

    @Override
    public String getTxHash() {
        return txHash;
    }

    @Override
    public int getConfirmations() {
        return confirmations;
    }
}

final class TaxTreasuryPayment extends AbstractPaymentTransaction implements Refundable {
    private final String taxCode;
    private boolean refunded;

    public TaxTreasuryPayment(String txId, double amount, String taxCode) {
        super(txId, amount);
        this.taxCode = taxCode;
        this.refunded = false;
    }

    @Override
    public double calculateFee() {
        return 0.0;
    }

    @Override
    public String getPaymentChannel() {
        return "ДержКазначейство";
    }

    @Override
    public boolean requestRefund(String reason) {
        if (!isProcessed() || refunded) {
            return false;
        }

        refunded = true;
        System.out.printf("    Причина: %s (код платежу %s)%n", reason, taxCode);
        return true;
    }

    @Override
    public boolean isRefunded() {
        return refunded;
    }
}

public class Homework_10_Task_2 {

    public static void auditPayments(AbstractPaymentTransaction[] ledger) {
        double totalTurnover = 0;
        double totalFees = 0;
        double totalCashback = 0;

        System.out.println("[1. ПРОВЕДЕННЯ ПАКЕТУ ТРАНЗАКЦІЙ (final process())]:");

        for (AbstractPaymentTransaction tx : ledger) {
            if (tx.process()) {
                totalTurnover += tx.getBaseAmountUah();
                totalFees += tx.calculateFee();

                System.out.printf("  [OK] [%s | %s] Сума: %.2f грн | Комісія: %.2f грн | Всього: %.2f грн%n",
                        tx.getTxId(), tx.getPaymentChannel(), tx.getBaseAmountUah(),
                        tx.calculateFee(), tx.getTotalCharged());
            } else {
                System.out.printf("  [ERROR] [%s] Платіж не проведено.%n", tx.getTxId());
            }
        }

        System.out.println("\n[2. АВТОМАТИЧНИЙ АУДИТ МОЖЛИВОСТЕЙ (Pattern Matching instanceof)]:");

        for (AbstractPaymentTransaction tx : ledger) {
            if (!tx.isProcessed()) {
                continue;
            }

            if (tx instanceof CashbackCapable cashbackPayment) {
                double cashback = cashbackPayment.calculateCashback(tx.getBaseAmountUah());
                totalCashback += cashback;

                System.out.printf("  [CashbackCapable] %s: ставка %.0f%% -> нараховано %.2f грн%n",
                        tx.getTxId(), cashbackPayment.getCashbackRate() * 100, cashback);
            }

            if (tx instanceof BlockchainVerifiable blockchainPayment) {
                System.out.printf("  [BlockchainVerifiable] %s: Hash=%s, Підтверджень=%d (Finalized: %s)%n",
                        tx.getTxId(), blockchainPayment.getTxHash(),
                        blockchainPayment.getConfirmations(), blockchainPayment.isFinalized());
            }

            if (tx instanceof Refundable refundablePayment) {
                String reason = "Тестове повернення коштів";
                boolean success = refundablePayment.requestRefund(reason);

                System.out.printf("  [Refundable] Спроба повернення %s: %s%n",
                        tx.getTxId(), success ? "УСПІШНО ПОВЕРНЕНО!" : "ВІДМОВЛЕНО");
            }
        }

        System.out.println("\n[ПІДСУМКОВИЙ ЗВІТ ШЛЮЗУ]:");
        System.out.printf("  Сумарний базовий оборот:   %.2f грн%n", totalTurnover);
        System.out.printf("  Сумарна комісія шлюзу:     %.2f грн%n", totalFees);
        System.out.printf("  Сумарний виплачений кешбек: %.2f грн%n", totalCashback);
    }

    public static void main(String[] args) {
        AbstractPaymentTransaction[] ledger = {
                new PremiumCardPayment("TX-101", 20000, "**** **** **** 4242"),
                new CryptoUsdtPayment("TX-102", 8500, "0x9f8a...c4", 18),
                new TaxTreasuryPayment("TX-103", 5000, "TAX-2026")
        };

        System.out.println("================ ПРОЦЕСИНГОВИЙ ЦЕНТР FINTECH (POLYMORPHISM & INTERFACES) ================");
        auditPayments(ledger);
        System.out.println("=========================================================================================");
    }
}
