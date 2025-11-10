// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodValidator.java

package soot.jimple.validation;

import java.util.List;
import soot.Body;
import soot.SootMethod;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class MethodValidator extends Enum
    implements BodyValidator
{

    public static MethodValidator[] values()
    {
        return (MethodValidator[])$VALUES.clone();
    }

    public static MethodValidator valueOf(String name)
    {
        return (MethodValidator)Enum.valueOf(soot/jimple/validation/MethodValidator, name);
    }

    private MethodValidator(String s, int i)
    {
        super(s, i);
    }

    public static MethodValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootMethod method = body.getMethod();
        if(method.isAbstract())
            return;
        if(method.isStaticInitializer() && !method.isStatic())
            exceptions.add(new ValidationException(method, "<clinit> should be static! Static initializer without 'static'('0x8') modifier will cause problem when running on android platform: \"<clinit> is not flagged correctly wrt/ static\"!"));
    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final MethodValidator INSTANCE;
    private static final MethodValidator $VALUES[];

    static 
    {
        INSTANCE = new MethodValidator("INSTANCE", 0);
        $VALUES = (new MethodValidator[] {
            INSTANCE
        });
    }
}
