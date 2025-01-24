package cm.connect.technology.lotostudio.customers.feignclients;



import cm.connect.technology.lotostudio.customers.dto.InstanceSaas;
import cm.connect.technology.lotostudio.customers.dto.ResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

//@FeignClient(
//        //value = "loto-service-gateway",
//        value = "gateway-api-server",
//        url = "95.111.255.47:9092",
//        path = "/loto-service-instance-saas"
//)
public interface InstanceSaasFeignService {

    @PostMapping("api/instance-saas")
    public ResponseDto<InstanceSaas> createInstanceSaas(
            @RequestBody InstanceSaas instanceSaas,
            @RequestHeader(name="Accept-Language",required = false)Locale locale,
            @RequestHeader(name="Authorization", required=true) String token);

    @PostMapping("api/instance-saas/validate")
    public ResponseDto<InstanceSaas> validedInstanceSaas(
            @RequestBody Long idEspaceSaas,
            @RequestHeader(name="Accept-Language", required=false) Locale locale,
            @RequestHeader(name="Authorization", required=true) String token);


    @GetMapping("api/instance-saas/{idInstanceSaas}")
    public ResponseDto<InstanceSaas> findInstanceSaasById(
            @PathVariable("idInstanceSaas") Long idInstanceSaas,
            @RequestHeader(name="Accept-Language", required=false) Locale locale,
            @RequestHeader(name="Authorization", required=true) String token);
}

