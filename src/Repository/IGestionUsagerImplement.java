package Repository;

import Execptions.NumeroIDUniqueExecption;
import Model.Usager;

import java.util.*;

public class IGestionUsagerImplement implements  IGestionUsager{
    Map<String,Usager> usagers = new HashMap<String,Usager>();

    @Override
    public void ajouterUsager(Usager u) {
        if(usagers.containsKey(u.getNumeroId())) throw new NumeroIDUniqueExecption("L'id doit etre unique");
        usagers.put(u.getNumeroId(),u);
    }
    @Override
    public Usager rechercher(String id) {
            return usagers.get(id);
    }
    @Override
    public List<Usager> rechercherParNom(String mot) {
        List<Usager> liste = new ArrayList<Usager>();
        usagers.values().forEach( u -> {
            if(u.getNom().equalsIgnoreCase(mot)) liste.add(u);
        });
        return liste;
    }

    @Override
    public Set<String> listerEmails() {
        Set<String> emails = new HashSet<>();
        usagers.values().forEach( u->{
            emails.add(u.getEmail());
        });
        return emails;
    }
}
