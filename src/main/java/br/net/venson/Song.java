package br.net.venson;

class Song {
    private String title;
    private String filePath;
    private boolean isFavorite;

    public Song(String title, String filePath) {
        this.title = title;
        this.filePath = filePath;
        this.isFavorite = false;
    }

    public String getTitle() {
        return title;
    }

    public String getFilePath() {
        return filePath;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}