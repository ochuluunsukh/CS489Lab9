package edu.cs.cs489.oderdene.service;

import edu.cs.cs489.oderdene.dto.address.AddressRequest;
import edu.cs.cs489.oderdene.dto.address.AddressResponse;
import edu.cs.cs489.oderdene.exception.AddressNotFoundException;
import edu.cs.cs489.oderdene.model.Address;

import java.util.List;

public interface AddressService {

    List<AddressResponse> getAllAddresses();

    AddressResponse addNewAddress(AddressRequest newAddress);

    AddressResponse getAddressById(Integer addressId) throws AddressNotFoundException;

    AddressResponse updateAddress(AddressRequest addressRequest, int addressId) throws AddressNotFoundException;

    void deleteAddressById(int addressId) throws AddressNotFoundException;


}
