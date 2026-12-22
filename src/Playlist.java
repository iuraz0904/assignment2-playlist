public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity){
        if (name == null || name.isBlank()){
            this.name = "New playlist";
        } else{
            this.name = name;
        } 
        if (capacity < 1){
            capacity = 1;
        } else if (capacity > 100){
            capacity = 100;
        }
        this.songs = new Song[capacity];
        this.count = 0;
    }
    
    public String getName() { return name; }
    public int getCount() { return count; }
    public int  getCapacity() { return songs.length; }

    public boolean add(Song s){
        if (s == null || count == songs.length){
            return false;
        }
        for(int i=0; i < count; i++){
            if (songs[i] == s){
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }
    
    public Song get(int index){
        if (index < 0 || index >= count){
            return null;
        } else{
            return songs[index];
        }
    }

    public Song remove(int index){
        if (index < 0 || index >= count){
            return null;
        }
        Song removed = songs[index];
        for(int i=index; i < count - 1; i++){
            songs[i]=songs[i+1];
        }
        count--;
        songs[count] = null;
        return removed;
    }

    public boolean moveUp(int index){
        if (index <= 0 || index >= count){
            return false;
        }
        Song s = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = s;
        return true;
    }

    public void playAll(){
        for(int i=0; i < count; i++){
            songs[i].play();
        }
    }

    public int totalSeconds(){
        int total = 0;
        for(int i=0; i < count; i++){
            total += songs[i].getSeconds();
        }
        return total;
    }

    public Song mostPlayed(){
        Song champion = null;
        for(int i=0; i < count; i++){
            if(champion == null || songs[i].getPlays() > champion.getPlays()){
                champion = songs[i];
            }
        }
        return champion;
    }

    public Song[] getSongs(){
        Song[] copy = new Song[count];
        for(int i=0; i < count; i++){
            copy[i] = songs[i];
        }
        return copy;
    }

    @Override
    public String toString(){
        int min = totalSeconds() / 60;
        int sec = totalSeconds() % 60;
        return name + "(" + count + "/" + getCapacity() + ") total time: " + String.format("%d:%02d", min, sec);
    }

    public void printReport(){
        System.out.println(toString());
        for(int i=0; i < count; i++){
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }
}
