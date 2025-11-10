// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckVoidLocalesValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class CheckVoidLocalesValidator extends Enum
    implements BodyValidator
{

    public static CheckVoidLocalesValidator[] values()
    {
        return (CheckVoidLocalesValidator[])$VALUES.clone();
    }

    public static CheckVoidLocalesValidator valueOf(String name)
    {
        return (CheckVoidLocalesValidator)Enum.valueOf(soot/validation/CheckVoidLocalesValidator, name);
    }

    private CheckVoidLocalesValidator(String s, int i)
    {
        super(s, i);
    }

    public static CheckVoidLocalesValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        Iterator iterator = body.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local l = (Local)iterator.next();
            if(l.getType() instanceof VoidType)
                exception.add(new ValidationException(l, (new StringBuilder()).append("Local ").append(l).append(" in ").append(body.getMethod()).append(" defined with void type").toString()));
        } while(true);
    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final CheckVoidLocalesValidator INSTANCE;
    private static final CheckVoidLocalesValidator $VALUES[];

    static 
    {
        INSTANCE = new CheckVoidLocalesValidator("INSTANCE", 0);
        $VALUES = (new CheckVoidLocalesValidator[] {
            INSTANCE
        });
    }
}
