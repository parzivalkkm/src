// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodStaticnessCorrector.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            AbstractStaticnessCorrector

public class MethodStaticnessCorrector extends AbstractStaticnessCorrector
{

    public MethodStaticnessCorrector(soot.Singletons.Global g)
    {
    }

    public static MethodStaticnessCorrector v()
    {
        return G.v().soot_jimple_toolkits_scalar_MethodStaticnessCorrector();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator unitIt = b.getUnits().snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof Stmt)
            {
                Stmt s = (Stmt)u;
                if(s.containsInvokeExpr())
                {
                    InvokeExpr iexpr = s.getInvokeExpr();
                    if(iexpr instanceof StaticInvokeExpr)
                    {
                        SootMethodRef methodRef = iexpr.getMethodRef();
                        if(isClassLoaded(methodRef.declaringClass()))
                        {
                            SootMethod target = Scene.v().grabMethod(methodRef.getSignature());
                            if(target != null && !target.isStatic() && canBeMadeStatic(target))
                            {
                                Body targetBody = target.getActiveBody();
                                targetBody.getUnits().remove(targetBody.getThisUnit());
                                target.setModifiers(target.getModifiers() | 8);
                                logger.warn((new StringBuilder()).append(target.getName()).append(" changed into a static method").toString());
                            }
                        }
                    }
                }
            }
        } while(true);
    }

    private boolean canBeMadeStatic(SootMethod target)
    {
        if(!target.hasActiveBody())
            return false;
        Body body = target.getActiveBody();
        Value thisLocal = body.getThisLocal();
        Iterator iterator = body.getUnits().iterator();
label0:
        do
            if(iterator.hasNext())
            {
                Unit u = (Unit)iterator.next();
                Iterator iterator1 = u.getUseBoxes().iterator();
                ValueBox vb;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    vb = (ValueBox)iterator1.next();
                } while(vb.getValue() != thisLocal);
                break;
            } else
            {
                return true;
            }
        while(true);
        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/MethodStaticnessCorrector);

}
