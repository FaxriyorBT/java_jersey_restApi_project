package service;

import dto.ProductStatusDto;
import dto.ResponseDto;
import entity.Product;
import entity.ProductStatus;
import jakarta.ws.rs.core.Response;

import java.util.List;

public interface ProductStatusService {

    List<ProductStatusDto> getProducts();
    Response getProductById(Long id);
    Response deleteProduct(Long id);
    ResponseDto<ProductStatus> addProduct(ProductStatus product);
    ResponseDto<ProductStatusDto> updateProduct(ProductStatus updatedProduct,Long id);

}
