package lk.ijse.orderservice.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/call-inventory")
    public ResponseEntity<?> callToInventoryService() {
        String url = "http://inventory-service/api/v1/inventory/details"; //http://localhost:8081/api/v1/inventory/details
        var response = restTemplate.getForObject(url, String.class);
        //restTemplate.getForObject(url, responseType);
        //restTemplate.postForObject(url, body, responseType);
        //var
        //ItemDTO
        return new ResponseEntity<>("From Order service call to Inventory service success, Res:" + response, HttpStatus.OK);
    }

    @GetMapping("/details")
    public ResponseEntity<?> getDetails() {
        return new ResponseEntity<>("Order service is UP!", HttpStatus.OK);
    }

    @GetMapping("/health")
    public ResponseEntity<?> getHealth() {
        return new ResponseEntity<>("Order service is healthy!", HttpStatus.OK);
    }


}
