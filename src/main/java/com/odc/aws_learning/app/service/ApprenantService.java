package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.Apprenant;
import com.odc.aws_learning.app.repository.ApprenantRepository;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApprenantService {
    private final ApprenantRepository apprenantRepository;

    public ApprenantService(ApprenantRepository apprenantRepository) {
        this.apprenantRepository = apprenantRepository;
    }

    public CResponse<?> saveApprenant(Apprenant apprenant){
        try {
            Apprenant apprenant1 = apprenantRepository.save(apprenant);
            return CResponse.success(apprenant1,"Apprenant enregistré avec succès");
        }
        catch (Exception e){
            return CResponse.error("Erreur d'enregistrement");

        }
    }
    public CResponse<?> getAll(){
        try {
            List<Apprenant> apprenants = apprenantRepository.findAll();
            return CResponse.success(apprenants, "Les Apprenants");

        }catch (Exception e){
            return CResponse.error("Erreur de récupération");

        }
    }
}


