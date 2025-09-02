import java.util.Arrays;

public class Order {
    private int orderIdCounter;
    private int order;
    private String[] orderFoods;
    private double totalPrice;
    private String satus;
    public Order(){

    }
    public Order(String[] orderFoods){
     this.orderFoods = orderFoods;
    }
//******nothing to do with getter and setter*****

    public int getOrderIdCounter() {
        return orderIdCounter;
    }

    public void setOrderIdCounter(int orderIdCounter) {
        this.orderIdCounter = orderIdCounter;
    }

    public int isTotalNoOfOrder() {
        return order;
    }
    public void setTotalNoOfOrder(int order){
        this.order = order;
    }

    public int getOrderId() {
        return order+orderIdCounter;
    }

    public void setOrderId(int orderId) {
        this.order = orderId;
    }

    public String[] getOrderFoods() {
        return orderFoods;
    }

    public void setOrderFoods(String[] Foods) {
        this.orderFoods = Foods;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getSatus() {
        return satus;
    }

    public void setSatus(String satus) {
        this.satus = satus;
    }
    //**************************
    public double calculateTotalPrice(String paymentMode){
        String[] fooods = getOrderFoods();
        double total = 0;
        for (int i =0 ; i < fooods.length; i++){
            total +=5;
        }
        return total;
    }

    public static void main(String[] args) {
     Order order = new Order();
     String[] food = {"Pizza","Alphanzo","Maggi","Pasta"};
     order.setOrderFoods(food);
     order.setSatus("Complete");
     order.setOrderId(100);
     order.setOrderIdCounter(1);
        System.out.println("OrderId :  "+ order.getOrderId());
        System.out.println("Order foods : "+ Arrays.toString(order.getOrderFoods()));
        System.out.println("Payment Mode: ");
        System.out.println("Total Price : "+order.calculateTotalPrice("Phone pay"));
        System.out.println("Status : "+order.getSatus());
    }
}