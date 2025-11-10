// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalPacker.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.GroupIntPair;
import soot.options.Options;
import soot.util.Chain;
import soot.util.DeterministicHashMap;

// Referenced classes of package soot.toolkits.scalar:
//            FastColorer

public class LocalPacker extends BodyTransformer
{

    public LocalPacker(soot.Singletons.Global g)
    {
    }

    public static LocalPacker v()
    {
        return G.v().soot_toolkits_scalar_LocalPacker();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Packing locals...").toString());
        Chain bodyLocalsRef = body.getLocals();
        int origLocalCount = bodyLocalsRef.size();
        if(origLocalCount < 1)
            return;
        Map localToGroup = new DeterministicHashMap(origLocalCount * 2 + 1, 0.7F);
        Map groupToColorCount = new HashMap(origLocalCount * 2 + 1, 0.7F);
        Map localToColor = new HashMap(origLocalCount * 2 + 1, 0.7F);
        Type g;
        for(Iterator iterator = bodyLocalsRef.iterator(); iterator.hasNext(); groupToColorCount.putIfAbsent(g, Integer.valueOf(0)))
        {
            Local l = (Local)iterator.next();
            g = l.getType();
            localToGroup.put(l, g);
        }

        Map localToNewLocal = body.getUnits().iterator();
        do
        {
            if(!localToNewLocal.hasNext())
                break;
            Unit s = (Unit)localToNewLocal.next();
            if(s instanceof IdentityUnit)
            {
                Value leftOp = ((IdentityUnit)s).getLeftOp();
                if(leftOp instanceof Local)
                {
                    Local l = (Local)leftOp;
                    Type group = (Type)localToGroup.get(l);
                    Integer count = (Integer)groupToColorCount.get(group);
                    localToColor.put(l, count);
                    groupToColorCount.put(group, Integer.valueOf(count.intValue() + 1));
                }
            }
        } while(true);
        if(PhaseOptions.getBoolean(options, "unsplit-original-locals"))
            FastColorer.unsplitAssignColorsToLocals(body, localToGroup, localToColor, groupToColorCount);
        else
            FastColorer.assignColorsToLocals(body, localToGroup, localToColor, groupToColorCount);
        localToNewLocal = new HashMap(origLocalCount * 2 + 1, 0.7F);
        Map groupIntToLocal = new HashMap(origLocalCount * 2 + 1, 0.7F);
        List originalLocals = new ArrayList(bodyLocalsRef);
        bodyLocalsRef.clear();
        Set usedLocalNames = new HashSet();
        Local original;
        Local newLocal;
        for(Iterator iterator3 = originalLocals.iterator(); iterator3.hasNext(); localToNewLocal.put(original, newLocal))
        {
            original = (Local)iterator3.next();
            Type group = (Type)localToGroup.get(original);
            GroupIntPair pair = new GroupIntPair(group, ((Integer)localToColor.get(original)).intValue());
            newLocal = (Local)groupIntToLocal.get(pair);
            if(newLocal != null)
                continue;
            newLocal = (Local)original.clone();
            newLocal.setType(group);
            String name = newLocal.getName();
            if(name != null)
            {
                int signIndex = name.indexOf('#');
                if(signIndex >= 0)
                {
                    String newName = name.substring(0, signIndex);
                    if(usedLocalNames.add(newName))
                        newLocal.setName(newName);
                } else
                {
                    usedLocalNames.add(name);
                }
            }
            groupIntToLocal.put(pair, newLocal);
            bodyLocalsRef.add(newLocal);
        }

        for(Iterator iterator1 = body.getUnits().iterator(); iterator1.hasNext();)
        {
            Unit s = (Unit)iterator1.next();
            Iterator iterator2 = s.getUseBoxes().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                ValueBox box = (ValueBox)iterator2.next();
                Value val = box.getValue();
                if(val instanceof Local)
                    box.setValue((Value)localToNewLocal.get((Local)val));
            } while(true);
            iterator2 = s.getDefBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox box = (ValueBox)iterator2.next();
                Value val = box.getValue();
                if(val instanceof Local)
                    box.setValue((Value)localToNewLocal.get((Local)val));
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/LocalPacker);

}
