package com.example.alexeyhvantesttask.lalafo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post {
    private String title;
    private String price;
    private String city;
    private String createdDate;
    private String imageUrl;
    private String link;
}
