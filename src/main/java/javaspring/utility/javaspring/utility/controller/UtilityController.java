package javaspring.utility.javaspring.utility.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import javaspring.utility.javaspring.utility.entity.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/utility")
public class UtilityController {
    private final ObjectMapper mapper;

    public UtilityController(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping("/jsonfile/{filename}")
    public ResponseEntity<List<Order>> displayJsonFile(@PathVariable("filename") String jsonfile) throws Exception {
        TypeReference<List<Order>> typeReference = new TypeReference<List<Order>>(){};
        List<Order> order = mapper.readValue(new File(jsonfile), typeReference);
        return new ResponseEntity<>(order, HttpStatus.OK);
    }
}
