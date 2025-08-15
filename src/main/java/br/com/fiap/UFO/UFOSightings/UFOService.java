package br.com.fiap.UFO.UFOSightings;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UFOService {
    private final UFORepository ufoRepository;

    public UFOService(UFORepository ufoRepository){
        this.ufoRepository = ufoRepository;
    }

    public List<UFO> getAllUFOs(){
        List<UFO> ufos = ufoRepository.findAll();
        return ufos;
    }

    public UFO save(UFO ufo){
        return ufoRepository.save(ufo);
    }
}
