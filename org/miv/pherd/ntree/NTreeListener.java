// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NTreeListener.java

package org.miv.pherd.ntree;


// Referenced classes of package org.miv.pherd.ntree:
//            Anchor

public interface NTreeListener
{

    public abstract void cellAdded(Object obj, Object obj1, Anchor anchor, Anchor anchor1, int i, int j);

    public abstract void cellRemoved(Object obj);

    public abstract void cellData(Object obj, String s, Object obj1);
}
