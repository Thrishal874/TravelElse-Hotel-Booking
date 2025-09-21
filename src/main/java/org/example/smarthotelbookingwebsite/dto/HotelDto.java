package org.example.smarthotelbookingwebsite.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Blob;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelDto {
    private Long id;
    private String name;
    private String location;
    private String description;
    private String amenities;
    private String phoneNumber;  // Fixed variable naming
    private String image;; // Image path as a string
    private Long userId;



}
