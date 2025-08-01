package in.ac.kce.icecream.Repository;

import in.ac.kce.icecream.Model.IceCream;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IceCreamRepo extends JpaRepository<IceCream,Integer> {
    public IceCream findByName(String name);
}
