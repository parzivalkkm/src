// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFlagsValidator.java

package soot.validation;

import java.util.List;
import soot.SootClass;

// Referenced classes of package soot.validation:
//            ValidationException, ClassValidator

public final class ClassFlagsValidator extends Enum
    implements ClassValidator
{

    public static ClassFlagsValidator[] values()
    {
        return (ClassFlagsValidator[])$VALUES.clone();
    }

    public static ClassFlagsValidator valueOf(String name)
    {
        return (ClassFlagsValidator)Enum.valueOf(soot/validation/ClassFlagsValidator, name);
    }

    private ClassFlagsValidator(String s, int i)
    {
        super(s, i);
    }

    public static ClassFlagsValidator v()
    {
        return INSTANCE;
    }

    public void validate(SootClass sc, List exceptions)
    {
        if(sc.isInterface() && sc.isEnum())
            exceptions.add(new ValidationException(sc, "Class is both an interface and an enum"));
        if(sc.isSynchronized())
            exceptions.add(new ValidationException(sc, "Classes cannot be synchronized"));
    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((SootClass)obj, list);
    }

    public static final ClassFlagsValidator INSTANCE;
    private static final ClassFlagsValidator $VALUES[];

    static 
    {
        INSTANCE = new ClassFlagsValidator("INSTANCE", 0);
        $VALUES = (new ClassFlagsValidator[] {
            INSTANCE
        });
    }
}
