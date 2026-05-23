package delivery.model;

public class Parcel {
    private String nameRecipient;
    private String addressRecipient;
    protected double weightParcel;
    String trackNumberParcel;

    // конструктор с аргументами
    public Parcel(String nameRecipient, String addressRecipient, double weightParcel, String trackNumberParcel) {
        this.nameRecipient = nameRecipient;
        this.addressRecipient = addressRecipient;
        this.weightParcel = weightParcel;
        this.trackNumberParcel = trackNumberParcel;
    }

    // конструктор без аргументов
    public Parcel() {}

    // геттеры и сеттеры
    public String getNameRecipient() {
        return nameRecipient;
    }

    public void setNameRecipient(String nameRecipient) {
        this.nameRecipient = nameRecipient;
    }

    public String getAddressRecipient() {
        return addressRecipient;
    }

    public void setAddressRecipient(String addressRecipient) {
        this.addressRecipient = addressRecipient;
    }

    public double getWeightParcel() {
        return weightParcel;
    }

    public void setWeightParcel(double weightParcel) {
        this.weightParcel = weightParcel;
    }

    // возвращает базовую стоимость доставки
    public double calculateDeliveryPrice() {
        return 100 + weightParcel * 30;
    }

    // выводит в консоль информацию о всех полях посылки
    public void printInfo() {
        System.out.println("Имя получателя: " + nameRecipient);
        System.out.println("Адрес получателя: " + addressRecipient);
        System.out.println("Вес посылки: " + weightParcel);
        System.out.println("Трек-номер: " + trackNumberParcel);
    }
}
