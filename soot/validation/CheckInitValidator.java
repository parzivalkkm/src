// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckInitValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.toolkits.exceptions.ThrowAnalysisFactory;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.FlowSet;
import soot.toolkits.scalar.InitAnalysis;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class CheckInitValidator extends Enum
    implements BodyValidator
{

    public static CheckInitValidator[] values()
    {
        return (CheckInitValidator[])$VALUES.clone();
    }

    public static CheckInitValidator valueOf(String name)
    {
        return (CheckInitValidator)Enum.valueOf(soot/validation/CheckInitValidator, name);
    }

    private CheckInitValidator(String s, int i)
    {
        super(s, i);
    }

    public static CheckInitValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        ExceptionalUnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, ThrowAnalysisFactory.checkInitThrowAnalysis(), false);
        InitAnalysis analysis = new InitAnalysis(g);
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit s = (Unit)iterator.next();
            FlowSet init = (FlowSet)analysis.getFlowBefore(s);
            Iterator iterator1 = s.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox vBox = (ValueBox)iterator1.next();
                soot.Value v = vBox.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    if(!init.contains(l))
                        exception.add(new ValidationException(s, (new StringBuilder()).append("Local variable ").append(l.getName()).append(" is not definitively defined at this point").toString(), (new StringBuilder()).append("Warning: Local variable ").append(l).append(" not definitely defined at ").append(s).append(" in ").append(body.getMethod()).toString()));
                }
            }
        }

    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final CheckInitValidator INSTANCE;
    private static final CheckInitValidator $VALUES[];

    static 
    {
        INSTANCE = new CheckInitValidator("INSTANCE", 0);
        $VALUES = (new CheckInitValidator[] {
            INSTANCE
        });
    }
}
