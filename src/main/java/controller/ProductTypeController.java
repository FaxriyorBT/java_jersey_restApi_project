package controller;

import dto.ProductTypeDto;
import dto.ResponseDto;
import entity.ProductType;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.impl.ProductTypeServiceImpl;

import java.util.List;

@Path("/product-type")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductTypeController {
    private final ProductTypeServiceImpl service = new ProductTypeServiceImpl();

    @GET
    @Path("/all")
    public List<ProductTypeDto> getProducts() {
        return service.getProducts();
    }
    @POST
    public ResponseDto<ProductTypeDto> addProduct(ProductType product) {
        return service.addProduct(product);
    }
    @GET
    @Path("/{id}")
    public Response getProductTypeById(@PathParam("id") Long id) {
        return service.getProductById(id);
    }
    @DELETE
    @Path("/{id}")
    public Response deleteProductById(@PathParam("id") Long id) {
        return service.deleteProduct(id);
    }
    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id,ProductType productTypeDto) {
        return service.updateProduct(productTypeDto,id);
    }

}
