package bridge;


public class BridgeDemo {
    public static void main(String[] args) {
        Device tv = new TV();
        Device radio = new Radio();

        RemoteControl tvRemote = new RemoteControl(tv);
        AdvancedRemote radioRemote = new AdvancedRemote(radio);

        System.out.println(" Using TV Remote ");
        tvRemote.togglePower();
        tvRemote.volumeUp();
        tvRemote.togglePower();

        System.out.println("\n Using Radio Remote ");
        radioRemote.togglePower();
        radioRemote.volumeUp();
        radioRemote.mute();
        radioRemote.togglePower();
    }
}
