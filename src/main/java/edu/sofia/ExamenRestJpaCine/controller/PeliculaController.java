package edu.sofia.ExamenRestJpaCine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.sofia.ExamenRestJpaCine.dtos.request.PeliculaRequestDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaDetalleDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaListadoDTO;
import edu.sofia.ExamenRestJpaCine.service.interfaces.IPeliculaService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
@RequestMapping("/api/peliculas") 
public class PeliculaController {

    @Autowired 
    private IPeliculaService peliculaService;

    @GetMapping("/")
    public ResponseEntity<List<PeliculaListadoDTO>> obtenerTodos(){

        return ResponseEntity.ok(peliculaService.conseguirListadoPeliculas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaDetalleDTO> obtenerPorId(@PathVariable("id") Long id_pelicula) {
        try {
            return ResponseEntity.ok(peliculaService.encontrarPorId(id_pelicula));
        } catch (IllegalArgumentException iA) {
            return ResponseEntity.notFound().build();
        }
    }
    

    @PostMapping("/")
    public ResponseEntity<PeliculaDetalleDTO> crearUnaPelicula(@RequestBody PeliculaRequestDTO pR) {
        PeliculaDetalleDTO nPDto;
        try {
            nPDto = peliculaService.crearPelicula(pR);
            return ResponseEntity.created(null).body(nPDto);
        } catch (IllegalStateException e) {
            System.out.println("Valeeeeee");
            return ResponseEntity.status(409).build();
        }
        
    }
    

}
