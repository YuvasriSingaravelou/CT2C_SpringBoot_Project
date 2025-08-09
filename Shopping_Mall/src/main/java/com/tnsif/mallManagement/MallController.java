package com.tnsif.mallManagement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import jakarta.persistence.NoResultException;

@RestController
public class MallController {

    @Autowired
    private MallService service;

    @GetMapping("/malls")
    public List<Mall> list() {
        return service.listAll();
    }

    @PostMapping("/malls")
    public void add(@RequestBody Mall mall) {
        service.save(mall);
    }

    @GetMapping("/malls/{id}")
    public ResponseEntity<Mall> get(@PathVariable Integer id) {
        try {
            Mall mall = service.get(id);
            return new ResponseEntity<>(mall, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/malls/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping("/malls/{id}")
    public ResponseEntity<Mall> update(@PathVariable Integer id, @RequestBody Mall updatedMall) {
        try {
            Mall existing = service.get(id);
            existing.setMallName(updatedMall.getMallName());
            existing.setLocation(updatedMall.getLocation());
            existing.setOwnerName(updatedMall.getOwnerName());
            existing.setTotalShops(updatedMall.getTotalShops());
            service.update(existing);
            return new ResponseEntity<>(existing, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
