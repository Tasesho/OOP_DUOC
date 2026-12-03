package cl.duoc.capacitacion.repository;

import cl.duoc.capacitacion.dao.CursoDAO;
import cl.duoc.capacitacion.model.CursoLibre;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CursoLibreRepository implements CursoDAO<CursoLibre> {

    private final String RUTA_ARCHIVO = "src/main/resources/json/cursos_libres.json";
    private final Gson gson;

    public CursoLibreRepository() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    @Override
    public List<CursoLibre> obtenerTodos() {
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(archivo)) {
            Type type = new TypeToken<List<CursoLibre>>() {}.getType();
            List<CursoLibre> lista = gson.fromJson(reader, type);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public void guardarTodos(List<CursoLibre> cursos) {
        File archivo = new File(RUTA_ARCHIVO);
        File directorio = archivo.getParentFile();
        if (directorio != null && !directorio.exists()) {
            directorio.mkdirs();
        }

        try (FileWriter writer = new FileWriter(archivo)) {
            gson.toJson(cursos, writer);
        } catch (IOException e) {
            // Silencioso según requerimiento
        }
    }
}