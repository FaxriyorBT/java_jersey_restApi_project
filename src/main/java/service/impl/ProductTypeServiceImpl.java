package service.impl;

import dto.ProductDto;
import dto.ProductStatusDto;
import dto.ProductTypeDto;
import dto.ResponseDto;
import entity.ProductType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import service.ProductTypeService;
import util.DbUtil;

import java.util.List;

public class ProductTypeServiceImpl implements ProductTypeService {
    @Override
    public List<ProductTypeDto> getProducts() {
        EntityManager em = DbUtil.getEntityManager();
        List<ProductType> products;
        try {
            TypedQuery<ProductType>  query = em.createQuery("SELECT p FROM ProductType p", ProductType.class);
            products = query.getResultList();
        }finally {
            em.close();
        }
        return products.stream().map(ProductTypeDto::new).toList();
    }

    @Override
    public Response getProductById(Long id) {
        try(EntityManager em = DbUtil.getEntityManager()){
            ProductType product = em.find(ProductType.class, id);
            if(product == null)return Response.status(Response.Status.NOT_FOUND).build();
            return  Response.ok(new ResponseDto<ProductTypeDto>("ok",200,true,new ProductTypeDto(product))).build();
        }
    }

    @Override
    public Response deleteProduct(Long id) {
        EntityManager  em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            ProductType productType = em.find(ProductType.class,id);
            if (productType == null) return Response.status(Response.Status.NOT_FOUND).build();
            em.remove(productType);
            tx.commit();
            return  Response.status(Response.Status.NO_CONTENT).build();
        }catch (Exception e){
            return Response.status(Response.Status.NOT_FOUND).build();
        }finally {
            em.close();
        }
    }
    @Override
    public ResponseDto<ProductTypeDto> addProduct(ProductType product) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            TypedQuery<ProductType> query = em.createQuery(
                    "SELECT ps FROM ProductType ps WHERE ps.name = :pname",
                    ProductType.class);
            query.setParameter("pname", product.getName());
            if(!query.getResultList().isEmpty()){
                return new ResponseDto<>("name field is exists",204,false,null);
            }
            em.persist(product);
            transaction.commit();
            return new ResponseDto<ProductTypeDto>("ProductType adedd",201,true,new ProductTypeDto(product));
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            throw e;
        }finally {
            em.close();
        }
    }

    @Override
    public Response updateProduct(ProductType updatedProduct, Long id) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            ProductType product = em.find(ProductType.class, id);
            if (product == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }if (updatedProduct.getName().isEmpty()) throw new NotFoundException("Product not found with name " + id);
            product.setName(updatedProduct.getName());
            em.merge(product);
            tx.commit();
            return Response.ok(new ResponseDto<ProductTypeDto>("ok",201,true,new ProductTypeDto(product))).build();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
