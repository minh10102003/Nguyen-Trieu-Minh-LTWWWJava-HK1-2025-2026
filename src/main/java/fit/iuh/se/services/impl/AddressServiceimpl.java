package fit.iuh.se.services.impl;

import org.springframework.beans.factory.annotation.Autowired;

import fit.iuh.se.repositories.AddressRepository;
import fit.iuh.se.services.AddressService;
import iuh.fit.se.entities.Address;

public class AddressServiceimpl implements AddressService{
	@Autowired
	private AddressRepository addressRepository;
	@Override
	public Address save(Address address) {
		return this.addressRepository.save(address);
	}

}
