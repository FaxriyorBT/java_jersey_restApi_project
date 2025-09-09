package service.impl;
import dto.ProductStatusDto;
import dto.ResponseDto;
import entity.ProductStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import service.ProductStatusService;
import util.DbUtil;

import java.util.List;

public class ProductStatusServiceImpl implements ProductStatusService {
    @Override
    public List<ProductStatusDto> getProducts() {

        try (EntityManager em = DbUtil.getEntityManager()) {
            List<ProductStatus> productStatusList = em.createQuery("SELECT q FROM ProductStatus q ", ProductStatus.class).getResultList();
            return productStatusList.stream().map(ProductStatusDto::new).toList();
        }

    }

    @Override
    public Response getProductById(Long id) {
        try (EntityManager em = DbUtil.getEntityManager()) {
            ProductStatus productStatus = em.find(ProductStatus.class, id);
            if (productStatus == null) return Response.status(Response.Status.BAD_REQUEST).build();
            return Response.ok(new ResponseDto<ProductStatusDto>("ok",200,true,new ProductStatusDto(productStatus))).build();
        }
    }

    @Override
    public Response deleteProduct(Long id) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            ProductStatus productStatus = em.find(ProductStatus.class,id);
            if (productStatus == null) return Response.status(Response.Status.NOT_FOUND).build();
            em.remove(productStatus);
            tx.commit();
            return Response.ok(new ResponseDto<>("deleted",200,true,null)).build();
        }catch (Exception e){
            if (tx.isActive()) tx.rollback();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(new ResponseDto<>("bu ma'lumotni o'chira olmaysiz bog'liqlik bor",500,false,null)).build();
        }finally {
            em.close();
        }
    }

    @Override
    public ResponseDto<ProductStatus> addProduct(ProductStatus productStatus) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            TypedQuery<ProductStatus> query = em.createQuery(
                    "SELECT ps FROM ProductStatus ps WHERE ps.name = :pname",
                    ProductStatus.class);
            query.setParameter("pname", productStatus.getName());
            if(!query.getResultList().isEmpty()){
                return new ResponseDto<>("name field is exists",204,false,null);
            }
            em.persist(productStatus);
            tx.commit();
            return new ResponseDto<ProductStatus>("ProductStatus added",200,true,productStatus);
        }catch (Exception e) {
            if (tx.isActive())tx.rollback();
            return new ResponseDto<>("Serverda xatolik",500,false,null);
        }finally {
            em.close();
        }
    }

    @Override
    public ResponseDto<ProductStatusDto> updateProduct(ProductStatus updatedProductStatus, Long id) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            ProductStatus product = em.find(ProductStatus.class, id);
            if (product == null) {
                throw new NotFoundException("Product not found with id " + id);
            }if (updatedProductStatus.getName().isEmpty()) throw new NotFoundException("Product not found with id " + id);
            product.setName(updatedProductStatus.getName());
            em.merge(product);
            tx.commit();

            return new ResponseDto<ProductStatusDto>("", 123, true, new ProductStatusDto(product));

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
