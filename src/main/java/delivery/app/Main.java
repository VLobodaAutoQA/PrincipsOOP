package delivery.app;

import delivery.model.ExpressParcel;
import delivery.model.FragileParcel;
import delivery.model.Parcel;
import delivery.service.ParcelService;

public class Main {
    static void main() {
        Parcel parcel = new Parcel("Стив", "Москва", 123.43, "123456789");
        FragileParcel fragileParcel = new FragileParcel("Джон", "Петербург",1500.00, "987654321", true);
        ExpressParcel expressParcel = new ExpressParcel("Патрик", "Новгород", 100.11, "111111111", 25);
        Parcel usualParcel = new Parcel();

        Parcel[] parcels = {parcel, fragileParcel, expressParcel, usualParcel};

        ParcelService parcelService = new ParcelService();
        parcelService.printParcelsReport(parcels);
    }

}
