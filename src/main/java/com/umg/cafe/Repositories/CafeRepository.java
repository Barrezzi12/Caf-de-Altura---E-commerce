package com.umg.cafe.Repositories;

import com.umg.cafe.Entities.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CafeRepository extends JpaRepository<Cafe, Integer> {}
