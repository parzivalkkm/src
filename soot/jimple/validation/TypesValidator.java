// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypesValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class TypesValidator extends Enum
    implements BodyValidator
{

    public static TypesValidator[] values()
    {
        return (TypesValidator[])$VALUES.clone();
    }

    public static TypesValidator valueOf(String name)
    {
        return (TypesValidator)Enum.valueOf(soot/jimple/validation/TypesValidator, name);
    }

    private TypesValidator(String s, int i)
    {
        super(s, i);
    }

    public static TypesValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootMethod method = body.getMethod();
        if(method != null)
        {
            if(!method.getReturnType().isAllowedInFinalCode())
                exceptions.add(new ValidationException(method, (new StringBuilder()).append("Return type not allowed in final code: ").append(method.getReturnType()).toString(), (new StringBuilder()).append("return type not allowed in final code:").append(method.getReturnType()).append("\n method: ").append(method).toString()));
            Iterator iterator = method.getParameterTypes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Type t = (Type)iterator.next();
                if(!t.isAllowedInFinalCode())
                    exceptions.add(new ValidationException(method, (new StringBuilder()).append("Parameter type not allowed in final code: ").append(t).toString(), (new StringBuilder()).append("parameter type not allowed in final code:").append(t).append("\n method: ").append(method).toString()));
            } while(true);
        }
        Iterator iterator1 = body.getLocals().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Local l = (Local)iterator1.next();
            Type t = l.getType();
            if(!t.isAllowedInFinalCode())
                exceptions.add(new ValidationException(l, (new StringBuilder()).append("Local type not allowed in final code: ").append(t).toString(), (new StringBuilder()).append("(").append(method).append(") local type not allowed in final code: ").append(t).append(" local: ").append(l).toString()));
        } while(true);
    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final TypesValidator INSTANCE;
    private static final TypesValidator $VALUES[];

    static 
    {
        INSTANCE = new TypesValidator("INSTANCE", 0);
        $VALUES = (new TypesValidator[] {
            INSTANCE
        });
    }
}
