package sn.dev.crud.DAO;

import sn.dev.crud.model.Produit;

import java.util.List;
import java.util.Optional;

public interface IProduitDao {
    void addProduct(Produit produit);
    List<Produit> getAllProducts();
    List<Produit> searchProducts(String motCle);
    Optional<Produit> getProductByRef(String ref);
    void updateProduct(Produit produit);
//    void deleteProduct(Produit produit);

    void deleteProduct(String ref);
    List<Produit> getAllCategorie();
}
