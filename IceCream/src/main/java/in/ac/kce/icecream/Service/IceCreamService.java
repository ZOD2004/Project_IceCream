package in.ac.kce.icecream.Service;

import in.ac.kce.icecream.Model.IceCream;
import in.ac.kce.icecream.Repository.IceCreamRepo;
import in.ac.kce.icecream.Util.CouponNotFoundException;
import in.ac.kce.icecream.Util.IceCreamNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IceCreamService {


    private IceCreamRepo iceCreamRepo;

    @Autowired
    public IceCreamService(IceCreamRepo iceCreamRepo) {
        this.iceCreamRepo = iceCreamRepo;
    }
    public List<IceCream> getAllIceCream() {
        return iceCreamRepo.findAll();
    }

    public IceCream addIceCream(IceCream iceCream) {
        return iceCreamRepo.save(iceCream);
    }


    public IceCream findIceCreamById(Integer id) {
        Optional<IceCream>iceCream = iceCreamRepo.findById(id);
        if(iceCream.isPresent()) {
            return iceCream.get();
        }
        else{
            throw new IceCreamNotFoundException("IceCream not found with id: "+id);
        }
    }

    public IceCream updateById(Integer id, IceCream iceCream) {
        Optional<IceCream>ice = iceCreamRepo.findById(id);
        if(ice.isPresent()){
            IceCream curr = ice.get();
            curr.setName(iceCream.getName());
            curr.setDescription(iceCream.getDescription());
            curr.setManuDate(iceCream.getManuDate());
            return iceCreamRepo.save(curr);
        }
        else{
            throw new IceCreamNotFoundException("IceCream not found with id: "+id);
        }
    }



    public IceCream deleteIceCream(Integer id) {
        Optional<IceCream>iceCream = iceCreamRepo.findById(id);
        if(iceCream.isPresent()) {
            iceCreamRepo.deleteById(id);
            return iceCream.get();
        }
        else{
            throw new IceCreamNotFoundException("IceCream not found with id: "+id);
        }
    }

    public IceCream findByName(String name) {
        return iceCreamRepo.findByName(name);
    }
}
