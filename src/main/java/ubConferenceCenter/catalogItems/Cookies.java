package ubConferenceCenter.catalogItems;

import ubConferenceCenter.CatalogItem;

public class Cookies implements CatalogItem {
    public boolean isEligibleForDiscount(int days) {
        return false;
    }

    public int getDiscountedPrice(int days) {
        return getUnitPrice() * days;
    }

    public int getUnitPrice() {
        return 15;
    }

    public double getTaxRate() {
        return 0;
    }

    public String getName() {
        return "COOKIES";
    }
}
