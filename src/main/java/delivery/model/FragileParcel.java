package delivery.model;

public class FragileParcel extends Parcel {

    private boolean requiresCarefulHandling;

    public FragileParcel(String nameRecipient, String addressRecipient, double weightParcel, String trackNumberParcel, boolean requiresCarefulHandling) {
        super(nameRecipient, addressRecipient, weightParcel, trackNumberParcel);
        this.requiresCarefulHandling = requiresCarefulHandling;
    }

    public double calculateDeliveryPrice() {
        return super.calculateDeliveryPrice() + 200;
    }

    public void printInfo() {
        super.printInfo();
        System.out.println("Handle with care: " + requiresCarefulHandling);
    }

}
