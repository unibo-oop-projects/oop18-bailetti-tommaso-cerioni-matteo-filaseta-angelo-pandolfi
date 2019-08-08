package it.unibo.modularcheckers.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

import it.unibo.modularcheckers.model.Chessboard;
import it.unibo.modularcheckers.model.Color;

/**
 * Basic implementation of GameDataDeserializer.
 */
public class GameDataDeserializerImpl implements GameDataDeserializer {

    private FileInputStream file;
    private ObjectInputStream in;

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Color> deserializeColor() {
        List<Color> listToReturn = null;
        try {

            openStreams(ConfPath.FOLDER.getName() + System.getProperty("file.separator")
                    + ConfPath.COLORS_NAME.getName() + ConfPath.EXT.getName());
            listToReturn = (List<Color>) in.readObject();
            closeStreams();
        } catch (IOException ex) {
            System.out.println("IOException is caught");
        } catch (ClassNotFoundException ex) {
            System.out.println("ClassNotFoundException" + " is caught");
        }
        return listToReturn;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Chessboard deserializeCheckersBoard() {
        Chessboard boardConf = null;
        try {

            openStreams(ConfPath.FOLDER.getName() + System.getProperty("file.separator")
                    + ConfPath.COLORS_NAME.getName() + ConfPath.EXT.getName());
            boardConf = (Chessboard) in.readObject();
            closeStreams();
        } catch (IOException ex) {
            System.out.println("IOException is caught");
        } catch (ClassNotFoundException ex) {
            System.out.println("ClassNotFoundException" + " is caught");
        }
        return boardConf;
    }

    private void openStreams(final String str) throws IOException {
        file = new FileInputStream(str);
        in = new ObjectInputStream(file);
    }

    private void closeStreams() throws IOException {
        in.close();
        file.close();
    }
}
