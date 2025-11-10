// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalsValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class LocalsValidator extends Enum
    implements BodyValidator
{

    public static LocalsValidator[] values()
    {
        return (LocalsValidator[])$VALUES.clone();
    }

    public static LocalsValidator valueOf(String name)
    {
        return (LocalsValidator)Enum.valueOf(soot/validation/LocalsValidator, name);
    }

    private LocalsValidator(String s, int i)
    {
        super(s, i);
    }

    public static LocalsValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        ValueBox vb;
        for(Iterator iterator = body.getUseBoxes().iterator(); iterator.hasNext(); validateLocal(body, vb, exception))
            vb = (ValueBox)iterator.next();

        ValueBox vb;
        for(Iterator iterator1 = body.getDefBoxes().iterator(); iterator1.hasNext(); validateLocal(body, vb, exception))
            vb = (ValueBox)iterator1.next();

    }

    private void validateLocal(Body body, ValueBox vb, List exception)
    {
        Value value = vb.getValue();
        if((value instanceof Local) && !body.getLocals().contains((Local)value))
            exception.add(new ValidationException(value, (new StringBuilder()).append("Local not in chain : ").append(value).append(" in ").append(body.getMethod()).toString()));
    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final LocalsValidator INSTANCE;
    private static final LocalsValidator $VALUES[];

    static 
    {
        INSTANCE = new LocalsValidator("INSTANCE", 0);
        $VALUES = (new LocalsValidator[] {
            INSTANCE
        });
    }
}
