// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OuterClassValidator.java

package soot.validation;

import java.util.*;
import soot.SootClass;

// Referenced classes of package soot.validation:
//            ValidationException, ClassValidator

public final class OuterClassValidator extends Enum
    implements ClassValidator
{

    public static OuterClassValidator[] values()
    {
        return (OuterClassValidator[])$VALUES.clone();
    }

    public static OuterClassValidator valueOf(String name)
    {
        return (OuterClassValidator)Enum.valueOf(soot/validation/OuterClassValidator, name);
    }

    private OuterClassValidator(String s, int i)
    {
        super(s, i);
    }

    public static OuterClassValidator v()
    {
        return INSTANCE;
    }

    public void validate(SootClass sc, List exceptions)
    {
        Set outerClasses = new HashSet();
        SootClass curClass = sc;
        do
        {
            if(curClass == null)
                break;
            if(!outerClasses.add(curClass))
            {
                exceptions.add(new ValidationException(curClass, "Circular outer class chain"));
                break;
            }
            curClass = curClass.hasOuterClass() ? curClass.getOuterClass() : null;
        } while(true);
    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((SootClass)obj, list);
    }

    public static final OuterClassValidator INSTANCE;
    private static final OuterClassValidator $VALUES[];

    static 
    {
        INSTANCE = new OuterClassValidator("INSTANCE", 0);
        $VALUES = (new OuterClassValidator[] {
            INSTANCE
        });
    }
}
