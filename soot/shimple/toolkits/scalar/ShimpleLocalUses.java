// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleLocalUses.java

package soot.shimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.shimple.ShimpleBody;
import soot.toolkits.scalar.LocalUses;
import soot.toolkits.scalar.UnitValueBoxPair;
import soot.util.Chain;

public class ShimpleLocalUses
    implements LocalUses
{

    public ShimpleLocalUses(ShimpleBody sb)
    {
        localToUses = new HashMap();
        if(!sb.isSSA())
            throw new RuntimeException("ShimpleBody is not in proper SSA form as required by ShimpleLocalUses. You may need to rebuild it or use SimpleLocalUses instead.");
        Map localToUsesRef = localToUses;
        Local local;
        for(Iterator iterator = sb.getLocals().iterator(); iterator.hasNext(); localToUsesRef.put(local, new ArrayList()))
            local = (Local)iterator.next();

        for(Iterator iterator1 = sb.getUnits().iterator(); iterator1.hasNext();)
        {
            Unit unit = (Unit)iterator1.next();
            Iterator iterator2 = unit.getUseBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox box = (ValueBox)iterator2.next();
                Value value = box.getValue();
                if(value instanceof Local)
                    ((List)localToUsesRef.get((Local)value)).add(new UnitValueBoxPair(unit, box));
            }
        }

    }

    public List getUsesOf(Local local)
    {
        List uses = (List)localToUses.get(local);
        return uses == null ? Collections.emptyList() : uses;
    }

    public List getUsesOf(Unit unit)
    {
        List defBoxes = unit.getDefBoxes();
        switch(defBoxes.size())
        {
        case 0: // '\0'
            return Collections.emptyList();

        case 1: // '\001'
            Value val = ((ValueBox)defBoxes.get(0)).getValue();
            if(val instanceof Local)
                return getUsesOf((Local)val);
            else
                return Collections.emptyList();
        }
        logger.warn("Unit has multiple definition boxes?");
        List usesList = new ArrayList();
        Iterator iterator = defBoxes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox next = (ValueBox)iterator.next();
            Value def = next.getValue();
            if(def instanceof Local)
                usesList.addAll(getUsesOf((Local)def));
        } while(true);
        return usesList;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/toolkits/scalar/ShimpleLocalUses);
    protected Map localToUses;

}
