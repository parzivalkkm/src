// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pair.java

package polyglot.util;


public class Pair
{

    public Pair(Object p1, Object p2)
    {
        part1 = p1;
        part2 = p2;
    }

    public Object part1()
    {
        return part1;
    }

    public Object part2()
    {
        return part2;
    }

    Object part1;
    Object part2;
}
