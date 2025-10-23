package ubConferenceCenter;

import ubConferenceCenter.catalogItems.SmallRoom;

import java.util.ArrayList;
import java.util.List;

public class Statement {

    public record Totals(int subtotal, int tax) {
    }

    private String customerName;
    private int subtotal = 0;
    private int tax = 0;
    private ItemList items = new ItemList();

    public Statement(String customerName) {
        this.customerName = customerName;
    }

    public void rent(CatalogItem item, int days) {
        int unitPrice = item.getUnitPrice();
        int price = calculatePrice(item, days, unitPrice);
        int thisTax = (int) Math.round(price * item.getTaxRate());
        items.add(item, days, unitPrice, price, thisTax);
        subtotal += price;
        tax += thisTax;
    }

    private int calculatePrice(CatalogItem item, int days, int unitPrice)
    {
        boolean eligibleForDiscount = item.isEligibleForDiscount(days);
        int price = unitPrice * days;
        if (eligibleForDiscount) price = (int) Math.round(price * .9);
        return price;
    }

    public RentalItem[] getItems() {
        return items.getItems();
    }

    public String getCustomerName() {
        return customerName;
    }

    public Totals getTotals() {
        return new Totals(subtotal, tax);
    }
}
