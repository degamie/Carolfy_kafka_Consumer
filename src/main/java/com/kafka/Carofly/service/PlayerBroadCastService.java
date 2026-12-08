//WID(8/12/2026)(Sarthak Mittal(Degamiesign)(PlayerBroadCastService)(Scaling#PlayerMoves)#1
package com.kafka.Carofly.service;

import com.kafka.Carofly.config.JwtUtil;
import com.kafka.Carofly.dto.PlayerConsumerdto;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Collections;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
@Transactional(readOnly = true)
@Service
public class PlayerBroadCastService {
    JwtUtil jwtUtil;
    void scalebyplayermoves(int playermoves){
        playermoves*=1;
    }

    void existsbyplayermoves(int playermoves){
        if(playermoves!=0)getplayermoves(playermoves);
        else getplayermoves(0);
    }
    void incraseplayermoves(int playermoves){
        playermoves+=1;
    }
    int playerspeed=0;
    void updateeByplayermoves(int playermoves){
        getplayermoves(playermoves)+setplayermoves(playermoves)+1;
    }

    private int getplayermoves(int playermoves) {
        return playermoves;
    }

    void scaleplayerspeed(int playerspeed){
        playerspeed*=1;
    }
    void incrementplayerspeed(int playerspeed){
        playerspeed+=1;
    }
    void existsbyplayerspeed(int playerspeed){
        if(playerspeed!=0)getplayerspeed(playerspeed);
        else getplayerspeed(0);
    }
    Logger logger;

    void updatebyplayerspeed(int playerspeed){
        getplayerspeed(playerspeed)+setPlayerspeed(playerspeed)+1;
    }

    private int getplayerspeed(int playerspeed) {
        return playerspeed;
    }

    void setPlayerspeed(int playerspeed){
        this.playerspeed=playerspeed;
    }
    void increaseplayerspeed(int playerspeed){
        playerspeed+=1;
        System.out.println("playerspeed has been increased"+playerspeed);
    }
    void updateByplayermoves(int moves,PlayerConsumerdto playerConsumerdto){
        getplayermoves(moves,playerConsumerdto)+setplayermoves(moves,playerConsumerdto)+1;
    }
    private int  getplayermoves(int moves, PlayerConsumerdto playerConsumerdto) {
         moves+=playerConsumerdto.getPlayerSpeed(playerspeed);
        return moves;
    }




    void setplayermoves(int moves,PlayerConsumerdto playerConsumerdto){
        this.playerConsumerdto=playerConsumerdto;
    }
    void handleplayermoves(int moves,int cnt,PlayerConsumerdto playerConsumerdto) throws RuntimeException{
        try{
            setplayermoves(moves,playerConsumerdto)+=incrementPlayermoves(moves,cnt,playerConsumerdto);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        finally {
            logger.info("Player Moves are being handled:"+moves);
        }
    }
    void incrementPlayermoves(int moves,int cnt,PlayerConsumerdto playerConsumerdto){
        if(playerConsumerdto.length()!=0){
            cnt+=moves;
        }else cnt=0;
        return cnt;
    }
    void updateByplayer(PlayerConsumerdto playerConsumerdto){
        getplayer(playerConsumerdto)+setplayer(playerConsumerdto)+1;
    }
    private PlayerConsumerdto getplayer(PlayerConsumerdto playerConsumerdto) {
        return playerConsumerdto;
    }




    void setplayer(PlayerConsumerdto player){
        this.player=player;
    }
    Object playerpayload;

    void updateByPlayerPayload(Object playerpayload){
        getPlayerpayload(playerpayload)+setPlayerpayload(playerpayload)+1;
    }



    Object getPlayerpayload(Object playerpayload){
        return playerpayload;
    }

    void setPlayerpayload(Object playerpayload){
        this.playerpayload=playerpayload;
    }

    @Autowired
    PlayerConsumerdto playerConsumerdto;
    User player;
    Stream<PlayerConsumerdto> handleplayerbroadcastservice(PlayerBroadCastService playerBroadCastService)throws Exception {
        Stream<PlayerConsumer>playerConsumerStream = Stream.empty();
        boolean Isplayerid=false;
        String playerid=null;
        return playerConsumerStream
                          .filter(playerid)
                         .anyMatch(Isplayerid==true)
                         .limit(250)
                        .skip(playerid.toUpperCase())
                        .allMatch(playerid.toLowerCase())
                       .collect(Collections.sort(simpMessagingTemplate.convertAndSendToUser(player,playerid,playerpayload));
    }
    void existsBySimpleMessagingTemplate(SimpMessagingTemplate simpMessagingTemplate){
        if(simpMessagingTemplate!=null)getSimpleMessageTemplate(simpMessagingTemplate);
        else getSimpleMessageTemplate(null);
    }
    void updateBYSimpMessagingTemplate(SimpMessagingTemplate simpMessagingTemplate){
        getSimpleMessageTemplate(simpMessagingTemplate)+setSimpMessagingTemplate(simpMessagingTemplate)+1;
    }
    void existsByplayerbroadcastservice(PlayerBroadCastService playerBroadCastService){
        if(playerBroadCastService.exists())getplayerbroadcastservice(playerBroadCastService);
        else getplayerbroadcastservice(null);
    }
    void updatebyplayerbroadcastserivce(PlayerBroadCastService playerBroadCastService){
        getplayerbroadcastservice(playerBroadCastService)+setplayerbroadcastservice(playerBroadCastService)+1;
    }
    private PlayerBroadCastService playerbroadcastservice;

    private void setplayerbroadcastservice(PlayerBroadCastService playerBroadCastService) {
        this.playerbroadcastservice=playerBroadCastService;
    }
    private PlayerBroadCastService getplayerbroadcastservice(PlayerBroadCastService playerBroadCastService) {
        return playerBroadCastService;
    }
    @Async("consumer-player-async")
    void updateByjwtUtil(JwtUtil jwtUtil){
        getjwtUtil(jwtUtil)+setJwtUtil(jwtUtil)+1;
    }
    private JwtUtil getjwtUtil(JwtUtil jwtUtil) {
        return jwtUtil;
    }
    void setJwtUtil(JwtUtil jwtUtil){
        this.jwtUtil=jwtUtil;
    }
    public JwtUtil jwtUtil;
    public PlayerBroadCastService(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }
    SimpMessagingTemplate simpMessagingTemplate;
    void setSimpMessagingTemplate(SimpMessagingTemplate simpMessagingTemplate){
        this.simpMessagingTemplate=simpMessagingTemplate;
    }
    public final SimpMessagingTemplate getSimpleMessageTemplate() {
        return simpMessagingTemplate;
    }
}
