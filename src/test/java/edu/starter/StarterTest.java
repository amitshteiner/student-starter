package edu.starter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class StarterTest {
 @Test void clampingIsCorrect(){assertEquals(10,Checks.within(12,0,10));}
 @Test void missingNumberIsRejected(){assertEquals(-1,ConsoleChoice.read(new java.util.Scanner("abc\n"),1,4));}



 @Test
    void T01() {

        player p = new Standard();


        assertEquals(100, p.get_hp());
        assertEquals(10, p.getdamage());

        p.setDefence(true);
        int hpBefore = p.get_hp();
        p.takedamage(10);
        int damageBlocked = 10 - (hpBefore - p.get_hp());

        assertEquals(5, damageBlocked);
    }
        @Test
    void T02() {

        player p = new Guardian();


        assertEquals(130, p.get_hp());
        assertEquals(8, p.getdamage());

        p.setDefence(true);
        int hpBefore = p.get_hp();
        p.takedamage(10);
        int damageBlocked = 10 - (hpBefore - p.get_hp());

        assertEquals(7, damageBlocked);
    }
            @Test
    void T03() {

        player p = new Striker();


        assertEquals(80, p.get_hp());
        assertEquals(12, p.getdamage());

        p.setDefence(true);
        int hpBefore = p.get_hp();
        p.takedamage(10);
        int damageBlocked = 10 - (hpBefore - p.get_hp());

        assertEquals(5, damageBlocked);
    }
    @Test
    void T04(){
    player p = new Guardian();
    p.setDefence(true);
    p.takedamage(10);
    assertEquals(127 ,p.get_hp());
    }
    @Test
    void T05(){
    player p = new Striker();
    p.setDefence(true);
    p.takedamage(10);
    assertEquals(75 ,p.get_hp());
    }
    @Test
    void T06(){
    player p = new Guardian();
    p.setDefence(true);
    p.takedamage(200);
    assertEquals(0 ,p.get_hp());
    }
    @Test
    void T07(){
    player p = new Striker();
    p.takedamage(10);
    p.heal(25);
    assertEquals(80, p.get_hp());
    }
    @Test
    void T09(){
    player p = new Standard();
    enemy e = new enemy(100,10);
    int hp = e.getHp();
    p.special(e);
    int dam = hp - e.getHp();
    assertEquals(2,p.get_rec());
    assertEquals(15,dam);

    }
    @Test
    void T10(){
    player p = new Standard();
    enemy e = new enemy(100,10);
    p.special(e);
    int hp = e.getHp();
    p.special(e);
    assertEquals(2,p.get_rec());
    assertEquals(hp,e.getHp());


    }
    @Test
    void T14(){
    player p = new Standard();
    p.setDefence(true);
    p.takedamage(10);
    assertEquals(95 ,p.get_hp());
    p.takedamage(10);
    assertEquals(85 ,p.get_hp());
    }
    @Test
    void Guardianminus129(){
        player p = new Guardian();
        p.takedamage(129);
        assertEquals(1,p.get_hp());
    }
    @Test
    void Guardianminus130(){
        player p = new Guardian();
        p.takedamage(130);
        assertEquals(0,p.get_hp());
    }
    @Test
    void Guardianminus131(){
        player p = new Guardian();
        p.takedamage(131);
        assertEquals(0,p.get_hp());
    }
    @Test
    void Guardianspecialtwice(){
        player p = new Guardian();
        enemy e = new enemy(100,10);
        p.special(e);
        int hp = e.getHp();
        p.special(e);
        assertEquals(2,p.get_rec());
        assertEquals(hp,e.getHp());
    }
    @Test
    void metamorphicPowerUpgrade() {
        player before = new Guardian();
        player upgraded = new Guardian();

        upgraded.powerup();

        assertEquals(before.getdamage() + 2, upgraded.getdamage());
        assertEquals(before.get_hp(), upgraded.get_hp());
    }

}
