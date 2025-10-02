package com.backend.bookmyshow.Model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Show extends BaseModel {

    Screen screen;
    Movie movie;
    Date timing;
}
