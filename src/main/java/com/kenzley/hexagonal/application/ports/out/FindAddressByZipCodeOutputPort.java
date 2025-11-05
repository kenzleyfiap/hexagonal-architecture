package com.kenzley.hexagonal.application.ports.out;

import com.kenzley.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {
    Address find(String zipCode);
}
