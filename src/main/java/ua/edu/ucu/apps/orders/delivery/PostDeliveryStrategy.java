package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Returns a tracking note that starts with "Ukrposhta". */
public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "Ukrposhta delivery for " + items.size() + " item(s)";
    }
}
