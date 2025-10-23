package ubConferenceCenter;


public record RentalItem(String type,
                         int days,
                         int unitPrice,
                         int price,
                         int tax) {
}