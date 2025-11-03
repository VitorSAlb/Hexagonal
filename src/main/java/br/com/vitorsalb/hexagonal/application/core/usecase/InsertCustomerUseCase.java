package br.com.vitorsalb.hexagonal.application.core.usecase;

import br.com.vitorsalb.hexagonal.application.core.domain.Customer;
import br.com.vitorsalb.hexagonal.application.ports.in.InsertCustomerInputPort;
import br.com.vitorsalb.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import br.com.vitorsalb.hexagonal.application.ports.out.InsertCustomerOutputPort;
import org.springframework.stereotype.Service;

public class InsertCustomerUseCase implements InsertCustomerInputPort {

    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;
    private final InsertCustomerOutputPort insertCustomerOutputPort;

    public InsertCustomerUseCase(FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort, InsertCustomerOutputPort insertCustomerOutputPort) {
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.insertCustomerOutputPort = insertCustomerOutputPort;
    }

    @Override
    public void insert(Customer customer, String zipCode) {
        var address = findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);
        insertCustomerOutputPort.insert(customer);
    }
}
