package sn.dev.crud.DAO.implementation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.dev.crud.DAO.IProduitDao;
import sn.dev.crud.model.Produit;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProduitDaoImpl extends JpaRepository<Produit, String> , IProduitDao {
    List<Produit> findByDesignationContainingIgnoreCase(String motCle);

    @Override
    default void addProduct(Produit produit)
    {
        save(produit);
    }

    @Override
    default List<Produit> getAllProducts()
    {
        return findAll();
    }

    @Override
    default List<Produit> searchProducts(String motCle)
    {
        return findByDesignationContainingIgnoreCase(motCle);
    }

    @Override
    default Optional<Produit> getProductByRef(String ref)
    {
        return findById(ref);
    }

    @Override
    default void updateProduct(Produit produit)
    {
        save(produit);
    }

    @Override
    default void deleteProduct(String ref)
    {
        deleteById(ref);
    }

    @Override
    default List<Produit> getAllCategorie()
    {
        return findAll();
    }
}
