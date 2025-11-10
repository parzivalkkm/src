// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorConfuser.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.*;
import soot.jimple.NullConstant;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class ConstructorConfuser extends BodyTransformer
    implements IJbcoTransform
{

    public ConstructorConfuser()
    {
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
        out.println((new StringBuilder()).append("Constructor methods have been jumbled: ").append(count).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(!b.getMethod().getSubSignature().equals("void <init>()"))
            return;
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        SootClass origClass = b.getMethod().getDeclaringClass();
        SootClass c = origClass;
        if(c.hasSuperclass())
            c = c.getSuperclass();
        else
            c = null;
        PatchingChain units = b.getUnits();
        Iterator it = units.snapshotIterator();
        Unit prev = null;
        SpecialInvokeInst sii = null;
        Unit u;
        for(; it.hasNext(); prev = u)
        {
            u = (Unit)it.next();
            if(!(u instanceof SpecialInvokeInst))
                continue;
            sii = (SpecialInvokeInst)u;
            SootMethodRef smr = sii.getMethodRef();
            if(c != null && smr.declaringClass().getName().equals(c.getName()) && smr.name().equals("<init>"))
                break;
            sii = null;
        }

        if(sii == null)
            return;
        int lowi = -1;
        int lowest = 0x5f5e0ff;
        int rand = Rand.getInt(4);
        for(int i = 0; i < instances.length; i++)
            if(lowest > instances[i])
            {
                lowest = instances[i];
                lowi = i;
            }

        if(instances[rand] > instances[lowi])
            rand = lowi;
        boolean done = false;
        switch(rand)
        {
        default:
            break;

        case 0: // '\0'
            if(prev != null && (prev instanceof LoadInst) && sii.getMethodRef().parameterTypes().size() == 0 && !BodyBuilder.isExceptionCaughtAt(units, sii, b.getTraps().iterator()))
            {
                Local bl = ((LoadInst)prev).getLocal();
                Map locals = (Map)Main.methods2Baf2JLocals.get(b.getMethod());
                if(locals != null && locals.containsKey(bl))
                {
                    Type t = ((Local)locals.get(bl)).getType();
                    if((t instanceof RefType) && ((RefType)t).getSootClass().getName().equals(origClass.getName()))
                    {
                        units.insertBefore(Baf.v().newDup1Inst(RefType.v()), sii);
                        Unit ifinst = Baf.v().newIfNullInst(sii);
                        units.insertBeforeNoRedirect(ifinst, sii);
                        units.insertAfter(Baf.v().newThrowInst(), ifinst);
                        units.insertAfter(Baf.v().newPushInst(NullConstant.v()), ifinst);
                        Unit pop = Baf.v().newPopInst(RefType.v());
                        units.add(pop);
                        units.add((Unit)prev.clone());
                        b.getTraps().add(Baf.v().newTrap(ThrowSet.getRandomThrowable(), ifinst, sii, pop));
                        if(Rand.getInt() % 2 == 0)
                        {
                            pop = (Unit)pop.clone();
                            units.insertBefore(pop, sii);
                            units.insertBefore(Baf.v().newGotoInst(sii), pop);
                            units.add(Baf.v().newJSRInst(pop));
                        } else
                        {
                            units.add(Baf.v().newGotoInst(sii));
                        }
                        done = true;
                        break;
                    }
                }
            }
            // fall through

        case 1: // '\001'
            if(!BodyBuilder.isExceptionCaughtAt(units, sii, b.getTraps().iterator()))
            {
                Unit handler = Baf.v().newThrowInst();
                units.add(handler);
                b.getTraps().add(Baf.v().newTrap(ThrowSet.getRandomThrowable(), sii, units.getSuccOf(sii), handler));
                done = true;
                break;
            }
            // fall through

        case 2: // '\002'
            if(sii.getMethodRef().parameterTypes().size() == 0 && !BodyBuilder.isExceptionCaughtAt(units, sii, b.getTraps().iterator()))
                do
                {
                    if(c == null)
                        break;
                    if(c.getName().equals("java.lang.Throwable"))
                    {
                        Unit throwThis = Baf.v().newThrowInst();
                        units.insertBefore(throwThis, sii);
                        b.getTraps().add(Baf.v().newTrap(origClass, throwThis, sii, sii));
                        done = true;
                        break;
                    }
                    if(c.hasSuperclass())
                        c = c.getSuperclass();
                    else
                        c = null;
                } while(true);
            if(done)
                break;
            // fall through

        case 3: // '\003'
            Unit pop = Baf.v().newPopInst(RefType.v());
            units.insertBefore(pop, sii);
            units.insertBeforeNoRedirect(Baf.v().newJSRInst(pop), pop);
            done = true;
            break;
        }
        if(done)
        {
            instances[rand]++;
            count++;
        }
        if(debug)
            StackTypeHeightCalculator.calculateStackHeights(b);
    }

    static int count = 0;
    static int instances[] = new int[4];
    public static String dependancies[] = {
        "bb.jbco_dcc", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_dcc";

}
