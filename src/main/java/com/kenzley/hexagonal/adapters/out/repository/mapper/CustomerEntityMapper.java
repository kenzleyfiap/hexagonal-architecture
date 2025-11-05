package com.kenzley.hexagonal.adapters.out.repository.mapper;

import com.kenzley.hexagonal.adapters.out.repository.entity.CustomerEntity;
import com.kenzley.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {

    CustomerEntity toCustomerEntity(Customer customer);
}
