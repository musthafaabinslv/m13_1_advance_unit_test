package lv.bootcamp.shelter.repository;
import lv.bootcamp.shelter.model.Animal;
import lv.bootcamp.shelter.model.AnimalStatus;
import lv.bootcamp.shelter.model.AnimalType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Task: Repository tests with @DataJpaTest.
 *
 * Use entityManager.persist() + entityManager.flush() to set up test data.
 * Each test rolls back automatically — no cleanup needed.
 */
@DataJpaTest
class AnimalRepositoryTest {

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void save_shouldPersistAnimalAndGenerateId() {

        Animal animal = new Animal(
                        null,
                        "Rex",
                        AnimalType.DOG,
                        "Labrador",
                        3,
                        "Friendly dog",
                        AnimalStatus.AVAILABLE
                );

        Animal saved = animalRepository.save(animal);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Rex");
    }

    @Test
    void findByStatus_shouldReturnOnlyMatchingAnimals() {


        Animal available1 = new Animal(
                        null,
                        "Rex",
                        AnimalType.DOG,
                        "Labrador",
                        3,
                        "",
                        AnimalStatus.AVAILABLE
                );

        Animal available2 = new Animal(
                        null,
                        "Milo",
                        AnimalType.CAT,
                        "British",
                        2,
                        "",
                        AnimalStatus.AVAILABLE
                );

        Animal adopted = new Animal(
                        null,
                        "Bella",
                        AnimalType.DOG,
                        "Beagle",
                        4,
                        "",
                        AnimalStatus.ADOPTED
                );

        entityManager.persist(available1);
        entityManager.persist(available2);
        entityManager.persist(adopted);
        entityManager.flush();
        List<Animal> result = animalRepository.findByStatus(AnimalStatus.AVAILABLE);
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Animal::getName).containsExactlyInAnyOrder("Rex", "Milo");
    }

    @Test
    void findByType_shouldReturnAnimalsOfGivenType() {

        Animal dog = new Animal(
                        null,
                        "Rex",
                        AnimalType.DOG,
                        "Labrador",
                        3,
                        "",
                        AnimalStatus.AVAILABLE
                );


        Animal cat = new Animal(
                        null,
                        "Mia",
                        AnimalType.CAT,
                        "Persian",
                        2,
                        "",
                        AnimalStatus.AVAILABLE
                );


        entityManager.persist(dog);
        entityManager.persist(cat);
        entityManager.flush();
        List<Animal> result = animalRepository.findByType(AnimalType.DOG);
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Rex");
    }

    @Test
    void findByNameContainingIgnoreCase_shouldMatchPartialName() {

        Animal rex = new Animal(
                        null,
                        "Rex",
                        AnimalType.DOG,
                        "Labrador",
                        3,
                        "",
                        AnimalStatus.AVAILABLE
                );

        Animal rexy = new Animal(
                        null,
                        "Rexy Jr",
                        AnimalType.DOG,
                        "Mixed",
                        1,
                        "",
                        AnimalStatus.AVAILABLE
                );

        Animal mia = new Animal(
                        null,
                        "Mia",
                        AnimalType.CAT,
                        "Persian",
                        2,
                        "",
                        AnimalStatus.AVAILABLE
                );

        entityManager.persist(rex);
        entityManager.persist(rexy);
        entityManager.persist(mia);
        entityManager.flush();
        List<Animal> result = animalRepository.findByNameContainingIgnoreCase("rex");
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Animal::getName).containsExactlyInAnyOrder("Rex", "Rexy Jr");
    }
}
