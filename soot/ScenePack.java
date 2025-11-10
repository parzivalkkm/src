// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScenePack.java

package soot;

import java.util.Iterator;

// Referenced classes of package soot:
//            Pack, Transform

public class ScenePack extends Pack
{

    public ScenePack(String name)
    {
        super(name);
    }

    protected void internalApply()
    {
        Transform t;
        for(Iterator iterator = iterator(); iterator.hasNext(); t.apply())
            t = (Transform)iterator.next();

    }
}
