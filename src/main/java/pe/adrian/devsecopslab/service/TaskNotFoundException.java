package pe.adrian.devsecopslab.service;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("No existe la tarea con id " + id);
    }

}
