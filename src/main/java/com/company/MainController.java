package com.company;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.User;

import java.util.HashMap;
import java.util.Map;

public class MainController {

    private final UserRepository userRepository = new UserRepository();

    private Map<Long, UserEntity> map = new HashMap<>();


    public SendMessage messageHandler(Message message) {

        String text = message.getText();
        Long id = message.getChatId();

        System.out.println(id);

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(id);

        UserEntity entity = map.get( id );

        if (text.equals("/start")) {
            User user = message.getFrom();
            sendMessage.setText("Assalomu alaykum " + user.getFirstName() + " ! \n Ismingizni kiriting");

            UserEntity userEntity = new UserEntity();
            userEntity.setId( id );
            userEntity.setUserSteps( UserSteps.NAME );
            map.put( id , userEntity  );

        } else if (entity != null) {
            return registration( message, entity );
        }


        return sendMessage;
    }

    private SendMessage registration(Message message , UserEntity entity) {

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId( message.getChatId() );

        if ( entity.getUserSteps().equals( UserSteps.NAME ) ) {

            entity.setFullName( message.getText() );
            entity.setUserSteps( UserSteps.AGE );
            map.put( message.getChatId(), entity );

            sendMessage.setText( "Yoshingizni kiriting" );
        } else if (entity.getUserSteps().equals(UserSteps.AGE)) {
            entity.setAge( Integer.parseInt( message.getText() ) );
            entity.setUserSteps( UserSteps.PHONE );
            map.put( message.getChatId() , entity );
            sendMessage.setText("Telefon raqamingizni kiriting");
        } else if (entity.getUserSteps().equals(UserSteps.PHONE)) {
            entity.setPhone( message.getText() );
            userRepository.saveUser( entity );
            map.remove( message.getChatId() );
        }

        return sendMessage;
    }


}
