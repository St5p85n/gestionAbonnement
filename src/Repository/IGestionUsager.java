package Repository;

import Model.Usager;

import java.util.List;
import java.util.Set;

public interface IGestionUsager {
    void ajouterUsager(Usager u);
    Usager rechercher(String id);
    List<Usager> rechercherParNom(String mot);
    Set<String> listerEmails();
}
