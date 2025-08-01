package in.ac.kce.icecream.Controller;

import in.ac.kce.icecream.Model.IceCream;
import in.ac.kce.icecream.Service.IceCreamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ice-cream")
public class IceCreamController {
    private IceCreamService iceCreamService;

    @Autowired
    public IceCreamController(IceCreamService iceCreamService) {
        this.iceCreamService = iceCreamService;
    }
    @GetMapping("/find")
    public ResponseEntity<List<IceCream>> getAllIceCream() {
        return  new ResponseEntity<>(iceCreamService.getAllIceCream(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<IceCream> addIceCream(@RequestBody IceCream iceCream) {
        return new ResponseEntity<>(iceCreamService.addIceCream(iceCream),HttpStatus.CREATED);
    }
    @GetMapping("/find/{id}")
    public ResponseEntity<IceCream> findIceCreamById(@PathVariable Integer id) {
        return new ResponseEntity<>(iceCreamService.findIceCreamById(id),HttpStatus.FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<IceCream>updateIceCream(@RequestBody IceCream iceCream,@PathVariable Integer id) {
        return new ResponseEntity<>(iceCreamService.updateById(id,iceCream),HttpStatus.FOUND);
    }



    @DeleteMapping("/delete/{id}")
    public ResponseEntity<IceCream> deleteIceCream(@PathVariable Integer id) {
        return new ResponseEntity<>(iceCreamService.deleteIceCream(id),HttpStatus.FOUND);
    }

    @GetMapping("/find/name/{name}")
    public ResponseEntity<IceCream> findIceCreamByName(@PathVariable String name) {
        return new ResponseEntity<>(iceCreamService.findByName(name),HttpStatus.OK);
    }
}
