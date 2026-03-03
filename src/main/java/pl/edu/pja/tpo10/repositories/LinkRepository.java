package pl.edu.pja.tpo10.repositories;

import org.springframework.data.repository.CrudRepository;
import pl.edu.pja.tpo10.models.Link;

public interface LinkRepository extends CrudRepository<Link, String> {
}
