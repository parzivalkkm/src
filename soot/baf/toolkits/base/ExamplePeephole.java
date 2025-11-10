// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExamplePeephole.java

package soot.baf.toolkits.base;

import java.util.Iterator;
import soot.*;
import soot.baf.InstanceCastInst;

// Referenced classes of package soot.baf.toolkits.base:
//            Peephole

public class ExamplePeephole
    implements Peephole
{

    public ExamplePeephole()
    {
    }

    public boolean apply(Body b)
    {
        boolean changed = false;
        Iterator it = b.getUnits().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof InstanceCastInst)
            {
                it.remove();
                changed = true;
            }
        } while(true);
        return changed;
    }
}
