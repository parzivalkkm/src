// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalBitSetPacker.java

package soot.util;

import java.util.Iterator;
import soot.Body;
import soot.Local;

// Referenced classes of package soot.util:
//            Chain

public class LocalBitSetPacker
{

    public LocalBitSetPacker(Body body)
    {
        this.body = body;
    }

    public void pack()
    {
        int n = body.getLocalCount();
        locals = new Local[n];
        oldNumbers = new int[n];
        n = 0;
        Local local;
        for(Iterator iterator = body.getLocals().iterator(); iterator.hasNext(); local.setNumber(n++))
        {
            local = (Local)iterator.next();
            locals[n] = local;
            oldNumbers[n] = local.getNumber();
        }

    }

    public void unpack()
    {
        for(int i = 0; i < locals.length; i++)
            locals[i].setNumber(oldNumbers[i]);

        locals = null;
        oldNumbers = null;
    }

    public int getLocalCount()
    {
        return locals != null ? locals.length : 0;
    }

    private final Body body;
    private Local locals[];
    private int oldNumbers[];
}
