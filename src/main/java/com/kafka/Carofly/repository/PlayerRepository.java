//WID(09/12/2026)(Sarthak Mittal)(DegamieSign)(Finding#playercount)
package com.kafka.Carofly.repository;

import com.kafka.Carofly.dto.PlayerConsumerdto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<String, PlayerConsumerdto>{
    List<Integer>savebyplayerpos(Integer playerpos);
    List<Integer>finabyplayerpos(Integer playerpos);
    List<Integer>existsbyplayerscore(int playerscore);
    List<Integer>updatebyplayerscore(int playerscore);
    List<Integer>findbyplayercount(Integer playercount);
   List<String> existsbyplayermodifiedDate(Date playermodifiedDate);
    List<String>updatebyplayerModifiedDate(Date playermodifiedDate);
    List<String>savebyplayerModifiedDate(Date playermodifiedDate);
    List<String>findbyplayerspeedaccuracy(int playerspeedaccuracy );
    List<String>existsbyplayerspeedaccuracy(int playerspeedaccuracy);
List<String>updatebyplayerspeedaccuracy(int playerspeedaccuracy);
    List<String>savebyplayerspeedaccuracy(int playerspeedaccuracy);
     List<Float>savebyplayerIdAsfloat(float playeridasfloat);

    List<Float>findbyplayerIdAsfloat(float playeridasfloat);
    List<String>findbyplayerModifiedDate(Date playermodifiedDate);
    List<String>savebyplayerscore(int playerscore);
    List<String>findByplayerspeed(int playerspeed);
    List<String>findByplayerSpeedAccuracy(int playerspeedaccuracy);
    List<String>findByplayerCreatedDate(Date playercreatedDate);
    public List<String>findByplayer score(int playerscore);
    public List<String>savebyplayerid(String playerId);
    public List<String>findbyplayername(String playername);
}
