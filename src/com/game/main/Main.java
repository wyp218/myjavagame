package com.game.main;
import com.game.core.Hero;
import com.game.core.Mage;
import com.game.core.Role;
public class Main {
    public static void main(String[] args){
        Role r1=new Hero("亚瑟");
        Role r2=new Mage("安其拉");
        r1.attack();
        r2.attack();
        Hero h=(Hero) r1;
        h.heal();
        h.heal(50);
        Hero.Weapon sword=h.new Weapon();
        sword.show();
        System.out.println("角色数量为："+Role.totalRoles);
    }
}
