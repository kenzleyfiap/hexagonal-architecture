package com.kenzley.hexagonal.application.ports.in;

import com.kenzley.hexagonal.application.core.domain.Customer;

public interface InsertCustomerInputPort {

    void insert(Customer customer, String zipCode);
}
