// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Value.java

package pxb.android.arsc;


public class Value
{

    public Value(int type, int data, String raw)
    {
        this.type = type;
        this.data = data;
        this.raw = raw;
    }

    public String toString()
    {
        if(type == 3)
            return raw;
        else
            return String.format("{t=0x%02x d=0x%08x}", new Object[] {
                Integer.valueOf(type), Integer.valueOf(data)
            });
    }

    public final int data;
    public String raw;
    public final int type;
}
