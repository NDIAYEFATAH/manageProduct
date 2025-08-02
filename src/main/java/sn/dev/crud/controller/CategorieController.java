package sn.dev.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.dev.crud.model.Categorie;
import sn.dev.crud.service.CategorieService;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategorieController {

    @Autowired
    private CategorieService categorieService;
//    public CategorieController(CategorieService categorieService) {
//        this.categorieService = categorieService;
//    }

    @GetMapping("/liste")
    public ResponseEntity<List<Categorie>> getAllCategories() {
        try {
            List<Categorie> categories = categorieService.getAllCategories();
            return ResponseEntity.ok(categories);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}
