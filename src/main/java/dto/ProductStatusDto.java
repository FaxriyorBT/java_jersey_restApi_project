package dto;


import entity.ProductStatus;
import entity.ProductType;

public class ProductStatusDto {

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

    public ProductStatusDto(ProductStatus productStatus) {
        this.id = productStatus.getId();
        this.name = productStatus.getName();
    }
}
