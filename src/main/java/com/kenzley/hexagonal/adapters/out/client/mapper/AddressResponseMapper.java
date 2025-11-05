package com.kenzley.hexagonal.adapters.out.client.mapper;

import com.kenzley.hexagonal.adapters.out.client.response.AddressResponse;
import com.kenzley.hexagonal.application.core.domain.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {

    Address toAddress(AddressResponse address);
}
