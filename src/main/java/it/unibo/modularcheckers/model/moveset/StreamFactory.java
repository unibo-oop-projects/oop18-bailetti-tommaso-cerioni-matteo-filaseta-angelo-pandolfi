package it.unibo.modularcheckers.model.moveset;

import java.util.stream.Stream;

public interface StreamFactory<X> {

    /**
     * @param stream the stream to start with.
     */
    void setStartSteam(Stream<X> stream);

    /**
     * @return the final Stream.
     */
    Stream<X> returnStream();
}
