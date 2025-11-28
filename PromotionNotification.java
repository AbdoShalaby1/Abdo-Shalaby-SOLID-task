import java.time.LocalDate;

public class PromotionNotification extends Notification{
    private LocalDate expiryDate;
    private UserRepository userRepository;

    public PromotionNotification(String id, String userId, String target, String preferredChannel, UserRepository userRepository) {
        super(id, userId, target, preferredChannel);
        this.userRepository = userRepository;
    }

    @Override
    public boolean isValid()
    {
        if (userRepository.getLocation(userId).equals("EU"))
        {
            System.out.println("Filtered PROMOTION for EU user");
            return false;
        }
        return true;
    }
}
