// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueBoxesValidator.java

package soot.validation;

import java.io.PrintStream;
import java.util.*;
import soot.*;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class ValueBoxesValidator extends Enum
    implements BodyValidator
{

    public static ValueBoxesValidator[] values()
    {
        return (ValueBoxesValidator[])$VALUES.clone();
    }

    public static ValueBoxesValidator valueOf(String name)
    {
        return (ValueBoxesValidator)Enum.valueOf(soot/validation/ValueBoxesValidator, name);
    }

    private ValueBoxesValidator(String s, int i)
    {
        super(s, i);
    }

    public static ValueBoxesValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        boolean foundProblem = false;
        Set set = Collections.newSetFromMap(new IdentityHashMap());
        Iterator iterator = body.getUseAndDefBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator.next();
            if(!set.add(vb))
            {
                foundProblem = true;
                exception.add(new ValidationException(vb, (new StringBuilder()).append("Aliased value box : ").append(vb).append(" in ").append(body.getMethod()).toString()));
            }
        } while(true);
        if(foundProblem)
        {
            PrintStream err = System.err;
            err.println((new StringBuilder()).append("Found a ValueBox used more than once in body of ").append(body.getMethod()).append(":").toString());
            Unit u;
            for(Iterator iterator1 = body.getUnits().iterator(); iterator1.hasNext(); err.println((new StringBuilder()).append("\t").append(u).toString()))
                u = (Unit)iterator1.next();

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

    public static final ValueBoxesValidator INSTANCE;
    private static final ValueBoxesValidator $VALUES[];

    static 
    {
        INSTANCE = new ValueBoxesValidator("INSTANCE", 0);
        $VALUES = (new ValueBoxesValidator[] {
            INSTANCE
        });
    }
}
