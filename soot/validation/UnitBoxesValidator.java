// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitBoxesValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class UnitBoxesValidator extends Enum
    implements BodyValidator
{

    public static UnitBoxesValidator[] values()
    {
        return (UnitBoxesValidator[])$VALUES.clone();
    }

    public static UnitBoxesValidator valueOf(String name)
    {
        return (UnitBoxesValidator)Enum.valueOf(soot/validation/UnitBoxesValidator, name);
    }

    private UnitBoxesValidator(String s, int i)
    {
        super(s, i);
    }

    public static UnitBoxesValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        Iterator iterator = body.getAllUnitBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            UnitBox ub = (UnitBox)iterator.next();
            if(!body.getUnits().contains(ub.getUnit()))
                exception.add(new ValidationException(ub, (new StringBuilder()).append("UnitBox points outside unitChain! to unit: ").append(ub.getUnit()).append(" in ").append(body.getMethod()).toString()));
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

    public static final UnitBoxesValidator INSTANCE;
    private static final UnitBoxesValidator $VALUES[];

    static 
    {
        INSTANCE = new UnitBoxesValidator("INSTANCE", 0);
        $VALUES = (new UnitBoxesValidator[] {
            INSTANCE
        });
    }
}
