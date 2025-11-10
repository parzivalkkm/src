// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BodyBuilder.java

package soot.jbco.util;

import java.util.*;
import soot.*;
import soot.baf.*;
import soot.jimple.Jimple;
import soot.jimple.ThisRef;
import soot.util.Chain;

// Referenced classes of package soot.jbco.util:
//            Rand

public class BodyBuilder
{

    public BodyBuilder()
    {
    }

    public static void retrieveAllBodies()
    {
        if(bodiesHaveBeenBuilt)
            return;
        for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            Iterator iterator1 = c.getMethods().iterator();
            while(iterator1.hasNext()) 
            {
                SootMethod m = (SootMethod)iterator1.next();
                if(m.isConcrete() && !m.hasActiveBody())
                    m.retrieveActiveBody();
            }
        }

        bodiesHaveBeenBuilt = true;
    }

    public static void retrieveAllNames()
    {
        if(namesHaveBeenRetrieved)
            return;
        for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            nameList.add(c.getName());
            SootMethod m;
            for(Iterator iterator1 = c.getMethods().iterator(); iterator1.hasNext(); nameList.add(m.getName()))
                m = (SootMethod)iterator1.next();

            Iterator iterator2 = c.getFields().iterator();
            while(iterator2.hasNext()) 
            {
                SootField m = (SootField)iterator2.next();
                nameList.add(m.getName());
            }
        }

        namesHaveBeenRetrieved = true;
    }

    public static Local buildThisLocal(PatchingChain units, ThisRef tr, Collection locals)
    {
        Local ths = Jimple.v().newLocal("ths", tr.getType());
        locals.add(ths);
        units.add(Jimple.v().newIdentityStmt(ths, Jimple.v().newThisRef((RefType)tr.getType())));
        return ths;
    }

    public static List buildParameterLocals(PatchingChain units, Collection locals, List paramTypes)
    {
        List args = new ArrayList();
        for(int k = 0; k < paramTypes.size(); k++)
        {
            Type type = (Type)paramTypes.get(k);
            Local loc = Jimple.v().newLocal((new StringBuilder()).append("l").append(k).toString(), type);
            locals.add(loc);
            units.add(Jimple.v().newIdentityStmt(loc, Jimple.v().newParameterRef(type, k)));
            args.add(loc);
        }

        return args;
    }

    public static void updateTraps(Unit oldu, Unit newu, Chain traps)
    {
        int size = traps.size();
        if(size == 0)
            return;
        Trap t = (Trap)traps.getFirst();
        do
        {
            if(t.getBeginUnit() == oldu)
                t.setBeginUnit(newu);
            if(t.getEndUnit() == oldu)
                t.setEndUnit(newu);
            if(t.getHandlerUnit() == oldu)
                t.setHandlerUnit(newu);
        } while(--size > 0 && (t = (Trap)traps.getSuccOf(t)) != null);
    }

    public static boolean isExceptionCaughtAt(Chain units, Unit u, Iterator trapsIt)
    {
_L2:
        Iterator it;
        if(!trapsIt.hasNext())
            break MISSING_BLOCK_LABEL_74;
        Trap t = (Trap)trapsIt.next();
        it = units.iterator(t.getBeginUnit(), units.getPredOf(t.getEndUnit()));
_L4:
        if(!it.hasNext()) goto _L2; else goto _L1
_L1:
        if(!u.equals(it.next())) goto _L4; else goto _L3
_L3:
        return true;
        return false;
    }

    public static int getIntegerNine()
    {
        int r1 = Rand.getInt(0x7ffffe) * 256;
        int r2 = Rand.getInt(28) * 9;
        if(r2 > 126)
            r2 += 4;
        return r1 + r2;
    }

    public static boolean isBafIf(Unit u)
    {
        return (u instanceof IfCmpEqInst) || (u instanceof IfCmpGeInst) || (u instanceof IfCmpGtInst) || (u instanceof IfCmpLeInst) || (u instanceof IfCmpLtInst) || (u instanceof IfCmpNeInst) || (u instanceof IfEqInst) || (u instanceof IfGeInst) || (u instanceof IfGtInst) || (u instanceof IfLeInst) || (u instanceof IfLtInst) || (u instanceof IfNeInst) || (u instanceof IfNonNullInst) || (u instanceof IfNullInst);
    }

    public static boolean bodiesHaveBeenBuilt = false;
    public static boolean namesHaveBeenRetrieved = false;
    public static List nameList = new ArrayList();

}
