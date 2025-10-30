package org.uasz.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uasz.entities.Ue;

public interface UeRepository extends JpaRepository<Ue, Long> {
}
