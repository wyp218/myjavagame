package com.game.core;

public class Mage extends Role{
    public Mage(String name){
        super(name,80);
    }
    @Override
    public void attack(){
        System.out.println(getName()+"使用吟唱技能:");
    }
    public void heal(){
        System.out.println(getName()+"使用了小药水");
    }
}
