package org.example.productInventorySystem;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Product_Inventory")
public class ProductEntity {
@Id
private  int productId;
private  String productName;
private String productCategory;
private  double productPrice;
private  int productQuantity;

    public void ProductEntity()
    {}

    public void ProductEntity(int productId,String productName,String productCategory,double productPrice,int productQuantity)
    {
        this.productId=productId;
        this.productName=productName;
        this.productCategory=productCategory;
        this.productPrice=productPrice;
        this.productQuantity=productQuantity;

    }

public int getProductId() {
    return productId;
}

public void setProductId(int productId) {
    this.productId = productId;
}

public String getProductName() {
    return productName;
}

public void setProductName(String productName) {
    this.productName = productName;
}

public int getProductQuantity() {
    return productQuantity;
}

public void setProductQuantity(int productQuantity) {
    this.productQuantity = productQuantity;
}

public double getProductPrice() {
    return productPrice;
}

public void setProductPrice(double productPrice) {
    this.productPrice = productPrice;
}

public String getProductCategory() {
    return productCategory;
}

public void setProductCategory(String productCategory) {
    this.productCategory = productCategory;
}
}
