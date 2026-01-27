package com.example.address.controller;

import com.example.address.model.AddressDocument;
import com.example.address.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService service;
    private final ElasticsearchTemplate template;
    // -------------------- CRUD --------------------

    @PostMapping
    public AddressDocument save(@RequestBody AddressDocument a) {
        return service.save(a);
    }

    @PostMapping("/bulk")
    public ResponseEntity<?> bulkIndex(@RequestBody List<AddressDocument> addresses) {
        return ResponseEntity.ok(service.bulkIndex(addresses));
    }
    @PostMapping("/bulk_with_template")
    public void bulkIndexWithTemplate(List<AddressDocument> addresses) {
        template.save(addresses);
    }

    @GetMapping("/{id}")
    public AddressDocument get(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
    @GetMapping("/all")
    public List<AddressDocument> getAllAddresses() {
        return service.getAll();
    }

    // -------------------- PAGINATION --------------------

    @GetMapping("/{id}")
    public Page<AddressDocument> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return service.getAllWithPage(PageRequest.of(page, size));
    }

    // -------------------- SEARCH APIs --------------------

    @GetMapping("/search/city")
    public List<AddressDocument> searchByCity(@RequestParam String value) {
        return service.findByCity(value);
    }

    @GetMapping("/search/district")
    public List<AddressDocument> searchByDistrict(@RequestParam String value) {
        return service.findByDistrict(value);
    }

    @GetMapping("/search/country")
    public List<AddressDocument> searchByCountry(@RequestParam String value) {
        return service.findByCountry(value);
    }
}

/*
package com.example.address.controller;

import com.example.address.model.AddressDocument;
import com.example.address.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService service;

    @PostMapping
    public AddressDocument save(@RequestBody AddressDocument a) {
        return service.save(a);
    }

    @GetMapping("/{id}")
    public AddressDocument get(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/city/{city}")
    public List<AddressDocument> byCity(@PathVariable String city) {
        return service.findByCity(city);
    }

    @GetMapping("/district/{district}")
    public List<AddressDocument> byDistrict(@PathVariable String district) {
        return service.findByDistrict(district);
    }

    @GetMapping("/country/{country}")
    public List<AddressDocument> byCountry(@PathVariable String country) {
        return service.findByCountry(country);
    }
}*/
