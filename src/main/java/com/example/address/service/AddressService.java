package com.example.address.service;

import com.example.address.model.AddressDocument;
import com.example.address.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.SearchHitSupport;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.SearchPage;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository repository;
    private final ElasticsearchTemplate template;
    public AddressDocument save(AddressDocument a) {
        return repository.save(a);
    }

//    public void saveAllAddresses(List<AddressDocument> addresses) {
//        repository.saveAll(addresses);
//    }
public List<AddressDocument> bulkIndex(List<AddressDocument> addresses) {
    return StreamSupport
            .stream(repository.saveAll(addresses).spliterator(), false)
            .collect(Collectors.toList());
}

    public AddressDocument getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }

    public List<AddressDocument> findByCity(String c) {
        return repository.findByCity(c);
    }

    public List<AddressDocument> findByDistrict(String d) {
        return repository.findByDistrict(d);
    }

    public List<AddressDocument> findByCountry(String c) {
        return repository.findByCountry(c);
    }

    public List<AddressDocument> getAll() {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .toList();
    }

    public Page<AddressDocument> getAllWithPage(Pageable pageable) {

        Query query = NativeQuery.builder()
                .withQuery(q -> q.matchAll(m -> m))
                .withPageable(pageable)
                .build();

        SearchHits<AddressDocument> hits =
                template.search(query, AddressDocument.class);

        return (Page<AddressDocument>) SearchHitSupport.unwrapSearchHits(SearchHitSupport.searchPageFor(hits, pageable)
        );
    }
}