package br.com.vitorsalb.hexagonal.application.ports.in;

import br.com.vitorsalb.hexagonal.application.core.domain.Customer;
import org.springframework.stereotype.Service;


public interface InsertCustomerInputPort {

    void insert(Customer customer, String zipCode);
}
