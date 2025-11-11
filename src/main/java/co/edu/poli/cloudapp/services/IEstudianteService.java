package co.edu.poli.cloudapp.services;

import java.util.List;

import co.edu.poli.cloudapp.dto.EstudianteDTO;

public interface IEstudianteService {

    EstudianteDTO crearEstudiante(EstudianteDTO estudianteDTO);
    EstudianteDTO actualziarEstudiante(EstudianteDTO estudianteDTO);
    void eliminarEstudiante(Long idEstudiante);
    EstudianteDTO obtenerEstudiantePorId(Long idEstudiante);
    List<EstudianteDTO> obtenerTodosLosEstudiantes();

}
