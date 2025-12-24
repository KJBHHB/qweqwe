package system.message;

import com.rabbitmq.client.Channel;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.listener.api.RabbitListenerErrorHandler;
import org.springframework.amqp.rabbit.support.ListenerExecutionFailedException;
import org.springframework.stereotype.Component;

@CommonsLog
@Component(AuthLogErrorHandler.ID)
public class AuthLogErrorHandler implements RabbitListenerErrorHandler {
    public static final String ID="authLogErrorHandler";
    @Override
    public Object handleError(Message message, Channel channel, org.springframework.messaging.Message<?> message1, ListenerExecutionFailedException e) throws Exception {
        log.error(e.getMessage());
        return null;
    }
}
