// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.ParameterRef;
import soot.jimple.ThisRef;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class IdentityValidator extends Enum
    implements BodyValidator
{

    public static IdentityValidator[] values()
    {
        return (IdentityValidator[])$VALUES.clone();
    }

    public static IdentityValidator valueOf(String name)
    {
        return (IdentityValidator)Enum.valueOf(soot/jimple/validation/IdentityValidator, name);
    }

    private IdentityValidator(String s, int i)
    {
        super(s, i);
    }

    public static IdentityValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootMethod method = body.getMethod();
        int paramCount = method.getParameterCount();
        boolean parameterRefs[] = new boolean[paramCount];
        boolean hasThisLocal = false;
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof IdentityUnit)
            {
                IdentityUnit id = (IdentityUnit)u;
                Value rhs = id.getRightOp();
                if(rhs instanceof ThisRef)
                    hasThisLocal = true;
                else
                if(rhs instanceof ParameterRef)
                {
                    ParameterRef ref = (ParameterRef)rhs;
                    if(ref.getIndex() < 0 || ref.getIndex() >= paramCount)
                    {
                        if(paramCount == 0)
                            exceptions.add(new ValidationException(id, "This method has no parameters, so no parameter reference is allowed"));
                        else
                            exceptions.add(new ValidationException(id, String.format("Parameter reference index must be between 0 and %d (inclusive)", new Object[] {
                                Integer.valueOf(paramCount - 1)
                            })));
                        return;
                    }
                    if(parameterRefs[ref.getIndex()])
                        exceptions.add(new ValidationException(id, String.format("Only one local for parameter %d is allowed", new Object[] {
                            Integer.valueOf(ref.getIndex())
                        })));
                    parameterRefs[ref.getIndex()] = true;
                }
            }
        } while(true);
        if(!method.isStatic() && !hasThisLocal)
            exceptions.add(new ValidationException(body, String.format("The method %s is not static, but does not have a this local", new Object[] {
                method.getSignature()
            })));
        for(int i = 0; i < paramCount; i++)
            if(!parameterRefs[i])
                exceptions.add(new ValidationException(body, String.format("There is no parameter local for parameter number %d", new Object[] {
                    Integer.valueOf(i)
                })));

    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final IdentityValidator INSTANCE;
    private static final IdentityValidator $VALUES[];

    static 
    {
        INSTANCE = new IdentityValidator("INSTANCE", 0);
        $VALUES = (new IdentityValidator[] {
            INSTANCE
        });
    }
}
