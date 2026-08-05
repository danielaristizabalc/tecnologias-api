package com.example.resilient_api.application.config;

import com.example.resilient_api.domain.api.TechnologyEliminationPort;
import com.example.resilient_api.domain.spi.EmailValidatorGateway;
import com.example.resilient_api.domain.spi.UserPersistencePort;
import com.example.resilient_api.domain.spi.TechnologyPersistencePort;
import com.example.resilient_api.domain.spi.TechnologyQueryPort;
import com.example.resilient_api.domain.api.TechnologyServicePort;
import com.example.resilient_api.domain.api.TechnologyValidationServicePort;
import com.example.resilient_api.domain.usecase.TechnolgyEliminationUseCase;
import com.example.resilient_api.domain.usecase.UserUseCase;
import com.example.resilient_api.domain.usecase.TechnologyUseCase;
import com.example.resilient_api.domain.usecase.TechnologyValidationUseCase;
import com.example.resilient_api.domain.api.UserServicePort;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.UserPersistenceAdapter;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.TechnologyQueryAdapter;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.SaveTechnologyAdapter;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.mapper.UserEntityMapper;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.mapper.TechnologyEntityMapper;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.UserRepository;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.reactive.TransactionalOperator;

@Configuration
@RequiredArgsConstructor
public class UseCasesConfig {
        private final UserRepository userRepository;
        private final UserEntityMapper userEntityMapper;
        private final TechnologyRepository technologyRepository;
        private final TechnologyEntityMapper technologyEntityMapper;
        private final TransactionalOperator operator;

        @Bean
        public UserPersistencePort usersPersistencePort() {
                return new UserPersistenceAdapter(userRepository,userEntityMapper);
        }

        @Bean
        public UserServicePort usersServicePort(UserPersistencePort usersPersistencePort, EmailValidatorGateway emailValidatorGateway){
                return new UserUseCase(usersPersistencePort, emailValidatorGateway);
        }

        @Bean
        public TechnologyPersistencePort technologyPersistencePort() {
                return new SaveTechnologyAdapter(technologyRepository, technologyEntityMapper, operator);
        }

        @Bean
        public TechnologyServicePort technologyServicePort(TechnologyPersistencePort technologyPersistencePort) {
                return new TechnologyUseCase(technologyPersistencePort);
        }

        @Bean
        public TechnologyQueryPort technologyQueryPort() {
                return new TechnologyQueryAdapter(technologyRepository);
        }

        @Bean
        public TechnologyValidationServicePort technologyValidationServicePort(TechnologyQueryPort technologyQueryPort) {
                return new TechnologyValidationUseCase(technologyQueryPort);
        }

        @Bean TechnologyEliminationPort technologyEliminationPort(TechnologyPersistencePort technologyPersistencePort){
                return new TechnolgyEliminationUseCase(technologyPersistencePort);
        }
}
