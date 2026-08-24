package ra.demo.customerservice.server.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.demo.customerservice.dto.request.CustomerRequestDTO;
import ra.demo.customerservice.dto.response.CustomerResponseDTO;
import ra.demo.customerservice.entity.Customer;
import ra.demo.customerservice.exception.ResourceNotFoundException;
import ra.demo.customerservice.repository.CustomerRepository;
import ra.demo.customerservice.server.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerServiceImpl(CustomerRepository customerRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public CustomerResponseDTO register(CustomerRequestDTO request) {
        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        Customer customer = new Customer();

        customer.setFullName(request.getFullName());
        customer.setEmail(request.getEmail());
        customer.setPassword(encodedPassword);

        Customer savedCustomer =
                customerRepository.save(customer);

        return convertToResponse(savedCustomer);
    }

    @Override
    public CustomerResponseDTO getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khách hàng với ID " + id + " không tồn tại!"
                        )
                );

        return convertToResponse(customer);
    }

    @Override
    public CustomerResponseDTO login(CustomerRequestDTO request) {

        Customer customer = customerRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Email hoặc password không chính xác!"
                        )
                );

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        customer.getPassword()
                );

        if (!passwordMatches) {
            throw new ResourceNotFoundException(
                    "Email hoặc password không chính xác!"
            );
        }

        return convertToResponse(customer);
    }

    private CustomerResponseDTO convertToResponse(Customer customer) {

        return new CustomerResponseDTO(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail()
        );
    }
}
