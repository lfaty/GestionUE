package org.uasz.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uasz.entities.Ec;

public interface EcRepository extends JpaRepository<Ec, Long> {
}
