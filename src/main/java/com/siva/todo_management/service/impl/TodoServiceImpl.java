package com.siva.todo_management.service.impl;

import com.siva.todo_management.dto.TodoDto;
import com.siva.todo_management.entity.Todo;
import com.siva.todo_management.exception.ResourceNotFound;
import com.siva.todo_management.service.TodoService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.siva.todo_management.repository.TodoRepository;

import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class TodoServiceImpl  implements TodoService {

   private TodoRepository todoRepository;

   private ModelMapper modelMaper;
    @Override
    public TodoDto addTodo(TodoDto todoDto) {
        //convert TodoDto into Todo Jpa entity

//        Todo todo=new Todo();
//        todo.setTitle(todoDto.getTitle());
//        todo.setDescription(todoDto.getDescription());
//        todo.setCompleted(todoDto.isCompleted());

        Todo todo=modelMaper.map(todoDto,Todo.class);

        //Todo Jpa enitty
       Todo saveTodo= todoRepository.save(todo);



       //convert saved Todo jpa entity object into TodoDto object

//        TodoDto savedTodoDto=new TodoDto();
//        savedTodoDto.setId(saveTodo.getId());
//        savedTodoDto.setTitle(saveTodo.getTitle());
//        savedTodoDto.setDescription(saveTodo.getDescription());
//        savedTodoDto.setCompleted(saveTodo.isCompleted());

        TodoDto savedTodoDto=modelMaper.map(saveTodo,TodoDto.class);


        return savedTodoDto;
    }

    @Override
    public TodoDto getTodo(Long id) {

       Todo todo= todoRepository.findById(id)
               .orElseThrow(()-> new ResourceNotFound("Todo not found with id:"+id));
        return modelMaper.map(todo,TodoDto.class);
    }

    @Override
    public List<TodoDto>  getAllTodos(){
      List<Todo> todos=  todoRepository.findAll();

      return  todos.stream().map((todo)-> modelMaper.map(todo,TodoDto.class) )
              .collect(Collectors.toList());
    }

    @Override
    public TodoDto updateTodo(TodoDto todoDto, Long id) {
        Todo todo=todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFound("Todo not found with id"+id));
        todo.setTitle(todoDto.getTitle());
        todo.setDescription(todoDto.getDescription());
        todo.setCompleted(todoDto.isCompleted());
        Todo updatedTodo=todoRepository.save(todo);
        return modelMaper.map(updatedTodo,TodoDto.class);
    }

    @Override
    public void deleteTodo(Long id) {
       Todo todo=  todoRepository.findById(id).orElseThrow(()-> new ResourceNotFound("Todo not founf with id"+id));
       todoRepository.deleteById(id);


    }

    @Override
    public TodoDto completeTodo(Long id) {

       Todo todo= todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFound("todo not fount with id"+id));
       todo.setCompleted(Boolean.TRUE);
      Todo updatedTodo= todoRepository.save(todo);
        return modelMaper.map(updatedTodo,TodoDto.class);
    }

    @Override
    public TodoDto inCompleteTodo(Long id) {
      Todo todo=  todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFound("Todo not found with given id"+id));

        todo.setCompleted(Boolean.FALSE);
       Todo updatedTodo= todoRepository.save(todo);
        return modelMaper.map(updatedTodo,TodoDto.class);
    }
}
