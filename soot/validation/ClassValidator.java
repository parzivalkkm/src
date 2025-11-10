// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassValidator.java

package soot.validation;

import java.util.List;
import soot.SootClass;

// Referenced classes of package soot.validation:
//            Validator

public interface ClassValidator
    extends Validator
{

    public abstract void validate(SootClass sootclass, List list);

    public abstract boolean isBasicValidator();

    public volatile void validate(Object obj, List list)
    {
        validate((SootClass)obj, list);
    }
}
