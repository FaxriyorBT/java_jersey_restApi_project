package controller;


import dto.ProductDto;
import dto.ResponseDto;
import entity.Product;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.impl.ProductServiceImpl;


import java.util.List;

@Path("/product")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {
    private final ProductServiceImpl service = new ProductServiceImpl();

    @GET()
    @Path("/all")
    public List<ProductDto> productAll(@QueryParam("page") @DefaultValue("0") int page, @QueryParam("size") @DefaultValue("10") int size) {
        return service.getProducts(page,size);
    }

    @POST
    public ResponseDto<ProductDto> addProduct(Product product) {
        return service.addProduct(product);
    }
    @GET
    @Path("/{id}")
    public ProductDto getById(@PathParam("id") Long id) {
        return service.getProductById(id);
    }
    @PUT
    @Path("/{id}")
    public ResponseDto<ProductDto> update(@PathParam("id") Long id, Product updatedProduct) {
        return service.updateProduct(updatedProduct,id);
    }
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        return service.deleteProduct(id);
    }

}



