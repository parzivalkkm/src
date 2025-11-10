// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomUtil.java

package ch.qos.logback.core.testUtil;

import java.util.Random;

public class RandomUtil
{

    public RandomUtil()
    {
    }

    public static int getRandomServerPort()
    {
        int r = random.nextInt(20000);
        return r + 1024;
    }

    public static int getPositiveInt()
    {
        int r = random.nextInt();
        if(r < 0)
            r = -r;
        return r;
    }

    private static Random random = new Random();

}
