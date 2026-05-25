package Consumer.com.example.Consumer_svc.DTO;

public record UserRegisteredEvent (
    String userId,
    String name,
    String email
)
{
}
