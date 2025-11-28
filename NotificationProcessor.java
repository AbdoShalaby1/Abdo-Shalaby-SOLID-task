public class NotificationProcessor {
    NotificationChannel channel;

    NotificationProcessor(NotificationChannel channel)
    {
        this.channel = channel;
    }

    
    public void process(Notification notification) {
        if (notification.isValid())
        {
            channel.send(notification.getTarget(), notification.compose());
        }
    }
}
