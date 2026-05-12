package br.net.venson;

public interface PlaylistIterator {
    boolean hasNext();
    Song next();
    boolean hasPrevious();
    Song previous();
    Song current();
    Song first();
}
