package it.unibo.modularcheckers.util;

/**
 * Contains the files name, used in Serialization to recover configuration
 * files.
 */
public enum ConfPath {

    /**
     * URL of the colors.ser file.
     */
    COLORS("/gameData/colors.ser"),
    /**
     * URL of the checkersBoard.ser file.
     */
    CHECKERS_BOARD("/gameData/checkersBoard.ser");

    private final String path;

    /**
     * Sole constructor.
     * 
     * @param path The path of the file.
     */
    ConfPath(final String path) {
        this.path = path;
    }

    /**
     * @return the name of the file.
     */
    public String get() {
        return this.path;
    }

}
