package com.example.address.repository;

import com.example.address.model.AddressDocument;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends ElasticsearchRepository<AddressDocument, String> {
    List<AddressDocument> findByCity(String city);

    List<AddressDocument> findByDistrict(String district);

    List<AddressDocument> findByCountry(String country);

  //  Page<AddressDocument> findAll(PageRequest c);
}