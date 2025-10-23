package ubConferenceCenter.catalogItems;

import ubConferenceCenter.CatalogItem;

public class SmallRoom implements CatalogItem {
    public String getName() {
        return "SMALL_ROOM";
    }

    public boolean isEligibleForDiscount(int days) {
        return days == 5;
    }

    public int getDiscountedPrice(int days) {
        double discountRate = (days == 5) ? 0.9 : 1.0;
        return (int) Math.round(getUnitPrice() * days * discountRate);
    }

    public int getUnitPrice() {
        return 100;
    }

    public double getTaxRate() {
        return 0.05;
    }
}
