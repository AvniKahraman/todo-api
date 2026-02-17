package com.example.todo_api.service;

import com.example.todo_api.enums.Oncelik;
import com.example.todo_api.model.Todo;
import com.example.todo_api.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;


@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public List<Todo> tumGorevleriGetir() {
        return todoRepository.findAll();
    }


    public Todo gorevGetir(Long id) {
        Optional<Todo> optional = todoRepository.findById(id);
        return optional.orElse(null);
    }

    public Todo gorevEkle(Todo todo) {
        if (todo.getBaslik() == null || todo.getBaslik().isEmpty()) {
            throw new RuntimeException("Başlık Boş Olamaz");

        }
        if(todo.getTamamlandi()==null)
        {
            todo.setTamamlandi(false);
        }
        if (todo.getOncelik()==null)
        {
            todo.setOncelik(Oncelik.Orta);
        }

        return todoRepository.save(todo);

    }



    public Todo gorevGuncelle(Long id, Todo yenitodo){
        Todo mevcutTodo = gorevGetir(id);

        if(mevcutTodo==null){
            throw new RuntimeException("Görev Bulunmadı");

        }

        mevcutTodo.setBaslik(yenitodo.getBaslik());
        mevcutTodo.setOncelik(yenitodo.getOncelik());
        mevcutTodo.setTamamlandi(yenitodo.getTamamlandi());
        mevcutTodo.setAciklama(yenitodo.getAciklama());

        return todoRepository.save(mevcutTodo);
    }


    public void gorevSil(Long id){
        if(!todoRepository.existsById(id)){
            throw new RuntimeException("Görev Bulunamadı");
        }
        todoRepository.deleteById(id);
    }




    public Todo tamamlandiDegistir(Long id){
        Todo todo = gorevGetir(id);
        if(todo==null){
            throw new RuntimeException("Görev Bulunamadı");
        }
        todo.setTamamlandi(!todo.getTamamlandi());
        return todoRepository.save(todo);
    }


    public List<Todo> onceligeGoreGetir(Oncelik oncelik){
        return todoRepository.findByOncelik(oncelik);
    }

    public List<Todo> baslıkAra(String anahtar){
        return todoRepository.findByBaslikContaining(anahtar);
    }
    // Tamamlanma durumuna göre filtrele
    public List<Todo> tamamlanmaDurumunaGoreGetir(Boolean tamamlandi) {
        return todoRepository.findByTamamlandi(tamamlandi);
    }


    // Başlıkta ara
    public List<Todo> baslikAra(String anahtar) {
        return todoRepository.findByBaslikContaining(anahtar);
    }

}
