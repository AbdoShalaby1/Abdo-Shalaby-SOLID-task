public class Notification {
    private String id;
    protected String userId;
    private String target;
    protected String preferredChannel;

    public Notification(String id, String userId, String target,
                        String preferredChannel) {
        this.id = id;
        this.userId = userId;
        this.target = target;
        this.preferredChannel = preferredChannel;
    }

    public String getTarget() { return target; }

    public String compose()
    {
        return preferredChannel + " Notification " + this.id;
    }

    public boolean isValid()
    {
        // always true unless child classes say otherwise
        return true;
    }
}
