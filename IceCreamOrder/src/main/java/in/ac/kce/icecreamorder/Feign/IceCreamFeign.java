package in.ac.kce.icecreamorder.Feign;

import in.ac.kce.icecreamorder.DTO.IceCream;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ICECREAM-SERVICE")
public interface IceCreamFeign {
    @GetMapping("/api/ice-cream/find/name/{name}")
    public ResponseEntity<IceCream> findIceCreamByName(@PathVariable String name);
}
