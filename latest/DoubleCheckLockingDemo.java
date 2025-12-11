package com.latest;

class SingletonDoubleCheckDemo
{
    private static SingletonDoubleCheckDemo instance;

    private SingletonDoubleCheckDemo(){}

    public static SingletonDoubleCheckDemo getInstance(){
        if(instance ==null){
            synchronized (SingletonDoubleCheckDemo.class){
                if (instance ==null){
                    instance = new SingletonDoubleCheckDemo();
                }
            }
        }
        return instance;
    }
}

public class DoubleCheckLockingDemo
{
    static void main()
    {
        SingletonDoubleCheckDemo obj1 = SingletonDoubleCheckDemo.getInstance();
        System.out.println(obj1);
        SingletonDoubleCheckDemo obj2 = SingletonDoubleCheckDemo.getInstance();
        System.out.println(obj2);
        System.out.println(obj1==obj2);
    }
}
