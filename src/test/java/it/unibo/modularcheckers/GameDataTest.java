package it.unibo.modularcheckers;

import it.unibo.modularcheckers.util.GameDataDeserializer;
import it.unibo.modularcheckers.util.GameDataSerializer;
import it.unibo.modularcheckers.util.GameDataSerializerImpl;
import org.junit.Test;

import java.io.IOException;

import static junit.framework.TestCase.assertNotNull;

/**
 * Testing the default data for the games.
 */
public class GameDataTest {

    /**
     * Deserialize the default objects, than tries to serialize them again.
     * 
     * @throws IOException file read exceptions.
     */
    @Test
    public void testDeserializeCheckers() throws IOException {
        final GameDataSerializer gameDataSerializer = new GameDataSerializerImpl();
        gameDataSerializer.serializeCheckersBoard();
        gameDataSerializer.serializeColors();
        assertNotNull("Checking the Default Board isn't null.",
                GameDataDeserializer.deserializeCheckersBoard());
        assertNotNull("Checking the Default Colors aren't null.", GameDataDeserializer.deserializeColor());
    }
}
