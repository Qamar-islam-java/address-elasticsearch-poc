package com.example.address.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(indexName = "address_index")
public class AddressDocument {
    @Id
    private String id;
    private String city;
    private String district;
    private String country;
}