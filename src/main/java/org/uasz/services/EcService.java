package org.uasz.services;

import org.uasz.entities.Ec;
import org.uasz.entities.Ue;
import org.uasz.repositories.EcRepository;
import org.uasz.repositories.UeRepository;

import java.util.List;
import java.util.Optional;

public class EcService {

    private EcRepository ecRepository;

    public EcService(EcRepository ecRepository) {
        this.ecRepository = ecRepository;
    }

    public List<Ec> getAll(){
        return ecRepository.findAll();
    }

    public Optional<Ec> getById(Long id){
        Optional<Ec> data = ecRepository.findById(id);
        return data;
    }

    public void add(Ec entity){
        ecRepository.save(entity);
    }

    public void update(Long id, Ec entity){
        Ec data = ecRepository.getById(id);
        if(data != null){
            data.setCode(entity.getCode());
            data.setLibelle(entity.getLibelle());
            data.setUe(entity.getUe());

            ecRepository.save(data);
        }
    }

    public void delete(Long id){
        ecRepository.deleteById(id);
    }
}
