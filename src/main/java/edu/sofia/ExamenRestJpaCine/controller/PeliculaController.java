package edu.sofia.ExamenRestJpaCine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.sofia.ExamenRestJpaCine.dtos.request.PeliculaRequestDTO;
import edu.sofia.ExamenRestJpaCine.dtos.request.RepartoRequestDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaDetalleDTO;
import edu.sofia.ExamenRestJpaCine.dtos.response.PeliculaListadoDTO;
import edu.sofia.ExamenRestJpaCine.service.interfaces.IPeliculaService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    public ResponseEntity<PeliculaDetalleDTO> obtenerPorId(@PathVariable("id") Long id) {
        try {
            return ResponseEntity.ok(peliculaService.encontrarPorId(id));
        } catch (IllegalArgumentException iA) {
            return ResponseEntity.notFound().build();
        }
    }
    

    @PostMapping("/")
    public ResponseEntity<PeliculaDetalleDTO> crearUnaPelicula(@RequestBody PeliculaRequestDTO pR) {
        try {
            PeliculaDetalleDTO nPDto = peliculaService.crearPelicula(pR);
            return ResponseEntity.created(null).body(nPDto);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(409).build();
        } catch (IllegalArgumentException eA){
            return ResponseEntity.badRequest().build();
        }
        
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPelicula(@PathVariable Long id){
        try {
            peliculaService.borrarPelicula(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaDetalleDTO> actualizarUnaPelicula(@RequestBody PeliculaRequestDTO pR, @PathVariable Long id) {
        try {
            PeliculaDetalleDTO nPDto = peliculaService.actualizarPelicula(pR, id);
            return ResponseEntity.ok(nPDto);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(409).build();
        } catch (IllegalArgumentException eA){
            if (eA.getMessage().equals("404")) {
                return ResponseEntity.notFound().build();
            }else {
                return ResponseEntity.badRequest().build();
            }
        }
        
    }

    @GetMapping("/buscar/{anio}")
    public ResponseEntity<List<PeliculaListadoDTO>> buscarPorAnio(@PathVariable("anio") Integer anio) {
    
        return ResponseEntity.ok(peliculaService.buscarPorAnio(anio));
    }

    @PostMapping("/{id}/reparto")
    public ResponseEntity<PeliculaDetalleDTO> anhadirReparto(@RequestBody RepartoRequestDTO rRDto, @PathVariable("id") Long id) {
        try {
            PeliculaDetalleDTO pDto = peliculaService.anhadirReparto(rRDto, id);
            return ResponseEntity.created(null).body(pDto);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().equals("Dto invalido")) {
                return ResponseEntity.badRequest().build();
            } else if (e.getMessage().equals("Actor no encontrado")) {
                System.out.println(e.getMessage());
                return ResponseEntity.notFound().build();
            } else {
                System.out.println(e.getMessage());
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalStateException e){
            return ResponseEntity.status(409).build();
        }
        
    }
    
    
}
