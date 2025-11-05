package com.kenzley.hexagonal.adapters.out;

import com.kenzley.hexagonal.adapters.out.repository.CustomerRepository;
import com.kenzley.hexagonal.adapters.out.repository.entity.CustomerEntity;
import com.kenzley.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.kenzley.hexagonal.application.core.domain.Customer;
import com.kenzley.hexagonal.application.ports.out.InsertCustomerOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InsertCustomerAdapter implements InsertCustomerOutputPort {

    private final CustomerRepository customerRepository;
    private final CustomerEntityMapper customerEntityMapper;

    @Override
    public void insert(Customer customer) {
        CustomerEntity customerEntity = customerEntityMapper.toCustomerEntity(customer);
        customerRepository.save(customerEntity);
    }
}
