
package com.teste.todo.service;

import com.teste.todo.entity.Task;
import com.teste.todo.entity.User;
import com.teste.todo.repository.TaskRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TaskServiceTest {

    @Test
    void testGetTasks() {
        TaskRepository repository = mock(TaskRepository.class);
        TaskService service = new TaskService(repository);

        User user = new User();
        user.setId(1L);

        Task task = new Task();
        task.setTitle("Teste");
        task.setUser(user);

        when(repository.findByUserWithFilters(any(), any(), any(), any())).thenReturn(List.of(task));

        List<Task> tasks = service.getTasks(user, Task.Status.PENDING, null, null);
        assertEquals(1, tasks.size());
        verify(repository, times(1)).findByUserWithFilters(any(), any(), any(), any());
    }
}
