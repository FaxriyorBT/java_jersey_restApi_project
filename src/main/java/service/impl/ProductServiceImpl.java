package service.impl;

import dto.ProductDto;
import dto.ResponseDto;
import entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import service.ProductService;
import util.DbUtil;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    @Override
    public List<ProductDto> getProducts(int page, int size) {
        EntityManager em = DbUtil.getEntityManager();

        try {
            List<Product> product = em.createQuery("SELECT p FROM Product p JOIN FETCH p.type JOIN FETCH p.status",Product.class)
                    .setFirstResult(page*size).setMaxResults(size).getResultList();
            return product.stream().map(ProductDto::new).toList();

        } finally {
            em.close();
        }

    }

    @Override
    public ProductDto getProductById(Long id) {
        try (EntityManager em = DbUtil.getEntityManager()) {
            Product product = em.find(Product.class, id);
            if (product != null) {
                return new ProductDto(product);
            }
        }
        return null;
    }

    @Override
    public Response deleteProduct(Long id) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Product product = em.find(Product.class, id);
            if (product == null) {
                return Response.ok(new ResponseDto<>("Product not found",0,false,null)).status(Response.Status.NOT_FOUND).build();
            }
            em.remove(product);
            tx.commit();
            return Response.ok(new ResponseDto<>("Product successfully deleted",1,true,null)).build();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public ResponseDto<ProductDto> addProduct(Product product) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(product);
            tx.commit();
            return new ResponseDto<ProductDto>("Product added",201,true,new ProductDto(product));
        } catch (PersistenceException e) {
            return new ResponseDto<>("name field is exisist",204,false,null);
        }catch (Exception e){
            if (tx.isActive()) tx.rollback();
        }
        finally {
            em.close();
        }
        return null;
    }

    @Override
    public ResponseDto<ProductDto> updateProduct(Product updatedProduct,Long id) {
        EntityManager em = DbUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Product product = em.find(Product.class, id);
            if (product == null) {
                throw new NotFoundException("Product not found with id " + id);
            }

            if (updatedProduct.getPrice() != null) {
                product.setPrice(updatedProduct.getPrice());
            }

            if (updatedProduct.getName() != null && !updatedProduct.getName().equals(product.getName())) {
                product.setName(updatedProduct.getName());
            }
            em.merge(product);
            tx.commit();

            return new ResponseDto<ProductDto>("", 123, true, new ProductDto(product));

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
