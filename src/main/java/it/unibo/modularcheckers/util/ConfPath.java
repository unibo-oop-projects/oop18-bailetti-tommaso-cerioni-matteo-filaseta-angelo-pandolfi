package it.unibo.modularcheckers.util;

/**
 * Contains the files name, used in Serialization to recover configuration
 * files.
 */
public enum ConfPath {
    /**
     * Folder for all the configuration files.
     */
    FOLDER("gameData"),
    /**
     * Color list file.
     */
    COLORS_NAME("colors"),
    /**
     * Checkers board configuration file.
     */
    CHECKERS_BOARD_CONF("checkersBoard"),
    /**
     * Extension name.
     */
    EXT(".ser");

    private final String name;

    /**
     * Sole constructor.
     * 
     * @param name The name of the file.
     */
    ConfPath(final String name) {
        this.name = name;
    }

    /**
     * @return the name of the file.
     */
    public String getName() {
        return this.name;
    }

}
