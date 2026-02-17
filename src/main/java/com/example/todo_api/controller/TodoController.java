package com.example.todo_api.controller;

import com.example.todo_api.enums.Oncelik;
import com.example.todo_api.model.Todo;
import com.example.todo_api.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

  @Autowired
    private TodoService todoService;


  @GetMapping
    public List<Todo> tumGorevler(){
      return todoService.tumGorevleriGetir();
  }


  @GetMapping("/{id}")
    public ResponseEntity<Todo> gorevGetir(@PathVariable Long id){
      Todo todo = todoService.gorevGetir(id);
      if (todo==null){
          return ResponseEntity.notFound().build();

      }
      return ResponseEntity.ok(todo);
  }

  @PostMapping
    public ResponseEntity<Todo> gorevEkle(@RequestBody Todo todo) {
      try {
          Todo yeni = todoService.gorevEkle(todo);
          return ResponseEntity.status(HttpStatus.CREATED).body(yeni);
      } catch (RuntimeException e) {
          return ResponseEntity.badRequest().build();

      }
  }

  @PutMapping("/{id}")
    public ResponseEntity<Void> gorevsil(@PathVariable Long id){
      try{
          todoService.gorevSil(id);
          return ResponseEntity.noContent().build();
      } catch (RuntimeException e) {
          return ResponseEntity.notFound().build();
      }
  }

    @PatchMapping("/{id}/tamamla")
    public ResponseEntity<Todo> tamamlandiDegistir(@PathVariable Long id) {
        try {
            Todo guncellenmis = todoService.tamamlandiDegistir(id);
            return ResponseEntity.ok(guncellenmis);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/tamamlanan")
    public List<Todo> tamamlananGorevler(){
      return todoService.tamamlanmaDurumunaGoreGetir(true);
    }


    @GetMapping("/tamamlanmayan")
    public List<Todo> tamamlanmayanGorevler() {
        return todoService.tamamlanmaDurumunaGoreGetir(false);
    }

    @GetMapping("/oncelik/{oncelik}")
    public List<Todo> onceligeGoreGetir(@PathVariable Oncelik oncelik) {
        return todoService.onceligeGoreGetir(oncelik);
    }

    @GetMapping("/ara")
    public List<Todo> baslikAra(@RequestParam String anahtar) {
        return todoService.baslikAra(anahtar);
    }



}
