package trutzio;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@Testcontainers
@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
@Transactional
@Slf4j
public class PersonRepositoryIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer(DockerImageName.parse("postgres:18.1-alpine3.23"));

    @Test
    void testPostgresConnection(@Autowired PersonRepository personRepository) {
        // TestTransaction.flagForCommit();
        Person person = new Person();
        person.setName("John Doe");
        personRepository.save(person);
        long count = personRepository.count();
        assert (count == 1);
        log.info("Anzahl Personen: {}", count);
    }

    @Test
    void testTransactionalIsolationBetweenTests(@Autowired PersonRepository personRepository) {
        Person person = new Person();
        person.setName("John Doe");
        personRepository.save(person);
        long count = personRepository.count();
        assert (count == 1);
        log.info("Anzahl Personen: {}", count);
    }

}
