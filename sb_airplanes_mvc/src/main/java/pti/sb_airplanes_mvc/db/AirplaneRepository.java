package pti.sb_airplanes_mvc.db;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import pti.sb_airplanes_mvc.model.Airplane;

@Repository
public interface AirplaneRepository extends CrudRepository<Airplane, Integer> {
	

}
