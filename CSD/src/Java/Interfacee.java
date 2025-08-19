package Java;
class Phone{
	void voicecall() {
		System.out.println("Make voice calls");
	}
	void sms() {
		System.out.println(" We can send sms");
	}
}
interface Camera{
	void click();
	void record();
}
interface Player{
	void play();
	void pause();
	void stop();
}
interface insta{
	void like();
	void comment();
	void download();
}
class Smartphone extends Phone implements Camera,Player,insta{
	public void click() {
		System.out.println("You can make multiple click");
	}
	public void record() {
		System.out.println("U can record video");
	}
	public void play() {
		System.out.println("Play the songs");
	}
	public void pause() {
		System.out.println("Pause the songs");
	}
	public void stop() {
		System.out.println("Stop the songss");
	}
	public void like() {
		System.out.println("Liked ur post");
	}
	public void comment() {
		System.out.println("Someone commented to ur post");
	}
	public void download() {
		System.out.println("Video has been successfully downloaded");
	}
}

public class Interfacee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Smartphone o=new Smartphone();
		o.voicecall();
		o.sms();
		o.click();
		o.record();
		o.play();
		o.pause();
		o.stop();
		o.like();
		o.comment();
		o.download();

	}

}
