 interface Tax{
    default double calculateTax(double price){
        return price;
    }
}

class PurchaseDetails implements Tax {
    private String purchaseId;
    private String paymentType;
    private double taxPercentage;

    public PurchaseDetails(String purchaseId, String paymentType){
        this.purchaseId=purchaseId;
        this.paymentType = paymentType;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(String purchaseId) {
        this.purchaseId = purchaseId;
    }

    public double getTaxPercentage() {
        return taxPercentage;
    }

    public void setTaxPercentage(double taxPercentage) {
        this.taxPercentage = taxPercentage;
    }

    public double calculateTax(double price){
        return switch (paymentType) {
            case "Debit Card" -> {
                setTaxPercentage(price * 2 / 100);
                yield price + price * 2 / 100;
            }
            case "Credit Card" -> {
                setTaxPercentage(price * 3 / 100);
                yield price + price * 3 / 100;
            }
            default -> {
                setTaxPercentage(price * 4 / 100);
                yield price + price * 4 / 100;
            }
        };
    }
}

class Seller implements Tax{
    private String location;
    private double taxPercentage;

    public Seller(String location){
        this.location=location;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getTaxPercentage() {
        return taxPercentage;
    }

    public void setTaxPercentage(double taxPercentage) {
        this.taxPercentage = taxPercentage;
    }

    public double calculateTax(double price) {
        switch (location){
            case "Middle east":
                setTaxPercentage(price*15/100);
                return price*12/100;
            case "Europe":
                setTaxPercentage(price*25/100);
                return price*25/100;
            case "Canada":
                setTaxPercentage(price*22/100);
                return price*22/100;
            case "Japan":
                setTaxPercentage(price*12/100);
                return price*12/100;
            default:
                setTaxPercentage(price);
                return price;
        }
    }
}

public class InterfaceExercise_1 {
    public static void main(String[] args) {
        System.out.println("Purchase Details\n***************");
        PurchaseDetails purchaseDetails = new PurchaseDetails("P1001","Credit Card");
        System.out.println("Total purchase amount: " + Math.round(purchaseDetails.calculateTax(100)*100)/100.0);
        System.out.println("Tax percentage: "+purchaseDetails.getTaxPercentage());

        System.out.println("Seller Details\n***************");
        Seller seller = new Seller("Canada");
        System.out.println("Tax to be paid by the seller: " + Math.round(seller.calculateTax(100)*100)/100.0);
        System.out.println("Tax percentage: "+seller.getTaxPercentage());

    }
}
