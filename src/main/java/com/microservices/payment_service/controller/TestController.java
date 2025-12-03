package com.microservices.payment_service.controller;

package com.microservices.payment_service.controller;


import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.microservices.payment_service.model.Payment;
import com.microservices.payment_service.repository.PaymentRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.*;

@RestController
@RequestMapping("/api/v1/payments")
public class TestController {

  private final PaymentRepository repo;

  public TestController(PaymentRepository repo) { this.repo = repo; }

  @PostMapping
  public ResponseEntity<Payment> create(@RequestBody Payment p) {
    if (p.getCreatedAt() == null) p.setCreatedAt(LocalDateTime.now());
    if (p.getStatus() == null) p.setStatus("COMPLETED");
    Payment created = repo.create(p);
    return ResponseEntity.ok(created);
  }
  
  @PostMapping("/{productId}")
  public ResponseEntity<Payment> makePayment(@PathVariable Long productId,@RequestBody Payment request){
	  
	  // if product service call payment srvice w/o body
	  // create a prodId and default amount - 0.0
	  /*if (request == null) {
		  request = new Payment();
		  request.setOrderId(productId);
		  request.setAmount(0.0);
		  request.setStatus("Completed");		  
	  }
	  else {*/
	  //if (request.getOrderId()==null) request.setOrderId(productId); 	  
	  if (request.getStatus()==null) request.setStatus("COMPLETED");
	  // }
	  Payment saved = repo.create(request);
	  return ResponseEntity.status(HttpStatus.CREATED).body(saved);
  }
  /*public Map<String, Object> makePayment(@PathVariable Long productId) {

      Map<String, Object> resp = new HashMap<>();
      resp.put("status", "SUCCESS");
      resp.put("productId", productId);
      resp.put("message", "Payment completed successfully");

      return resp;
  }*/
  

  @GetMapping
  public List<Payment> all() {
    return repo.findAll();
  }
}

