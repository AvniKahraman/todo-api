package com.example.todo_api.repository;


import com.example.todo_api.enums.Oncelik;
import com.example.todo_api.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByTamamlandi(boolean tamamlandi);

    List<Todo> findByOncelik(Oncelik oncelik);

    List<Todo> findByBaslikContaining(String baslik);

    List<Todo> findByTamamlandiAndOncelik(Boolean tamamlandi,Oncelik oncelik);



}
