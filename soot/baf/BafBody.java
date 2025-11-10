// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BafBody.java

package soot.baf;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.internal.BafLocal;
import soot.jimple.*;
import soot.options.Options;
import soot.util.Chain;

// Referenced classes of package soot.baf:
//            PlaceholderInst, DoubleWordType, WordType, Baf

public class BafBody extends Body
{

    public BafBody(JimpleBody jimpleBody, Map options)
    {
        super(jimpleBody.getMethod());
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(getMethod().getName()).append("] Constructing BafBody...").toString());
        JimpleToBafContext context = new JimpleToBafContext(jimpleBody.getLocalCount());
        jimpleToBafContext = context;
        BafLocal newLocal;
        for(Iterator iterator = jimpleBody.getLocals().iterator(); iterator.hasNext(); getLocals().add(newLocal))
        {
            Local l = (Local)iterator.next();
            Type t = l.getType();
            t = ((Type) (!DoubleType.v().equals(t) && !LongType.v().equals(t) ? ((Type) (WordType.v())) : ((Type) (DoubleWordType.v()))));
            newLocal = (BafLocal)Baf.v().newLocal(l.getName(), t);
            context.setBafLocalOfJimpleLocal(l, newLocal);
            newLocal.setOriginalLocal(l);
        }

        if(!$assertionsDisabled && getLocals().size() != jimpleBody.getLocalCount())
            throw new AssertionError();
        Map origToFirstConverted = new HashMap();
        List conversionList;
        for(Iterator iterator1 = jimpleBody.getUnits().iterator(); iterator1.hasNext(); getUnits().addAll(conversionList))
        {
            Unit u = (Unit)iterator1.next();
            conversionList = new ArrayList();
            context.setCurrentUnit(u);
            ((ConvertToBaf)u).convertToBaf(context, conversionList);
            origToFirstConverted.put(u, conversionList.get(0));
        }

        Iterator iterator2 = getAllUnitBoxes().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            UnitBox box = (UnitBox)iterator2.next();
            Unit unit = box.getUnit();
            if(unit instanceof PlaceholderInst)
            {
                Unit source = ((PlaceholderInst)unit).getSource();
                box.setUnit((Unit)origToFirstConverted.get(source));
            }
        } while(true);
        Trap trap;
        for(Iterator iterator3 = jimpleBody.getTraps().iterator(); iterator3.hasNext(); getTraps().add(Baf.v().newTrap(trap.getException(), (Unit)origToFirstConverted.get(trap.getBeginUnit()), (Unit)origToFirstConverted.get(trap.getEndUnit()), (Unit)origToFirstConverted.get(trap.getHandlerUnit()))))
            trap = (Trap)iterator3.next();

        PackManager.v().getPack("bb").apply(this);
    }

    BafBody(SootMethod m)
    {
        super(m);
        jimpleToBafContext = null;
    }

    public JimpleToBafContext getContext()
    {
        return jimpleToBafContext;
    }

    public Object clone()
    {
        Body b = new BafBody(getMethodUnsafe());
        b.importBodyContentsFrom(this);
        return b;
    }

    public Object clone(boolean noLocalsClone)
    {
        return null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/baf/BafBody);
    private final JimpleToBafContext jimpleToBafContext;
    static final boolean $assertionsDisabled = !soot/baf/BafBody.desiredAssertionStatus();

}
