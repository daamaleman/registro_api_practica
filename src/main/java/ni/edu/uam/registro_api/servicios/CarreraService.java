package ni.edu.uam.registro_api.servicios;

import ni.edu.uam.registro_api.modelos.Carrera;
import ni.edu.uam.registro_api.repository.CarreraRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class CarreraService {

    private final CarreraRepo carreraRepo;

    public CarreraService(CarreraRepo carreraRepo) {
        this.carreraRepo = carreraRepo;
    }

    public List<Carrera> getAllCarreras(){
        return carreraRepo.findAll();
    }

    public Carrera getCarreraById(@PathVariable Long id){
        return carreraRepo.findById(id).orElse(null);
    }

    public Carrera saveCarrera(Carrera carrera){
        return carreraRepo.save(carrera);
    }

    public Carrera deleteCarrera(Long id){
        carreraRepo.deleteById(id);
        return null;
    }
}
