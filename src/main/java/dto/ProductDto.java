package dto;

import entity.Product;

public class ProductDto {
    private Long id;
    private String name;
    private Double price;
    private ProductStatusDto status;
    private ProductTypeDto type;


    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public ProductTypeDto getType() {
        return type;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductStatusDto getStatus() {
        return status;
    }

    public void setStatus(ProductStatusDto status) {
        this.status = status;
    }


    public void setType(ProductTypeDto type) {
        this.type = type;
    }

    public ProductDto(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.price = product.getPrice();
        this.status = new ProductStatusDto(product.getStatus());
        this.type = new ProductTypeDto(product.getType());
    }

}

