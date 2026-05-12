package br.net.venson;

import java.util.ArrayList;
import java.util.List;

class FavoritesIterator implements PlaylistIterator {
    private List<Song> favorites;
    private int index = 0;

    public FavoritesIterator(List<Song> songs) {
        this.favorites = new ArrayList<>();
        // Filtra apenas as músicas marcadas como favoritas
        for (Song song : songs) {
            if (song.isFavorite()) {
                this.favorites.add(song);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return !favorites.isEmpty() && index < favorites.size();
    }

    @Override
    public Song next() {
        if (favorites.isEmpty()) {
            return null;
        }
        index = (index + 1) % favorites.size();
        return favorites.get(index);
    }

    @Override
    public boolean hasPrevious() {
        return !favorites.isEmpty() && index >= 0 && index < favorites.size();
    }

    @Override
    public Song previous() {
        if (favorites.isEmpty()) {
            return null;
        }
        index = (index - 1 + favorites.size()) % favorites.size();
        return favorites.get(index);
    }

    @Override
    public Song current() {
        if (favorites.isEmpty()) {
            return null;
        }
        return favorites.get(index);
    }

    @Override
    public Song first() {
        if (favorites.isEmpty()) {
            return null;
        }
        index = 0;
        return favorites.get(index);
    }

    public int getFavoritesCount() {
        return favorites.size();
    }
}
