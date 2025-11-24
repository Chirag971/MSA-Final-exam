/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import entity.Products;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author LENOVO
 */
@Stateless
public class ProductBean implements ProductBeanLocal {

    //tell the db to add this update this etc
   @PersistenceContext(unitName = "mypu")
    // em use for the query like select
   EntityManager em;

    @Override
    public List<Products> getAllProducts() {
        return em.createNamedQuery("Products.findAll").getResultList();
    }
   
   
}
