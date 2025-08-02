package sn.dev.crud.service;


import org.springframework.stereotype.Service;
import sn.dev.crud.DAO.IProduitDao;
import sn.dev.crud.model.Categorie;
import sn.dev.crud.model.Produit;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {
    private final IProduitDao produitDao;


    public ProduitService(IProduitDao produitDao) {
        this.produitDao = produitDao;
    }
    public void ajouterProduit(Produit produit)
    {
        produitDao.addProduct(produit);
    }
    public List<Produit> getAllProducts()
    {
        return produitDao.getAllProducts();
    }

    public List<Produit> searchProducts(String motCle)
    {
        return produitDao.searchProducts(motCle);
    }
    public Optional<Produit> getProductByRef(String id)
    {
        return produitDao.getProductByRef(id);
    }
    public void updateProduct(Produit produit)
    {
        produitDao.updateProduct(produit);
    }
    public void deleteProduct(String ref)
    {
        produitDao.deleteProduct(ref);
    }

//    public List<Categorie> getAllCategorie()
//    {
//        return produitDao.getAllCategorie();
//    }
}
