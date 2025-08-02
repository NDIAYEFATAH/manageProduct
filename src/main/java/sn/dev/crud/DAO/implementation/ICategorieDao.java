package sn.dev.crud.DAO.implementation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.dev.crud.model.Categorie;

@Repository
public interface ICategorieDao extends JpaRepository<Categorie ,String> {
}
