package com.technolucent.inventory.infrastructure.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "sku_quantity")
public class SkuQuantityEntity {

    @Id
    private String sku;
    private int quantity;
    @Version
    private int version;

    public SkuQuantityEntity() {
    }

    public SkuQuantityEntity(String sku, int quantity) {
        this.sku = sku;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
