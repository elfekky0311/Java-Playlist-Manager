/**
 * Playlist.java
 * 
 ** The Playlist class represents a playlist, working in conjunction with MediaFile.java and PlaylistManager.java.
 * It stores the media files into a playlist, allowing for adding, removing, and sorting through with the title of a media file
 * Additionally, it goes through player exceptions in each step to make sure it catches errors, while adjusting the playlist length accordingly.
 * 
 * Author: Omar Elfekky
 * Date: October 28th 2024
 */

public class Playlist{
    private String name;
    private DLLNode<MediaFile>head;
    private DLLNode<MediaFile>tail;
    private int size;

    public Playlist(String name){
       //Set the previously initialized values to name/null/0 to for an empty playlist
        this.name = name;
        this.head = null;
        this.tail = null;
        this.size = 0; 
    }
    //Handles adding a media file to the playlist, but watches for exceptions
    public void addMedia(MediaFile media) throws PlayerException {
        //When the media file is null, adding a file won't work, so, added an exception
        if (media == null) {
            throw new PlayerException("Media cannot be null!");
    }
        DLLNode<MediaFile> currentNode = head;
            while (currentNode != null) {
                //Throws another exception if there is an exisitng media file with the same title
                if (currentNode.getElement().getTitle().equals(media.getTitle())){
                    throw new PlayerException(media.getTitle() + " is already in the playlist!");
            }
            currentNode = currentNode.getNext();
    }
        DLLNode<MediaFile> newNode = new DLLNode<>(media);
        //If the playlist is currently empty, set both the tail and the head as the added media file
            if (size == 0) {
                head = tail = newNode;
        } 
            else {
                //Add new media file to the end of the playlist.
              tail.setNext(newNode);
                newNode.setPrevious(tail);
                tail = newNode;
        }
        //Increases overall size of the playlist
        size++;
    } 
  //Handles the removal of a media file from the playlist
  public MediaFile removeMedia (String title) throws PlayerException { 
    DLLNode<MediaFile> currentNode = head;
    while (currentNode != null) {
        //Search for media file in the playlist with the same title as the one to be removed
        if (currentNode.getElement().getTitle().equals(title)){
            MediaFile removedMedia = currentNode.getElement();
            //If the head of the playlist is the media needed to be removed, remove it and set the second piece of media as the head
            if (currentNode.getPrevious() != null) {
                currentNode.getPrevious().setNext(currentNode.getNext());
            } 
            else {
                head = currentNode.getNext();
            }
            //Hanldes the removal of a media file in the middle of the playlist
            if (currentNode.getNext() != null) {
                currentNode.getNext().setPrevious(currentNode.getPrevious());
            }
            else {
                //If the media file being removed is at the tail, set the second last file to the tail
                tail = currentNode.getPrevious();
            }
            //Lowers the overall size of the playlist
            size--;
            return removedMedia;
            }
        currentNode = currentNode.getNext();
        }
        //Throws an exception if the media file needing to be removed is not in the playli
        throw new PlayerException("There is no media file called " + title);
    }
    //Handles the retrieval of the next media file after a specified title.
    public MediaFile getNextMedia(String currentTitle) throws PlayerException {
        //Throws exception if the playlist is empty
        if (size == 0) {
            throw new PlayerException("The playlist is empty!");
        }
        //If we are at the end of the playlist (currentTitle == null), return the first media file 
        if (currentTitle == null) {
            return head.getElement();
        }

        DLLNode<MediaFile> currentNode = head;
        //Goes forward through the playlist to find the specified media file
        while (currentNode != null) {
            //Check if the current media file's title matches the specified title, if not go next
            if (currentNode.getElement().getTitle().equals(currentTitle)) {
                if (currentNode.getNext() != null) {
                    return currentNode.getNext().getElement();
                } 
                else {
                    //If the current media file is at the tail, go back to the head
                    return head.getElement();
                }
            }
            currentNode = currentNode.getNext();
        }
        //If the specified media file isn't in the playlist, throw exception
        throw new PlayerException(currentTitle + " was not found!");
    }
    public MediaFile getPreviousMedia(String currentTitle) throws PlayerException {
        //Throws an exception if the playlist is empty
        if (size == 0) {
            throw new PlayerException("The playlist is empty!");
        }
        //If the current media file is null (at the head) return back to the tail
        if (currentTitle == null) {
            return tail.getElement();
        }

        DLLNode<MediaFile> currentNode = head;
        //Goes backwards through playlist to find the specified media title, i
        while (currentNode != null) {
            //Check if the current media file's title matches the specified title, if not, go back
            if (currentNode.getElement().getTitle().equals(currentTitle)) {
                if (currentNode.getPrevious() != null) {
                    return currentNode.getPrevious().getElement();
                } 
                else {
                    return tail.getElement();
                }
            }
            currentNode = currentNode.getNext();
        }
        throw new PlayerException(currentTitle + " was not found!");
    }
    //Gets the new size of the playlist
    public int getSize(){
        return size;
    }
    //Gets the name of the playlist
    public String getName() {
        return name;
    }

    public String toString() {
            // Create a StringBuilder to build the playlist string representation
            // Start with the playlist name
        StringBuilder playlistStr = new StringBuilder("Playlist: " + name + "\n");
        DLLNode<MediaFile> currentNode = head;
        int index = 1;
        //Go through every media file in the list
        while (currentNode != null) {
            // Append the index and string representation of the current media file
            playlistStr.append(index).append(". ").append(currentNode.getElement().toString()).append("\n");
            currentNode = currentNode.getNext();
            index++;
        }
        return playlistStr.toString().trim();
    }

}