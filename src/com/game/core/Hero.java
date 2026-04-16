package com.game.core;

public class Hero extends Role{
    //英雄类
    public Hero(String name){
        super(name,100);//先生命继承一下role的构造方法
    }
    //武器类
    public class Weapon{
        private String weaponname="大宝剑";
        public void show(){
            System.out.println(getName()+"挥舞着"+weaponname+"当前状态："+gethp());
        }
    }
    @Override
    public void attack(){
        System.out.println(getName()+"发动了华丽的攻击");
    }
    public void heal(){
        this.hp=this.hp+10;
        System.out.println(getName()+"喝了小药hp+10");
    }
    public void heal(int amount){
        this.hp=this.hp+20;
        System.out.println(getName()+"喝了大药hp"+amount);
    }
}
