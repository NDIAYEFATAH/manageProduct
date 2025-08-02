package sn.dev.crud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.dev.crud.DAO.implementation.ICategorieDao;
import sn.dev.crud.model.Categorie;

import java.util.List;

@Service
public class CategorieService {
    @Autowired
    private ICategorieDao categorieRepository;

    public List<Categorie> getAllCategories() {
        try {
            return categorieRepository.findAll();  // Assurez-vous que la table des catégories contient des données
        } catch (Exception e) {
            e.printStackTrace();  // Afficher l'erreur dans les logs
            throw new RuntimeException("Erreur lors de la récupération des catégories", e);
        }
    }
}
