package com.india.pollforge.geography.state;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
public class StateRepositoryTest {

    @Autowired
    private TestEntityManager testEntityManager;

    @Autowired
    private StateRepository stateRepository;

    @Test
    void idGeneratedAndCanBeRead(){

        State state = new State("TestState", "TS", StateType.STATE);
        testEntityManager.persistAndFlush(state);

        boolean exists = stateRepository.existsById(state.getId());

        Assertions.assertThat(exists).isTrue() ;
    }

    @Test
    void duplicateNameRejected(){
        State state = new State("TestState", "TS", StateType.STATE);
        testEntityManager.persistAndFlush(state);

        State state2 = new State("TestState", "TT", StateType.STATE);

        Assertions.assertThatThrownBy(() -> stateRepository.saveAndFlush(state2)).isInstanceOf(DataIntegrityViolationException.class) ;
    }

    @Test
    void sameNameWithDifferentCase(){
        State state = new State("TestState", "TS", StateType.STATE);
        testEntityManager.persistAndFlush(state);

        State state2 = new State("teststate", "TT", StateType.STATE);

        Assertions.assertThatThrownBy(() -> stateRepository.saveAndFlush(state2)).isInstanceOf(DataIntegrityViolationException.class) ;
    }

    @Test
    void duplicateCodeRejected(){
        State state = new State("TestState", "TS", StateType.STATE);
        testEntityManager.persistAndFlush(state);

        State state2 = new State("TestState2", "TS", StateType.STATE);

        Assertions.assertThatThrownBy(() -> stateRepository.saveAndFlush(state2)).isInstanceOf(DataIntegrityViolationException.class) ;
    }

    @Test
    void existsMethodReturnsTrueAndFalseCorrectly(){

        State state = new State("TestState", "TS", StateType.STATE);
        testEntityManager.persistAndFlush(state);

        boolean exists = stateRepository.existsByName("TestState");
        Assertions.assertThat(exists).isTrue() ;

        boolean exists2 = stateRepository.existsByName("AnotherTestState");
        Assertions.assertThat(exists2).isFalse() ;
    }
}
