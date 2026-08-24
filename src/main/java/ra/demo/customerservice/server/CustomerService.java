package ra.demo.customerservice.server;


import ra.demo.customerservice.dto.request.CustomerRequestDTO;
import ra.demo.customerservice.dto.response.CustomerResponseDTO;

public interface CustomerService {
    CustomerResponseDTO register(CustomerRequestDTO request);

    CustomerResponseDTO getCustomerById(Long id);

    CustomerResponseDTO login(CustomerRequestDTO request);
}
