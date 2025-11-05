package com.kenzley.hexagonal.application.ports.out;

import com.kenzley.hexagonal.application.core.domain.Customer;

public interface InsertCustomerOutputPort {

    void insert(Customer customer);
}
