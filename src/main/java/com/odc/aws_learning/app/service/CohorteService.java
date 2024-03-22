package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.Cohorte;
import com.odc.aws_learning.app.repository.CohorteRepository;
import com.odc.aws_learning.base.response.CResponse;
import io.jsonwebtoken.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CohorteService {

    private final CohorteRepository cohorteRepository;

    public CohorteService(CohorteRepository cohorteRepository) {
        this.cohorteRepository = cohorteRepository;
    }

    public List<Cohorte> getAllCohortes() {
        return cohorteRepository.findAll();
    }

    public Cohorte getCohorteById(Long id) {
        return cohorteRepository.findById(id).orElse(null);
    }

    public CResponse<?> createCohorte(Cohorte cohorte) {
        try {
            Cohorte cohorte1 = cohorteRepository.save(cohorte);
            return CResponse.success(cohorte1, "Questions enregistré avec succès");
        }catch (Exception e){
            System.out.println(e);
            return CResponse.error("Erreur d'enregistrement");

        }

    }

    public CResponse<?> updateCohorte(Cohorte updatedCohorte) {
        Cohorte existingCohorte = getCohorteById(updatedCohorte.getId());
        try {
            if (existingCohorte != null) {
                existingCohorte.setNom(updatedCohorte.getNom());
                existingCohorte.setDescription(updatedCohorte.getDescription());
                existingCohorte.setDateDebut(updatedCohorte.getDateDebut());
                existingCohorte.setDateFin(updatedCohorte.getDateFin());
                 cohorteRepository.save(existingCohorte);
        }
        }catch (IOException e){
            System.out.println(e);
            return CResponse.error("Erreur de modification");
        }
        return null;
    }

    public CResponse<?> deleteCohorte(Long id) {
        Cohorte existingCohorte = cohorteRepository.findById(id).orElse(null);
        try {
            if (existingCohorte != null) {
                cohorteRepository.delete(existingCohorte);
                return CResponse.error("supprimer avec succès");

            }
        }catch (IOException e){
            return CResponse.error("erreur de suppression");
        }

        return null;
    }
}
