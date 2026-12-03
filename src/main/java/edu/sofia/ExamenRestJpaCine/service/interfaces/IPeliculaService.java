package edu.sofia.ExamenRestJpaCine.service.interfaces;

import java.util.List;

import edu.sofia.ExamenRestJpaCine.dtos.request.PeliculaRequestDTO;
import edu.sofia.ExamenRestJpaCine.dtos.request.RepartoRequestDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaDetalleDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaListadoDTO;

public interface IPeliculaService {
    
    public List<PeliculaListadoDTO> conseguirListadoPeliculas();
    public PeliculaDetalleDTO encontrarPorId(Long id);
    public PeliculaDetalleDTO crearPelicula(PeliculaRequestDTO pRDto);
    public void borrarPelicula(Long id);
    public PeliculaDetalleDTO actualizarPelicula(PeliculaRequestDTO pR, Long id);
    public List<PeliculaListadoDTO> buscarPorAnio(Integer anio);
    public PeliculaDetalleDTO anhadirReparto(RepartoRequestDTO rRDto, Long id);
    
}
