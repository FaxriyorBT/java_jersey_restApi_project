package service;

import dto.ProductDto;
import dto.ResponseDto;
import entity.Product;
import jakarta.ws.rs.core.Response;

import java.util.List;

public interface ProductService {
    List<ProductDto> getProducts(int page, int size);
    ProductDto getProductById(Long id);
    Response deleteProduct(Long id);
    ResponseDto<ProductDto> addProduct(Product product);
    ResponseDto<ProductDto> updateProduct(Product updatedProduct,Long id);


}
