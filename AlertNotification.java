public class AlertNotification extends Notification{
    private Integer priority;

    public AlertNotification(String id, String userId, String target, String preferredChannel, Integer priority) {
        super(id, userId, target, preferredChannel);
        this.priority = priority;
    }

    @Override
    public boolean isValid()
    {
        // validation logic other than constructor related, because it will always construct
        return true;
    }
}