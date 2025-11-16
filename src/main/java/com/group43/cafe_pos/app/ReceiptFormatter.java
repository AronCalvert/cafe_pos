package com.group43.cafe_pos.app;

import com.group43.cafe_pos.domain.LineItem;
import java.util.List;
import com.group43.cafe_pos.domain.OrderID;

public final class ReceiptFormatter {
    public String format(OrderID id, List<LineItem> items, com.group43.cafe_pos.pricing.PricingService.PricingResult pr, int taxPercent) {
        StringBuilder sb = new StringBuilder();
        sb.append("Order #").append(id).append("\n");
        for (LineItem li : items) {
            sb.append(" - ").append(li.product().name()).append(" x").append(li.quantity())
              .append(" = ").append(li.lineTotal()).append("\n");
        }
        sb.append("Subtotal: ").append(pr.subtotal()).append("\n");
        if (pr.discount().asBigDecimal().signum() > 0) {
            sb.append("Discount: -").append(pr.discount()).append("\n");
        }
        sb.append("Tax (").append(taxPercent).append("%): ").append(pr.tax()).append("\n");
        sb.append("Total: ").append(pr.total());
        return sb.toString();
    }
}
