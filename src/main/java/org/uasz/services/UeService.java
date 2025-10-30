package org.uasz.services;

import org.springframework.stereotype.Service;
import org.uasz.entities.Ue;
import org.uasz.repositories.UeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UeService {

    private UeRepository ueRepository;

    public UeService(UeRepository ueRepository) {
        this.ueRepository = ueRepository;
    }

    public List<Ue> getAll(){
        return ueRepository.findAll();
    }

    public Ue getById(Long id){
        Ue data = ueRepository.findById(id).orElse(null);
        return data;
    }

    public void add(Ue entity){
        ueRepository.save(entity);
    }

    public void update(Long id, Ue entity){
        Ue data = ueRepository.getById(id);
        if(data != null){
            data.setCode(entity.getCode());
            data.setLibelle(entity.getLibelle());
            data.setDepartement(entity.getDepartement());
            ueRepository.save(data);
        }
    }

    public void delete(Long id){
        ueRepository.deleteById(id);
    }
}
