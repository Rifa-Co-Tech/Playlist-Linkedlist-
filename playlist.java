public class playlist {

    class Song {
        String title;
        Song next;

        Song(String title) {
            this.title = title;
            this.next = null;
        }
    }

    private Song head;

   
    public void addSong(String title) {
        Song newSong = new Song(title);
        if (head == null) {
            head = newSong;
        } else {
            Song temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newSong;
        }
        System.out.println("Lagu \"" + title + "\" ditambahkan ke playlist");
    }

 
    public void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist masih kosong");
            return;
        }
        System.out.println("Daftar Lagu:");
        Song temp = head;
        int no = 1;
        while (temp != null) {
            System.out.println(no + ". " + temp.title);
            temp = temp.next;
            no++;
        }
    }

    
    public static void main(String[] args) {
        playlist pl = new playlist();
        pl.addSong("Laskar Pelangi");
        pl.addSong("Dan - Sheila On 7");
        pl.addSong("Kisah Kasih di Sekolah");
        pl.displayPlaylist();
    }
}
