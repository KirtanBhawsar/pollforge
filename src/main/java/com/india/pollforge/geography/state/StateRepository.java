package com.india.pollforge.geography.state;

import org.springframework.data.jpa.repository.JpaRepository;

public interface
StateRepository extends JpaRepository<State,Long> {

    boolean existsByName(String name);
    boolean existsByCode(String code);
    boolean existsByNameAndIdNot(String name, long id);
    boolean existsByCodeAndIdNot(String code, long id);
}
