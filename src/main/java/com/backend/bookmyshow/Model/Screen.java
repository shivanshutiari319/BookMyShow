package com.backend.bookmyshow.Model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Screen extends BaseModel {
    private String name;
    private Theatre theatre;
    List<Seat> seats;
}
