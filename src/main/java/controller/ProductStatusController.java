package controller;

import dto.ProductStatusDto;
import dto.ResponseDto;
import entity.Product;
import entity.ProductStatus;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.impl.ProductStatusServiceImpl;

import java.util.List;

@Path("/product-status")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductStatusController {
    private final ProductStatusServiceImpl service = new ProductStatusServiceImpl();

    @GET()
    @Path("/all")
    public List<ProductStatusDto> productAll() {
        return service.getProducts();
    }
    @POST
    public ResponseDto<ProductStatus> addProduct(ProductStatus product) {
        return service.addProduct(product);
    }

    @GET
    @Path("/{id}")
    public Response getProductStatusById(@PathParam("id") Long id) {
        return service.getProductById(id);
    }
    @PUT
    @Path("/{id}")
    public ResponseDto<ProductStatusDto> updateProductStatus(@PathParam("id")Long id,ProductStatus newProductStatus) {
        return service.updateProduct(newProductStatus,id);
    }
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        return service.deleteProduct(id);
    }
}
