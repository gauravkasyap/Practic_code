public class Bill {
    private int counter;
    private String billPrefix;
    private String paymentMode;

    public Bill(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getBillId() {
        return billPrefix + counter;
    }

    public void setBillPrefix(String prefix) {
        this.billPrefix = prefix;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public static void main(String[] args) {
        Bill bill1 = new Bill("DebitCard");
        Bill bill2 = new Bill("PayPal");

        bill1.setBillPrefix("B900");
        bill1.setCounter(1);

        bill2.setBillPrefix("B900");
        bill2.setCounter(2);

        Bill[] bills = { bill1, bill2 };

        for (Bill bill : bills) {
            System.out.println("Bill Details");
            System.out.println("Bill Id: " + bill.getBillId());
            System.out.println("Payment method: " + bill.getPaymentMode());
            System.out.println();
        }
    }
}
