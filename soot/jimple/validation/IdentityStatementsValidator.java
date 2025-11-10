// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityStatementsValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class IdentityStatementsValidator extends Enum
    implements BodyValidator
{

    public static IdentityStatementsValidator[] values()
    {
        return (IdentityStatementsValidator[])$VALUES.clone();
    }

    public static IdentityStatementsValidator valueOf(String name)
    {
        return (IdentityStatementsValidator)Enum.valueOf(soot/jimple/validation/IdentityStatementsValidator, name);
    }

    private IdentityStatementsValidator(String s, int i)
    {
        super(s, i);
    }

    public static IdentityStatementsValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootMethod method = body.getMethod();
        if(method.isAbstract())
            return;
        Chain units = body.getUnits().getNonPatchingChain();
        boolean foundNonThisOrParamIdentityStatement = false;
        boolean firstStatement = true;
        for(Iterator iterator = units.iterator(); iterator.hasNext(); firstStatement = false)
        {
            Unit unit = (Unit)iterator.next();
            if(unit instanceof IdentityStmt)
            {
                IdentityStmt identityStmt = (IdentityStmt)unit;
                if(identityStmt.getRightOp() instanceof ThisRef)
                {
                    if(method.isStatic())
                        exceptions.add(new ValidationException(identityStmt, "@this-assignment in a static method!"));
                    if(!firstStatement)
                        exceptions.add(new ValidationException(identityStmt, (new StringBuilder()).append("@this-assignment statement should precede all other statements\n method: ").append(method).toString()));
                    continue;
                }
                if(identityStmt.getRightOp() instanceof ParameterRef)
                {
                    if(foundNonThisOrParamIdentityStatement)
                        exceptions.add(new ValidationException(identityStmt, (new StringBuilder()).append("@param-assignment statements should precede all non-identity statements\n method: ").append(method).toString()));
                } else
                {
                    foundNonThisOrParamIdentityStatement = true;
                }
            } else
            {
                foundNonThisOrParamIdentityStatement = true;
            }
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

    public static final IdentityStatementsValidator INSTANCE;
    private static final IdentityStatementsValidator $VALUES[];

    static 
    {
        INSTANCE = new IdentityStatementsValidator("INSTANCE", 0);
        $VALUES = (new IdentityStatementsValidator[] {
            INSTANCE
        });
    }
}
