// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeArgumentValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.baf.BafBody;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class InvokeArgumentValidator extends Enum
    implements BodyValidator
{

    public static InvokeArgumentValidator[] values()
    {
        return (InvokeArgumentValidator[])$VALUES.clone();
    }

    public static InvokeArgumentValidator valueOf(String name)
    {
        return (InvokeArgumentValidator)Enum.valueOf(soot/jimple/validation/InvokeArgumentValidator, name);
    }

    private InvokeArgumentValidator(String s, int i)
    {
        super(s, i);
    }

    public static InvokeArgumentValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        if(!(body instanceof BafBody))
        {
            Iterator iterator = body.getUnits().getNonPatchingChain().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit unit = (Unit)iterator.next();
                Stmt s = (Stmt)unit;
                if(s.containsInvokeExpr())
                {
                    InvokeExpr iinvExpr = s.getInvokeExpr();
                    SootMethod callee = iinvExpr.getMethod();
                    if(callee != null && iinvExpr.getArgCount() != callee.getParameterCount())
                        exceptions.add(new ValidationException(s, "Invalid number of arguments"));
                }
            } while(true);
        }
    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final InvokeArgumentValidator INSTANCE;
    private static final InvokeArgumentValidator $VALUES[];

    static 
    {
        INSTANCE = new InvokeArgumentValidator("INSTANCE", 0);
        $VALUES = (new InvokeArgumentValidator[] {
            INSTANCE
        });
    }
}
