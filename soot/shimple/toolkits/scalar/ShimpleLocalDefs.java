// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleLocalDefs.java

package soot.shimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.shimple.ShimpleBody;
import soot.toolkits.scalar.LocalDefs;
import soot.util.Chain;

public class ShimpleLocalDefs
    implements LocalDefs
{

    public ShimpleLocalDefs(ShimpleBody sb)
    {
        if(!sb.isSSA())
            throw new RuntimeException("ShimpleBody is not in proper SSA form as required by ShimpleLocalDefs. You may need to rebuild it or use SimpleLocalDefs instead.");
        Chain unitsChain = sb.getUnits();
        localToDefs = new HashMap(unitsChain.size() * 2 + 1, 0.7F);
        for(Iterator iterator = unitsChain.iterator(); iterator.hasNext();)
        {
            Unit unit = (Unit)iterator.next();
            Iterator iterator1 = unit.getDefBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox vb = (ValueBox)iterator1.next();
                soot.Value value = vb.getValue();
                if(value instanceof Local)
                    localToDefs.put(value, Collections.singletonList(unit));
            }
        }

    }

    public List getDefsOf(Local l)
    {
        List defs = (List)localToDefs.get(l);
        if(defs == null)
            throw new RuntimeException("Local not found in Body.");
        else
            return defs;
    }

    public List getDefsOfAt(Local l, Unit s)
    {
        boolean defined = false;
        Iterator iterator = s.getUseBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator.next();
            if(!vb.getValue().equals(l))
                continue;
            defined = true;
            break;
        } while(true);
        if(!defined)
            throw new RuntimeException((new StringBuilder()).append("Illegal LocalDefs query; local ").append(l).append(" is not being used at ").append(s).toString());
        else
            return getDefsOf(l);
    }

    protected Map localToDefs;
}
