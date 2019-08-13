package it.unibo.modularcheckers.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Color;

/**
 * Used to deserialize classes from files.
 */
public interface GameDataDeserializer {

    /**
     * @return The list of color deserialized.
     */
    static List<Color> deserializeColor() {
        FileInputStream file;
        final ObjectInputStream in;
        List<Color> listToReturn = null;
        try {
            openStreams(getClass().getResource(ConfPath.COLORS.get()).toURI());
            listToReturn = (List<Color>) in.readObject();
            closeStreams();
        } catch (IOException ex) {
            System.out.println("IOException is caught");
        } catch (ClassNotFoundException ex) {
            System.out.println("ClassNotFoundException" + " is caught");
        } catch (Exception ex) {
            System.out.println("URI Malformed: " + ex.getMessage());
        }
        return listToReturn;
    }

    /**
     * @return The Checkers board configuration deserialized.
     */
    static Chessboard deserializeCheckersBoard() {

    }

}
