package ubConferenceCenter.catalogItems;

import ubConferenceCenter.CatalogItem;

public class LargeRoom implements CatalogItem {

    public boolean isEligibleForDiscount(int days) {
        return days == 5;
    }

    public int getDiscountedPrice(int days) {
        double discountRate = (days == 5) ? 0.9 : 1.0;
        return (int) Math.round(getUnitPrice() * days * discountRate);
    }

    public int getUnitPrice() {
        return 150;
    }

    public double getTaxRate() {
        return 0.05;
    }

    public String getName() {
        return "LARGE_ROOM";
    }
}
