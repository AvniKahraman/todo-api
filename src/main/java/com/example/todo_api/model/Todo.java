package com.example.todo_api.model;

import com.example.todo_api.enums.Oncelik;
import jakarta.persistence.*;
import java.time.LocalDateTime;
//Tabonun oluşturdum
@Entity
@Table(name="todos")
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 100)
    private String baslik;

    @Column(nullable = false,length = 500)
    private String aciklama;

    @Column(nullable = false)
    private Boolean tamamlandi= false;

    @Column(nullable = false)
    private LocalDateTime olusturmaTarihi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Oncelik oncelik = Oncelik.Orta;

    public Todo()
    {

    }

    public Todo (String baslik,String aciklama,Oncelik oncelik){
        this.baslik = baslik;
        this.aciklama = aciklama;
        this.oncelik = oncelik;
        this.tamamlandi= false;
        this.olusturmaTarihi = LocalDateTime.now();

    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getBaslik() {
        return baslik;
    }
    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }
    public String getAciklama() {
        return aciklama;
    }
    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }
    public Boolean getTamamlandi() {
        return tamamlandi;
    }
    public void setTamamlandi(Boolean tamamlandi) {
        this.tamamlandi = tamamlandi;
    }
    public Oncelik getOncelik() {
        return oncelik;
    }
    public void setOncelik(Oncelik oncelik) {
        this.oncelik = oncelik;
    }
    public LocalDateTime getOlusturmaTarihi() {
        return olusturmaTarihi;
    }
    public void setOlusturmaTarihi(LocalDateTime olusturmaTarihi) {
        this.olusturmaTarihi = olusturmaTarihi;
    }











}
