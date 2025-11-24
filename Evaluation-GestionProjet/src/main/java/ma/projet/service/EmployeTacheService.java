package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.dao.DaoImpl;

public class EmployeTacheService extends DaoImpl<EmployeTache> {
    public EmployeTacheService() { super(EmployeTache.class); }
    // CRUD hérité. Ajoute tes méthodes spécifiques ici si besoin.
}
