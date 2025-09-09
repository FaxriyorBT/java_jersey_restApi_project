package dto;

import entity.ProductType;

public class ProductTypeDto {
    private Long id;
    private String name;


    public Long getId() {
        return id;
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

    public ProductTypeDto(ProductType type) {
        if (type != null) {
            this.id = type.getId();
            this.name = type.getName();
        }
    }
}
