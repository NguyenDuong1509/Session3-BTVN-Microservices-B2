package ra.demo.customerservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.customerservice.dto.request.CustomerRequestDTO;
import ra.demo.customerservice.dto.response.CustomerResponseDTO;
import ra.demo.customerservice.server.CustomerService;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO> register(
            @RequestBody CustomerRequestDTO request
    ) {
        CustomerResponseDTO response =
                customerService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomerById(
            @PathVariable Long id
    ) {
        CustomerResponseDTO response =
                customerService.getCustomerById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/login")
    public ResponseEntity<CustomerResponseDTO> login(
            @RequestBody CustomerRequestDTO request
    ) {
        CustomerResponseDTO response =
                customerService.login(request);

        return ResponseEntity.ok(response);
    }
}
