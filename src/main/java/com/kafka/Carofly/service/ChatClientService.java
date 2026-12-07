//WID(7/12/2026)(Sarthak Mittal(DegamieSign))(Update#bychatmessage)

package com.kafka.Carofly.service;

import com.kafka.Carofly.dto.ChatMessage;
import com.kafka.Carofly.dto.PlayerConsumerdto;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ChatClientService {
  public   ChatMessage chatMessage;
    void updatebymessage(ChatMessage chatMessage){
        getbychatmessage(chatMessage)+setchatmessage(chatMessage)+1;
    }

    private void getbychatmessage(ChatMessage chatMessage) {
    }



    void setchatmessage(ChatMessage chatMessage){
        this.chatMessage=chatMessage;
    }
    ThreadPoolTaskExecutor getThreadPoolTaskExecutor(ThreadPoolTaskExecutor threadPoolTaskExecutor){
        return threadPoolTaskExecutor;
    }
    ChatClientService(ThreadPoolTaskExecutor threadPoolTaskExecutor){
        this.threadPoolTaskExecutor= threadPoolTaskExecutor;
    }
    void setTaskExecutor(ThreadPoolTaskExecutor taskExecutor) {
        this.threadPoolTaskExecutor = taskExecutor;
    }

    ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();

    @Async("aiTaskExecutor-player")
    public ChatMessage generateaiasyncResponse(ChatMessage chatMessage) {
        String reply = "AI Response(Async)" + chatMessage.getMessage();
        return chatMessage;
    }
}

//}


//    taskExecutor.setMaxPoolSize(150);
//    taskExecutor.initialize();
