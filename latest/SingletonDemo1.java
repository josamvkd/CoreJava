package com.latest;

class SingletonClass
{
    private static SingletonClass obj = new SingletonClass();

    private SingletonClass()
    {
    }

    public static SingletonClass getInstance()
    {
        return obj;
    }
}

public class SingletonDemo1
{
    static void main()
    {
        SingletonClass obj1 = SingletonClass.getInstance();
        System.out.println(obj1);
        SingletonClass obj2 = SingletonClass.getInstance();
        System.out.println(obj2);
        System.out.println(obj1 == obj2);
    }
}
