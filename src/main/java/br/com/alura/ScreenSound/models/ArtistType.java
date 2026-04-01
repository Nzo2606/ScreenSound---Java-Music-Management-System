package br.com.alura.ScreenSound.models;

public enum ArtistType {
    SOLO("solo"),
    DUO ("duo"),
    BAND("band");

    private String userCategory;

    ArtistType(String userCategory) {
        this.userCategory = userCategory;
    }

    public static ArtistType fromString(String text){
        for (ArtistType artistType : ArtistType.values()){
            if (artistType.userCategory.equals(text)){
                return artistType;
            }
        }
        throw new IllegalArgumentException("No category found for the given string!");
    }
}
