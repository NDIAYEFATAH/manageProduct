package sn.dev.crud.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sn.dev.crud.DAO.implementation.ICategorieDao;
import sn.dev.crud.model.Categorie;
import sn.dev.crud.model.Produit;
import sn.dev.crud.service.ProduitService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/produits")
public class ProduitController {
    private final ProduitService produitService;
    private final ICategorieDao categorieDao;

    public ProduitController(ProduitService produitService, ICategorieDao categorieDao) {
        this.produitService = produitService;
        this.categorieDao = categorieDao;
    }

    @GetMapping
    public String afficherProduits(Model model)
    {
        List<Produit> produits = produitService.getAllProducts();
        model.addAttribute("produits", produits);
        return "produits/index";
    }

    // Ajouter un produit
    @PostMapping("/ajouter")
    public ResponseEntity<?> ajouterProduit(@RequestBody Produit produits) {
        try {
            // Récupérer l'ID de la catégorie
            Long categorieId = (long) produits.getCategorie().getId();

            // Chercher la catégorie dans la base de données
            Optional<Categorie> categorieOpt = categorieDao.findById(Long.toBinaryString(categorieId));
            System.out.println("ID Produit " + categorieId);
            if (categorieOpt.isEmpty()) {
                return ResponseEntity.badRequest().body("Catégorie non trouvée");
            }

            // Créer un nouvel objet Produit
            Produit produit = new Produit();
            produit.setReference(produits.getReference());
            produit.setDesignation(produits.getDesignation());
            produit.setPrix(produits.getPrix());
            produit.setQuantite(produits.getQuantite());
            produit.setCategorie(categorieOpt.get());

            // Utilisation du service pour ajouter le produit
            produitService.ajouterProduit(produit);

            return ResponseEntity.ok(produit);
        } catch (Exception e) {
            // Enregistrez l'exception pour un débogage plus facile
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'ajout du produit : " + e.getMessage());
        }
    }

    @PostMapping("/modifier")
    @ResponseBody
    public ResponseEntity<Produit> modifierProduit(@RequestBody Produit produit)
    {
        Optional<Produit> existingProduit = produitService.getProductByRef(produit.getReference());
        if (existingProduit.isPresent())
        {
            produitService.updateProduct(produit);
            return ResponseEntity.ok(produit);
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/categorie")
    public ResponseEntity<List<Categorie>> getCategories() {
        List<Categorie> categories = produitService.getAllCategorie();
        return ResponseEntity.ok(categories);
    }
}
