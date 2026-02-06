package br.eti.leticia.OsApiApplication.api.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import br.eti.leticia.OsApiApplication.api.domain.model.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@RestController
public class ClienteController {
    
    @PersistenceContext
    private EntityManager manager;        
    
  
    
    @GetMapping("/clientes")
    public  List<Cliente> listas() {
        
      
        
        return manager.createQuery("from Cliente", Cliente.class)
              .getResultList();
    
    }
    
}