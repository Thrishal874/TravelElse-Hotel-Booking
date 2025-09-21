package org.example.smarthotelbookingwebsite.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomDTO {
    private Long id;
    private String roomType;
    private double price;
    private String available;
    private Long roomNumber;
    private String image1;
    private String image2;
    private String image3;
    private Long hotelID;
    private List<Long> bookingIds;


}
