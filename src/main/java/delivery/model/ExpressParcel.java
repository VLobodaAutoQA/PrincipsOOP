package delivery.model;

public class ExpressParcel extends Parcel {

    private static final int HOURS_IN_DAY = 24;
    private static final int EXPRESS_DELIVERY = 500;
    private int deliveryHours;

    public ExpressParcel(String nameRecipient, String addressRecipient, double weightParcel, String trackNumberParcel, int deliveryHours) {
        super(nameRecipient, addressRecipient, weightParcel, trackNumberParcel);
        this.deliveryHours = deliveryHours;
    }

    public double calculateDeliveryPrice() {
        if (deliveryHours < HOURS_IN_DAY) {
            return super.calculateDeliveryPrice() + EXPRESS_DELIVERY;
        } return super.calculateDeliveryPrice();
    }

    public void printInfo() {
        super.printInfo();
        System.out.println("Delivery deadline: " + deliveryHours);
    }
}
