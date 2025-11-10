// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldStaticnessCorrector.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            AbstractStaticnessCorrector

public class FieldStaticnessCorrector extends AbstractStaticnessCorrector
{

    public FieldStaticnessCorrector(soot.Singletons.Global g)
    {
    }

    public static FieldStaticnessCorrector v()
    {
        return G.v().soot_jimple_toolkits_scalar_FieldStaticnessCorrector();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assignStmt = (AssignStmt)u;
                if(assignStmt.containsFieldRef())
                {
                    FieldRef ref = assignStmt.getFieldRef();
                    if(isTypeLoaded(ref.getFieldRef().type()))
                        try
                        {
                            if(ref instanceof InstanceFieldRef)
                            {
                                SootField fld = ref.getField();
                                if(fld != null && fld.isStatic())
                                    if(assignStmt.getLeftOp() == ref)
                                        assignStmt.setLeftOp(Jimple.v().newStaticFieldRef(ref.getField().makeRef()));
                                    else
                                    if(assignStmt.getRightOp() == ref)
                                        assignStmt.setRightOp(Jimple.v().newStaticFieldRef(ref.getField().makeRef()));
                            }
                        }
                        catch(ConflictingFieldRefException conflictingfieldrefexception) { }
                }
            }
        } while(true);
    }
}
