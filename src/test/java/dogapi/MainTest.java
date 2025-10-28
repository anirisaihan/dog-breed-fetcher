package dogapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void getNumberOfSubBreedsValidBreed() throws BreedFetcher.BreedNotFoundException {
        BreedFetcherForLocalTesting mock = new BreedFetcherForLocalTesting();

        assertEquals(2, Main.getNumberOfSubBreeds("hound", mock));
    }

    @Test
    void getNumberOfSubBreedsInvalidBreed() {
        try {
            BreedFetcherForLocalTesting mock = new BreedFetcherForLocalTesting();
            assertEquals(0, Main.getNumberOfSubBreeds("cat", mock));
        }
        catch (BreedFetcher.BreedNotFoundException e) {
            assertTrue(true);
        }
    }

    @Test
    void exceptionTypeTest() throws BreedFetcher.BreedNotFoundException {
            Exception bfe = new BreedFetcher.BreedNotFoundException("hound");
            assertTrue(bfe instanceof Exception && !(bfe instanceof RuntimeException),
                    "BreedFetcher.BreedNotFoundException must be a checked exception.");
    }

}