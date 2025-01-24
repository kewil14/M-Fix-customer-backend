package cm.connect.technology.lotostudio.customers.web.api;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cm.connect.technology.lotostudio.customers.entities.Address;
import cm.connect.technology.lotostudio.customers.service.impl.AddressService;



@RestController
@RequestMapping("/address")
public class AddressRestController {
	@Autowired
	private AddressService addressService;
	
	@GetMapping
	public List<Address> findAll(){
		return addressService.getAll();
	}
	
	@GetMapping("/{id}")
	public Address findById(
		@PathVariable("id") Long id
		) {
		return addressService.find(id);
	}
	
	@PostMapping
	public Address create(
		@RequestBody Address address
		) {
		address.setId(null);
		
		addressService.add(address);
		return address;
	}

	
	@PutMapping
	public Address update(
		@RequestBody Address address
		) {	
		if(addressService.find(address.getId()) != null) {
			Address address2 = addressService.find(address.getId());
			
			addressService.update(address);
			return address2;
		} else {
			return null;
		}
		
	}
	
	@DeleteMapping("/{id}")
	public String delete(
		@PathVariable("id") Long id
		) {
		if(addressService.find(id) != null) {
			addressService.delete(id);
			return "Suppression Ok";
		} else {
			return "not exist";
		 }
	}
}




