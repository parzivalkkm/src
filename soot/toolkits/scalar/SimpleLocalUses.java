// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleLocalUses.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.toolkits.scalar:
//            UnitValueBoxPair, LocalUses, LocalDefs

public class SimpleLocalUses
    implements LocalUses
{

    public SimpleLocalUses(UnitGraph graph, LocalDefs localDefs)
    {
        this(graph.getBody(), localDefs);
    }

    public SimpleLocalUses(Body body, LocalDefs localDefs)
    {
        this.body = body;
        unitToUses = new HashMap(body.getUnits().size() * 2 + 1, 0.7F);
        Options options = Options.v();
        if(options.verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("]     Constructing SimpleLocalUses...").toString());
        if(options.time())
            Timers.v().usesTimer.start();
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit unit = (Unit)iterator.next();
            Iterator iterator1 = unit.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox useBox = (ValueBox)iterator1.next();
                Value v = useBox.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    List defs = localDefs.getDefsOfAt(l, unit);
                    if(defs != null)
                    {
                        UnitValueBoxPair newPair = new UnitValueBoxPair(unit, useBox);
                        Iterator iterator2 = defs.iterator();
                        while(iterator2.hasNext()) 
                        {
                            Unit def = (Unit)iterator2.next();
                            List lst = (List)unitToUses.get(def);
                            if(lst == null)
                                unitToUses.put(def, lst = new ArrayList());
                            lst.add(newPair);
                        }
                    }
                }
            }
        }

        if(options.time())
            Timers.v().usesTimer.end();
        if(options.verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("]     finished SimpleLocalUses...").toString());
    }

    public List getUsesOf(Unit s)
    {
        List l = (List)unitToUses.get(s);
        return l != null ? Collections.unmodifiableList(l) : Collections.emptyList();
    }

    public Set getUsedVariables()
    {
        Set res = new HashSet();
        for(Iterator iterator = unitToUses.values().iterator(); iterator.hasNext();)
        {
            List vals = (List)iterator.next();
            Iterator iterator1 = vals.iterator();
            while(iterator1.hasNext()) 
            {
                UnitValueBoxPair val = (UnitValueBoxPair)iterator1.next();
                res.add((Local)val.valueBox.getValue());
            }
        }

        return res;
    }

    public Set getUnusedVariables()
    {
        Set res = new HashSet(body.getLocals());
        res.retainAll(getUsedVariables());
        return res;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/SimpleLocalUses);
    final Body body;
    private final Map unitToUses;

}
