// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapsValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class TrapsValidator extends Enum
    implements BodyValidator
{

    public static TrapsValidator[] values()
    {
        return (TrapsValidator[])$VALUES.clone();
    }

    public static TrapsValidator valueOf(String name)
    {
        return (TrapsValidator)Enum.valueOf(soot/validation/TrapsValidator, name);
    }

    private TrapsValidator(String s, int i)
    {
        super(s, i);
    }

    public static TrapsValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        PatchingChain units = body.getUnits();
        Iterator iterator = body.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap t = (Trap)iterator.next();
            if(!units.contains(t.getBeginUnit()))
                exception.add(new ValidationException(t.getBeginUnit(), (new StringBuilder()).append("begin not in chain in ").append(body.getMethod()).toString()));
            if(!units.contains(t.getEndUnit()))
                exception.add(new ValidationException(t.getEndUnit(), (new StringBuilder()).append("end not in chain in ").append(body.getMethod()).toString()));
            if(!units.contains(t.getHandlerUnit()))
                exception.add(new ValidationException(t.getHandlerUnit(), (new StringBuilder()).append("handler not in chain in ").append(body.getMethod()).toString()));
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

    public static final TrapsValidator INSTANCE;
    private static final TrapsValidator $VALUES[];

    static 
    {
        INSTANCE = new TrapsValidator("INSTANCE", 0);
        $VALUES = (new TrapsValidator[] {
            INSTANCE
        });
    }
}
