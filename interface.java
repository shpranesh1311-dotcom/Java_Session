interface GPS {
    void navigate();          
}
interface MusicPlayer {
    void playMusic();
}
class Car implements GPS,MusicPlayer{
    //implementing GPS method
    public void navigate(){
        System.out.println("GPS Navigation started");
    }
    //implementibg musicplayer method
    public void playMusic(){
        System.out.println("Music Started");
    }
}
public class Music{
    public static void main(String[] args){
        Car obj = new Car();
        obj.navigate();
        obj.playMusic();
    }
}

