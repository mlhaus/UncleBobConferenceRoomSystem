package ubConferenceCenter;

public interface CatalogItem {
    boolean isEligibleForDiscount(int days);
    int getDiscountedPrice(int days);
    int getUnitPrice();
    double getTaxRate();
    String getName();
}
