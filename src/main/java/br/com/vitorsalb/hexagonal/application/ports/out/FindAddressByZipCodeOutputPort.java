package br.com.vitorsalb.hexagonal.application.ports.out;

import br.com.vitorsalb.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {

    Address find(String zipCode);
}
