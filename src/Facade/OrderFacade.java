package Facade;

public class OrderFacade {

    InventorySystem is;
    PaymentService ps;
    ShippingService ss;
    NotificationService ns;

    public OrderFacade() {
        is = new InventorySystem();
        ps = new PaymentService();
        ss = new ShippingService();
        ns = new NotificationService();
    }

    public void placeOrder() {
        is.checkStock();
        ps.paymentStatus();
        ss.shippingStatus();
        ns.sendNotification();
    }
}
