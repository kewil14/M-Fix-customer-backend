package cm.connect.technology.lotostudio.customers.service.impl;

import cm.connect.technology.lotostudio.customers.dto.InstanceSaas;
import cm.connect.technology.lotostudio.customers.dto.ResponseDto;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.feignclients.InstanceSaasFeignService;
import cm.connect.technology.lotostudio.customers.service.InstanceSaasIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class InstanceSaasService implements InstanceSaasIService {
	
//	private final InstanceSaasFeignService instanceSaasFeignService;

//	@Override
//	public InstanceSaas createInstanceSaas(InstanceSaas instanceSaas, Locale locale, String token) throws FormValidationException {
//		try {
//			ResponseDto<InstanceSaas> responseDto = instanceSaasFeignService.createInstanceSaas(instanceSaas, locale, token);
//			if(responseDto.getStatus() == HttpStatus.OK) return responseDto.getBody();
//			else throw new FormValidationException(responseDto.getMessages().toString());
//		}catch (WebClientResponseException e) {
//			throw new FormValidationException("errors.dao-execption");
//		}
//	}

//	@Override
//	public InstanceSaas validedInstanceSaas(Locale locale, Long idEspaceSaas, String token) throws FormValidationException {
//		try {
//			ResponseDto<InstanceSaas> responseDto = instanceSaasFeignService.validedInstanceSaas(idEspaceSaas, locale, token);
//			if(responseDto.getStatus() == HttpStatus.OK) return responseDto.getBody();
//			else throw new FormValidationException("errors.not-found-object");
//		}catch (WebClientResponseException e) {
//			throw new FormValidationException("errors.dao-execption");
//		}
//	}

//	@Override
//	public InstanceSaas findInstanceSaasById(Long idInstanceSaas, Locale locale, String token) throws FormValidationException {
//		try {
//			ResponseDto<InstanceSaas> responseDto = instanceSaasFeignService.findInstanceSaasById(idInstanceSaas, locale, token);
//			if (responseDto.getStatus() == HttpStatus.OK) return responseDto.getBody();
//			else throw new FormValidationException(responseDto.getMessages().toString());
//		} catch (WebClientResponseException e) {
//			throw new FormValidationException("errors.dao-execption");
//		}
//	}
}
