// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckEscapingValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class CheckEscapingValidator extends Enum
    implements BodyValidator
{

    public static CheckEscapingValidator[] values()
    {
        return (CheckEscapingValidator[])$VALUES.clone();
    }

    public static CheckEscapingValidator valueOf(String name)
    {
        return (CheckEscapingValidator)Enum.valueOf(soot/validation/CheckEscapingValidator, name);
    }

    private CheckEscapingValidator(String s, int i)
    {
        super(s, i);
    }

    public static CheckEscapingValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(u instanceof Stmt)
            {
                Stmt stmt = (Stmt)u;
                if(stmt.containsInvokeExpr())
                {
                    InvokeExpr iexpr = stmt.getInvokeExpr();
                    SootMethodRef ref = iexpr.getMethodRef();
                    if(ref.name().contains("'") || ref.declaringClass().getName().contains("'"))
                        exception.add(new ValidationException(stmt, "Escaped name found in signature"));
                    Iterator iterator1 = ref.parameterTypes().iterator();
                    while(iterator1.hasNext()) 
                    {
                        Type paramType = (Type)iterator1.next();
                        if(paramType.toString().contains("'"))
                            exception.add(new ValidationException(stmt, "Escaped name found in signature"));
                    }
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

    public static final CheckEscapingValidator INSTANCE;
    private static final CheckEscapingValidator $VALUES[];

    static 
    {
        INSTANCE = new CheckEscapingValidator("INSTANCE", 0);
        $VALUES = (new CheckEscapingValidator[] {
            INSTANCE
        });
    }
}
