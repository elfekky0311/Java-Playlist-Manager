/**
 * PlaylistManager.java
 * 
 * The PlaylistManager class represents the playlist manager to manage separate playlists and their respective media files.
 * It stores all information on playlists including their titles and the media file titles.
 * Additionally, it can add and remove playlists from the playlist manager and then add and remove
 * separate media files within a given playlist.
 *
 * Author: Omar Elfekky
 * Date: October 30th 2024
 */



public class PlaylistManager {
    private SLLNode<Playlist>head;
    private int numPlaylists;
    //Constructor to initialize an empty playlist
    public PlaylistManager() {
        this.head = null;
        this.numPlaylists = 0;
    }
    //Adds a new playlist to the manager
    public void addPlaylist(Playlist newPlaylist) throws PlayerException {
        //Player exception if the provided playlist is null
        if (newPlaylist == null) {
            throw new PlayerException("This playlist cannot be empty!!");
        }
        //Check for duplicate playlist name
    SLLNode<Playlist> current = head;
    while (current != null) {
        if (current.getElement().getName().equals(newPlaylist.getName())) {
            throw new PlayerException("You cannot use an already existing name!");
            }
        current = current.getNext();
        }
        //Create a new node for playlist
    SLLNode<Playlist> newNode = new SLLNode<>(newPlaylist);
    if (head == null) {
        head = newNode;
        } 
    else {
        //Go to the end of the list to add a new playlist
        current = head;
        while (current.getNext() != null) {
            current = current.getNext();
            }
        current.setNext(newNode);
        }
    numPlaylists++;
    }
    //Removes playlist by name and returns the removed playlist
    public Playlist removePlaylist(String listName) throws PlayerException {
        if (head == null) {
            //If the playlist manager is empty, throw an exception.
            throw new PlayerException("There are no playlists for you to remove.");
        }
        //Check if the head of the playlist is the one that needs to be removed, then remove it and set the second playlist as the head
        if (head.getElement().getName().equals(listName)) {
            Playlist removedPlaylist = head.getElement();
            head = head.getNext();
            numPlaylists--;
            return removedPlaylist;
        }
        //Remove a playlist in the middle of the playlist 
        SLLNode<Playlist> current = head;
        while (current.getNext() != null) {
            if (current.getNext().getElement().getName().equals(listName)) {
                Playlist removedPlaylist = current.getNext().getElement();
                current.setNext(current.getNext().getNext());
                numPlaylists--;
                return removedPlaylist;
            }
            current = current.getNext();
        }
        //If the name is not in the list, throw an exception
        throw new PlayerException(listName + " does not exist!");
    }
    //Retrieve playlist by the given name
    public Playlist getPlaylist(String listName) throws PlayerException {
        SLLNode<Playlist> current = head;

        while (current != null) {
            if (current.getElement().getName().equals(listName)) {
                return current.getElement();
            }
            current = current.getNext();
        }
        //If it does not exist, throw an exception
        throw new PlayerException(listName + " does not exist!");
    }
    //Adds the media file to a specified playlist
    public void addMediaToPlaylist(String playlistName, MediaFile media) throws PlayerException {
        SLLNode<Playlist> current = head;
        //Go through the playlist to find a playlist with the speciified name. 
        while (current != null) {
            Playlist playlist = current.getElement();
            if (playlist.getName().equals(playlistName)) {
                try {
                    //Add media file to the playlist
                    playlist.addMedia(media);
                    return;
                } 
                //catch's exception if the title isn't in the playlist.
                catch (PlayerException e) {
                    throw new PlayerException( media.getTitle() + " is already in the playlist!");
                }
            }
            current = current.getNext();
        }
        //Throws another Player Exception if the playlist name isn't in the playlist manager
        throw new PlayerException(playlistName + " does not exist!");
    }
    //Removes a media file from the specified playlist
    public MediaFile removeMediaFromPlaylist(String playlistName, String mediaTitle) throws PlayerException {
        SLLNode<Playlist> current = head;
        //Go through the playlist manager to find a specified playlist
        while (current != null) {
            Playlist playlist = current.getElement();
            if (playlist.getName().equals(playlistName)) {
                try {
                    //Remove the media file
                    return playlist.removeMedia(mediaTitle);
                } 
                //Throw an error if the playlist doesn't have it.
                catch (PlayerException e) {
                    throw new PlayerException(mediaTitle + " was not found in the playlist");
                }
            }
            current = current.getNext();
        }
        //If the playlist doesn't exist, throw an exception.
        throw new PlayerException(playlistName + "does not exist!");
    }

    // Returns a string representation of all playlists in the manager
    public String toString() {
        StringBuilder result = new StringBuilder("Playlist Manager:\n");
        SLLNode<Playlist> current = head;
        int index = 1; 
        // Traverse the list and build the string representation
        while (current != null) {
            Playlist playlist = current.getElement();
            result.append("Playlist ").append(index).append(": ").append(playlist.toString()).append("\n");
            current = current.getNext();
            index++;
        }
        return result.toString();
    }
}