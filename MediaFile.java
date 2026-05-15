/**
 * MediaFile.java
 * 
 * The MediaFile class represents a given, specific, media file,
 * working alongside Playlist.java and PlaylistManager.java to create a working playlist. 
 * Specifically, the MediaFile class stores/retrieves the title, artist, duration and type of file
 * by using setter and getter methods.
 * 
 * Author: Omar Elfekky
 * Date: October 28th 2024
 */


public class MediaFile {
    private String title;
    private String artist; 
    private int durationSeconds;
    private String fileType;

    public MediaFile(String title, String artist, int durationSeconds, String fileType){
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
        this.fileType = fileType;
    }
    //Gets the title of the media file
    public String getTitle(){
        return title;
    }
    // Gets the artist's name
    public String getArtist(){
        return artist;
    }
    //Gets the length of the media file (in seconds)
    public int getDurationSeconds(){
        return durationSeconds;
    }
    //Gets the type of media file it is
    public String getFileType(){
        return fileType;
    }
    //Converts the duration into minutes and seconds format
    public String toString() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;

    return title + " - " + artist + " (" + minutes + ":" + String.format("%02d", seconds) + ")"; //Uses %02d to get the seconds value
    }
}