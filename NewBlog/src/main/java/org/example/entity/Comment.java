package org.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="comments")
public class Comment
{
    private String author;
    private String text;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int post_id;
    public Comment(String author,String text,int post_id)
    {
        this.author=author;
        this.text=text;
        this.post_id=post_id;

    }

    public Comment()
    {

    }
}
