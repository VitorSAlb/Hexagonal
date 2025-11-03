package br.com.vitorsalb.hexagonal.application.ports.out;

import br.com.vitorsalb.hexagonal.application.core.domain.Customer;

public interface InsertCustomerOutputPort {

    void insert(Customer customer);
}
