package com.backend.bookmyshow.Model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Movie extends BaseModel {
    private String title;
    private String description;
    private String director;
    private String rating;
    private int duration;
    private List<Feature> feature;

}
