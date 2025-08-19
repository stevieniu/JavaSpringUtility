package javaspring.utility.javaspring.utility.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Order {
    @JsonProperty("order_id")
    private int orderId;

    @JsonProperty("order_number")
    private long orderNumber;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("customer_name")
    private String customerName;

    @JsonProperty("seller_id")
    private String sellerId;

    @JsonProperty("seller_name")
    private String sellerName;

    @JsonProperty("order_items")
    private List<Item> orderItems;

    @JsonProperty("shipping_address")
    private Address shippingAddress;

    @JsonProperty("loyalty_points")
    private int loyaltyPoints;

    @JsonProperty("order_status")
    private String orderStatus;

    @JsonProperty("created_at")
    private Date createdAt;

    @JsonProperty("updated_at")
    private Date updatedAt;
}
