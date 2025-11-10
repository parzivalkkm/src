// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResEntry.java

package pxb.android.arsc;


// Referenced classes of package pxb.android.arsc:
//            ResSpec

public class ResEntry
{

    public ResEntry(int flag, ResSpec spec)
    {
        this.flag = flag;
        this.spec = spec;
    }

    public final int flag;
    public final ResSpec spec;
    public Object value;
    int wOffset;
}
