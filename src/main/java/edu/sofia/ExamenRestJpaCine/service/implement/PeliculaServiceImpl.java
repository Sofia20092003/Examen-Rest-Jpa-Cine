package edu.sofia.ExamenRestJpaCine.service.implement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.sofia.ExamenRestJpaCine.dtos.request.PeliculaRequestDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaDetalleDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaListadoDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.RepartoDTO;
import edu.sofia.ExamenRestJpaCine.entities.Pelicula;
import edu.sofia.ExamenRestJpaCine.entities.Reparto;
import edu.sofia.ExamenRestJpaCine.repository.IPeliculaRepository;
import edu.sofia.ExamenRestJpaCine.service.interfaces.IPeliculaService;

@Service 
public class PeliculaServiceImpl implements IPeliculaService{

    @Autowired 
    private IPeliculaRepository peliculaRepo;


    @Override
    @Transactional(readOnly = true)
    public List<PeliculaListadoDTO> conseguirListadoPeliculas() {

        List<Pelicula> listEntity = peliculaRepo.findAll();
        List<PeliculaListadoDTO> listDTO= new ArrayList<>();
        for (Pelicula p : listEntity) {
            listDTO.add(new PeliculaListadoDTO(p.getPeliculaId(),p.getTitulo(), p.getDirector(), p.getAnio()));
        }
        return listDTO;
    }


    @Override
    @Transactional(readOnly = true)
    public PeliculaDetalleDTO encontrarPorId(Long id) {
        Optional<Pelicula> opt = peliculaRepo.findById(id);
        

        if(!opt.isPresent()){
            throw new IllegalArgumentException("No se ha encontrado ninguna pelicula con ese Id");
        }

        Pelicula peliculaEntity = opt.get();

        List<RepartoDTO> repartoDtoList = new ArrayList<>();

        for (Reparto r : peliculaEntity.getReparto()) {
            repartoDtoList.add(new RepartoDTO(r.getActor().getActor_id(), r.getActor().getNombre(), r.getPersonaje(), r.getSalario()));
        }

        return new PeliculaDetalleDTO(peliculaEntity.getPeliculaId(), peliculaEntity.getTitulo(), peliculaEntity.getDirector(), peliculaEntity.getAnio(), peliculaEntity.getDuracion(), repartoDtoList);
    }


    @Override
    @Transactional 
    public PeliculaDetalleDTO crearPelicula(PeliculaRequestDTO pRDto) {
        if (pRDto.director().isBlank() || pRDto.director() == null 
                || pRDto.titulo().isBlank() || pRDto.titulo() == null
                || pRDto.anio() < 1888 || pRDto.duracion() <= 0) {
            throw new IllegalArgumentException();
        }
        
        Pelicula p = new Pelicula(pRDto.titulo(), pRDto.director(), pRDto.anio(), pRDto.duracion());

        if(peliculaRepo.existsByTitulo(pRDto.titulo())){
            throw new IllegalStateException();
        }

        Pelicula pBd = peliculaRepo.save(p);

        List<RepartoDTO> repartoDtoList = new ArrayList<>();

        for (Reparto r : pBd.getReparto()) {
            repartoDtoList.add(new RepartoDTO(r.getActor().getActor_id(), r.getActor().getNombre(), r.getPersonaje(), r.getSalario()));
        }

        return new PeliculaDetalleDTO(pBd.getPeliculaId(), pBd.getTitulo(), pBd.getDirector(), pBd.getAnio(), pBd.getDuracion(), repartoDtoList);
    }


    @Override
    public void borrarPelicula(Long id) {
        if (peliculaRepo.existsById(id)) {
            peliculaRepo.deleteById(id);
        } else {
            throw new IllegalArgumentException();
        }
    }


    @Override
    public PeliculaDetalleDTO actualizarPelicula(PeliculaRequestDTO pRDto, Long id) {
        if (pRDto.director().isBlank() || pRDto.director() == null 
                || pRDto.titulo().isBlank() || pRDto.titulo() == null
                || pRDto.anio() < 1888 || pRDto.duracion() <= 0) {
            throw new IllegalArgumentException("400");
        }
        
        Pelicula p = new Pelicula(pRDto.titulo(), pRDto.director(), pRDto.anio(), pRDto.duracion());

        p.setPeliculaId(id);

        if (!peliculaRepo.existsById(id)) {
            throw new IllegalArgumentException("404");
        }
        
        if(peliculaRepo.existsByTitulo(pRDto.titulo())){
            throw new IllegalStateException();
        }

        Pelicula pBd = peliculaRepo.save(p);

        List<RepartoDTO> repartoDtoList = new ArrayList<>();

        for (Reparto r : pBd.getReparto()) {
            repartoDtoList.add(new RepartoDTO(r.getActor().getActor_id(), r.getActor().getNombre(), r.getPersonaje(), r.getSalario()));
        }

        return new PeliculaDetalleDTO(pBd.getPeliculaId(), pBd.getTitulo(), pBd.getDirector(), pBd.getAnio(), pBd.getDuracion(), repartoDtoList);
    }


    @Override
    public List<PeliculaListadoDTO> buscarPorAnio(Integer anio) {
        List<Pelicula> lP = peliculaRepo.findByAnioGreaterThanOrderByAnioAsc(anio);
        List<PeliculaListadoDTO> lPDto = new ArrayList<>();
        for (Pelicula p : lP) {
            lPDto.add(new PeliculaListadoDTO(p.getPeliculaId(), p.getTitulo(), p.getDirector(), p.getAnio()));
        }

        return lPDto;
    }


    
    
}
