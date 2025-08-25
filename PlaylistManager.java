import java.util.*;

public class PlaylistManager {
    private ArrayList<String> playlist;                 // current playlist
    private Stack<ArrayList<String>> undoStack;         // stores previous states
    private Stack<ArrayList<String>> redoStack;         // stores states after undo

    public PlaylistManager() {
        playlist = new ArrayList<>();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // Helper: make a deep copy of the playlist
    private ArrayList<String> copyPlaylist() {
        return new ArrayList<>(playlist);
    }

    // Add song
    public void addSong(String song) {
        undoStack.push(copyPlaylist());
        redoStack.clear();
        playlist.add(song);
        System.out.println("Song added: " + song);
    }

    // Remove last song
    public void removeLastSong() {
        if (playlist.isEmpty()) {
            System.out.println("No songs to remove.");
            return;
        }
        undoStack.push(copyPlaylist());
        redoStack.clear();
        String removed = playlist.remove(playlist.size() - 1);
        System.out.println("Song removed: " + removed);
    }

    // Undo
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        redoStack.push(copyPlaylist());
        playlist = undoStack.pop();
        System.out.println("Undo successful.");
    }

    // Redo
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        undoStack.push(copyPlaylist());
        playlist = redoStack.pop();
        System.out.println("Redo successful.");
    }

    // View playlist
    public void viewPlaylist() {
        if (playlist.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }
        System.out.println("Your Playlist:");
        for (int i = 0; i < playlist.size(); i++) {
            System.out.println((i + 1) + ". " + playlist.get(i));
        }
    }
}
