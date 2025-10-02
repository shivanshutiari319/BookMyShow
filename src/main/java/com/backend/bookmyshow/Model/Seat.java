package com.backend.bookmyshow.Model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Seat extends BaseModel {
    private String number;
    SeatType seatType;
    private int rowVal;
    private int columnVal;
}
