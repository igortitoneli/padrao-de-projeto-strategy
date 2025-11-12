import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestNotification {

    @Test
    public void deveEnviarEmail() {
        assertEquals(
            "enviando email para teste@teste.com com conteudo email de teste",
            NotificationService.getInstance().sendNotification(new EmailNotification("teste@teste.com", "email de teste"))
        );
    }

    @Test
    public void deveEnviarPush() {
        assertEquals(
            "enviando push para 32 91234-5678 com conteudo push de teste",
            NotificationService.getInstance().sendNotification(new PushNotification("32 91234-5678", "push de teste"))
        );
    }

    @Test
    public void deveEnviarSMS() {
        assertEquals(
            "enviando sms para 32 91234-5678 com conteudo sms de teste",
            NotificationService.getInstance().sendNotification(new SMSNotification("32 91234-5678", "sms de teste"))
        );
    }

}
