package pe.adrian.devsecopslab.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import pe.adrian.devsecopslab.model.Task;

class TaskServiceTest {

    private final TaskService service = new TaskService();

    @Test
    void findAllIsEmptyInitially() {
        assertTrue(service.findAll().isEmpty());
    }

    @Test
    void createStoresPendingTasksWithDistinctIds() {
        Task first = service.create("Primera");
        Task second = service.create("Segunda");

        assertEquals(new Task(1L, "Primera", false), first);
        assertEquals(new Task(2L, "Segunda", false), second);
        assertEquals(List.of(first, second), service.findAll());
    }

    @Test
    void findByIdReturnsStoredTask() {
        Task created = service.create("Primera");

        assertEquals(created, service.findById(created.id()));
    }

    @Test
    void findByIdThrowsWhenMissing() {
        assertThrows(TaskNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void deleteRemovesTask() {
        Task created = service.create("Primera");

        service.delete(created.id());

        assertTrue(service.findAll().isEmpty());
    }

    @Test
    void deleteThrowsWhenMissing() {
        assertThrows(TaskNotFoundException.class, () -> service.delete(99L));
    }

}
