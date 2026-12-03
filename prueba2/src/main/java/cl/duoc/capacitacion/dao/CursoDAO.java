package cl.duoc.capacitacion.dao;

import java.util.List;

public interface CursoDAO<T> {
    List<T> obtenerTodos();
    void guardarTodos(List<T> cursos);
}