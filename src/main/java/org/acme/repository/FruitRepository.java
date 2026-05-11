package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.acme.domain.Fruit;

import java.util.Optional;

import static jakarta.transaction.Transactional.TxType.SUPPORTS;

@ApplicationScoped
public class FruitRepository implements PanacheRepository<Fruit> {
  @Transactional(SUPPORTS)
    public Optional<Fruit> findByName(String name) {
        return find("name", name).firstResultOptional();
    }
}
