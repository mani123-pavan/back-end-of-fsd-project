
package com.example.backend.model;
import jakarta.persistence.*;

@Entity
public class Webinar{

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

private String title;
private String date;
private String description;

public Long getId(){return id;}

public String getTitle(){return title;}
public void setTitle(String title){this.title=title;}

public String getDate(){return date;}
public void setDate(String date){this.date=date;}

public String getDescription(){return description;}
public void setDescription(String description){this.description=description;}
}
