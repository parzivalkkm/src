// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UsesValidator.java

package soot.validation;

import java.util.*;
import soot.*;
import soot.toolkits.exceptions.PedanticThrowAnalysis;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class UsesValidator extends Enum
    implements BodyValidator
{

    public static UsesValidator[] values()
    {
        return (UsesValidator[])$VALUES.clone();
    }

    public static UsesValidator valueOf(String name)
    {
        return (UsesValidator)Enum.valueOf(soot/validation/UsesValidator, name);
    }

    private UsesValidator(String s, int i)
    {
        super(s, i);
    }

    public static UsesValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        ThrowAnalysis throwAnalysis = PedanticThrowAnalysis.v();
        UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, throwAnalysis, false);
        LocalDefs ld = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(g, true);
        Collection locals = body.getLocals();
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Iterator iterator1 = u.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox box = (ValueBox)iterator1.next();
                Value v = box.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    if(!locals.contains(l))
                    {
                        String msg = (new StringBuilder()).append("Local ").append(v).append(" is referenced here but not in body's local-chain. (").append(body.getMethod()).append(")").toString();
                        exception.add(new ValidationException(u, msg, msg));
                    }
                    if(ld.getDefsOfAt(l, u).isEmpty())
                    {
                        if(!$assertionsDisabled && !graphEdgesAreValid(g, u))
                            throw new AssertionError((new StringBuilder()).append("broken graph found: ").append(u).toString());
                        exception.add(new ValidationException(u, (new StringBuilder()).append("There is no path from a definition of ").append(v).append(" to this statement.").toString(), (new StringBuilder()).append("(").append(body.getMethod()).append(") no defs for value: ").append(l).append("!").toString()));
                    }
                }
            }
        }

    }

    private boolean graphEdgesAreValid(UnitGraph g, Unit u)
    {
        for(Iterator iterator = g.getPredsOf(u).iterator(); iterator.hasNext();)
        {
            Unit p = (Unit)iterator.next();
            if(!g.getSuccsOf(p).contains(u))
                return false;
        }

        return true;
    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final UsesValidator INSTANCE;
    private static final UsesValidator $VALUES[];
    static final boolean $assertionsDisabled = !soot/validation/UsesValidator.desiredAssertionStatus();

    static 
    {
        INSTANCE = new UsesValidator("INSTANCE", 0);
        $VALUES = (new UsesValidator[] {
            INSTANCE
        });
    }
}
