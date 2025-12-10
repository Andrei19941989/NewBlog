package org.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.lang.reflect.Type;
import java.util.List;

@Setter

@Getter
@Entity
@Table(name="posts")
public class Post {
    private String title;
    private String description;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @OneToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)//FetchType=тип инициализации списка(чятобы заранее инциализировл список(CascadeType-тип удаленияобъектов и зписей из таблицы
    @JoinColumn(name="post_id")
    private List<Comment>cooments;
    public Post(String title,String description)
    {
        this.title=title;
        this.description=description;
    }
    public Post()
    {

    }
    public Post(String title,String description,int id)
    {
        this.title=title;
        this.description=description;
        this.id=id;
    }


}
