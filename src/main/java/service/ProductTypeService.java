package service;

import dto.ProductTypeDto;
import dto.ResponseDto;
import entity.Product;
import entity.ProductType;
import jakarta.ws.rs.core.Response;

import java.util.List;

public interface ProductTypeService {
    List<ProductTypeDto> getProducts();
    Response getProductById(Long id);
    Response deleteProduct(Long id);
    ResponseDto<ProductTypeDto> addProduct(ProductType product);
    Response updateProduct(ProductType updatedProduct,Long id);
}
