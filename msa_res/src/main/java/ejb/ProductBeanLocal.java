/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import entity.Products;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author LENOVO 
 */
@Local
public interface ProductBeanLocal {
    List<Products> getAllProducts();
    
}
