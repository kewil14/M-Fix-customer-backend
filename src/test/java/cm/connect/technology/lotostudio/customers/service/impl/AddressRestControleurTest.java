package cm.connect.technology.lotostudio.customers.service.impl;

import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.util.Arrays;
import java.util.List;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import cm.connect.technology.lotostudio.customers.entities.Address;
import cm.connect.technology.lotostudio.customers.repositories.AddressRepository;
import cm.connect.technology.lotostudio.customers.web.api.AddressRestController;
/*
 
//Appel de la methode
@RunWith(MockitoJUnitRunner.class)
public class AddressRestControleurTest {
	
	//creation d'un objet 
	private MockMvc mockMvc;
	
	ObjectMapper objetMapper = new ObjectMapper();
	ObjectWriter objetWriter = objetMapper.writer();
	
	// pour demander au repository de pas le connecter a la base de donné
	@Mock
	private AddressRepository addressRepository;
	
	// injection du contructeur mock
	@InjectMocks
	private AddressRestController addressRestController;
	
	
	 Address address1 = new Address();
	Address address2 = new Address();
	Address address3 = new Address();
	
	
    @Before
    public void setUp() {
    	address1.setId(11L);
    	address2.setId(2l);
    	address3.setId(3l);
     
    	//initialisation  du mock
    	MockitoAnnotations.openMocks(this);
    	this.mockMvc = MockMvcBuilders.standaloneSetup(addressRestController).build();
    }
    //init du test
    @Test
    // test de la metheode getAll
    public void getAllAddrress_Succes() throws Exception{
    	List<Address> list= Arrays.asList(address1, address2);
    	
    	Mockito.when(addressRepository.findAll()).thenReturn(list);
    	//construction d'une requet avec mock
    	mockMvc.perform(MockMvcRequestBuilders
			.get("/address")//Verifie si il recupere l'api
			.contentType(MediaType.APPLICATION_JSON))//Verifie si le Type de media renvoi un fichier Json
			.andExpect(status().isOk()) //verifie si la requet est ok
			//"$" pour recuperer tout les eléments de la liste, hasItem pour verifier que l'element passé en paramettre(addrres1) existe dans le liste qu'il a recuperer
			.andExpect(MockMvcResultMatchers.jsonPath("$", hasItem(address1)))
			//verifie si l'element qui est a la position 1 dans la liste n'a pas un identifiant null
			.andExpect(MockMvcResultMatchers.jsonPath("$[1].id", notNullValue()));		
    	
    }
    
   @Test
   public void CreateAdrress_Succes() throws Exception{
     Address address = Address.builder()
    	.id(3l)
    	.city("Douala")
    	.email("eric@gmail.com")
    	.phone1("676453218")
        .build();
     Mockito.when(addressRepository.save(address)).thenReturn(address);
    	 
     String content = objetWriter.writeValueAsString(address);
    	 
     MockHttpServletRequestBuilder mockResquest = MockMvcRequestBuilders.post("/addres");
    	 .contentType(MediaType.APPLICATION_JSON)
    	 .accept(MediaType.APPLICATION_JSON)
    	 .content(content);
    	 
    mockMvc.perform(mockResquest)
    .andExpect(status().isOk())
    .andExpect(jsonPath("$", notNullValue(null))); 	  
    }
   
   @Test
   public void updateAddress_Success() throws Exception{
	   Address updateAddress = Address.builder()
			   .id(4l)
			   .city("yaounde")
			   .build();
	   Mockito.when(addressRepository.findById(address1.getId())).thenReturn(java.util.Optional.ofNullable(address1));
	   Mockito.when(addressRepository.save( updateAddress)).thenReturn(updateAddress);
	   
	   String updatedContent = objetWriter.writeValueAsString(updateAddress);
	   
	   MockHttpServletRequestBuilder mockResquest = MockMvcRequestBuilders.put("/address")
			   .contentType(MediaType.APPLICATION_JSON)
			   .accept(MediaType.APPLICATION_JSON)
			   .content(updatedContent);
	   mockMvc.perform(mockResquest)
	    .andExpect(status().isOk())
	    .andExpect(jsonPath("$", notNullValue() ))
	    .andExpect(jsonPath("$", is("yaounde")));
	   
	   
	  
   }
	
	
	
}
 */