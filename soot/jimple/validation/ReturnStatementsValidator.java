// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnStatementsValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.baf.*;
import soot.jimple.*;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class ReturnStatementsValidator extends Enum
    implements BodyValidator
{

    public static ReturnStatementsValidator[] values()
    {
        return (ReturnStatementsValidator[])$VALUES.clone();
    }

    public static ReturnStatementsValidator valueOf(String name)
    {
        return (ReturnStatementsValidator)Enum.valueOf(soot/jimple/validation/ReturnStatementsValidator, name);
    }

    private ReturnStatementsValidator(String s, int i)
    {
        super(s, i);
    }

    public static ReturnStatementsValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootMethod method;
label0:
        {
            method = body.getMethod();
            Iterator iterator = body.getUnits().iterator();
            Unit u;
label1:
            do
            {
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    u = (Unit)iterator.next();
                    if((u instanceof ThrowStmt) || (u instanceof ThrowInst))
                        return;
                    if(!(u instanceof ReturnStmt) && !(u instanceof ReturnInst))
                        continue label1;
                } while(method.getReturnType() instanceof VoidType);
                return;
            } while(!(u instanceof ReturnVoidStmt) && !(u instanceof ReturnVoidInst) || !(method.getReturnType() instanceof VoidType));
            return;
        }
        Unit last = body.getUnits().getLast();
        if((last instanceof GotoStmt) || (last instanceof GotoInst) || (last instanceof ThrowStmt) || (last instanceof ThrowInst))
        {
            return;
        } else
        {
            exceptions.add(new ValidationException(method, "The method does not contain a return statement, or the return statement is not of the appropriate type", (new StringBuilder()).append("Body of method ").append(method.getSignature()).append(" does not contain a return statement, or the return statement is not of the appropriate type").toString()));
            return;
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

    public static final ReturnStatementsValidator INSTANCE;
    private static final ReturnStatementsValidator $VALUES[];

    static 
    {
        INSTANCE = new ReturnStatementsValidator("INSTANCE", 0);
        $VALUES = (new ReturnStatementsValidator[] {
            INSTANCE
        });
    }
}
