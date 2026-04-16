package com.game.core;

public abstract class Role implements Fightable{
    public static int totalRoles=0;
    //公共的(都可以看到)静态记录一共多少个英雄
    private String name;//私有的名字，不能修改
    protected int hp;//英雄可以改变血量
    public Role(String name,int hp){
        this.name=name;
        this.hp=hp;
        totalRoles++;
    }//构造一个角色的方法
    public String getName(){
        return name;
    }
    public int gethp(){
        return hp;
    }
}