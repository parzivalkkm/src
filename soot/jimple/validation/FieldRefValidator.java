// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldRefValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.UnitValidationException;

public final class FieldRefValidator extends Enum
    implements BodyValidator
{

    public static FieldRefValidator[] values()
    {
        return (FieldRefValidator[])$VALUES.clone();
    }

    public static FieldRefValidator valueOf(String name)
    {
        return (FieldRefValidator)Enum.valueOf(soot/jimple/validation/FieldRefValidator, name);
    }

    private FieldRefValidator(String s, int i)
    {
        super(s, i);
    }

    public static FieldRefValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootMethod method = body.getMethod();
        if(method.isAbstract())
            return;
        for(Iterator iterator = body.getUnits().getNonPatchingChain().iterator(); iterator.hasNext();)
        {
            Unit unit = (Unit)iterator.next();
            Stmt s = (Stmt)unit;
            if(s.containsFieldRef())
            {
                FieldRef fr = s.getFieldRef();
                if(fr instanceof StaticFieldRef)
                {
                    StaticFieldRef v = (StaticFieldRef)fr;
                    try
                    {
                        SootField field = v.getField();
                        if(field == null)
                            exceptions.add(new UnitValidationException(unit, body, (new StringBuilder()).append("Resolved field is null: ").append(fr.toString()).toString()));
                        else
                        if(!field.isStatic() && !field.isPhantom())
                            exceptions.add(new UnitValidationException(unit, body, (new StringBuilder()).append("Trying to get a static field which is non-static: ").append(v).toString()));
                    }
                    catch(ResolutionFailedException e)
                    {
                        exceptions.add(new UnitValidationException(unit, body, (new StringBuilder()).append("Trying to get a static field which is non-static: ").append(v).toString()));
                    }
                } else
                if(fr instanceof InstanceFieldRef)
                {
                    InstanceFieldRef v = (InstanceFieldRef)fr;
                    try
                    {
                        SootField field = v.getField();
                        if(field == null)
                            exceptions.add(new UnitValidationException(unit, body, (new StringBuilder()).append("Resolved field is null: ").append(fr.toString()).toString()));
                        else
                        if(field.isStatic() && !field.isPhantom())
                            exceptions.add(new UnitValidationException(unit, body, (new StringBuilder()).append("Trying to get an instance field which is static: ").append(v).toString()));
                    }
                    catch(ResolutionFailedException e)
                    {
                        exceptions.add(new UnitValidationException(unit, body, (new StringBuilder()).append("Trying to get an instance field which is static: ").append(v).toString()));
                    }
                } else
                {
                    throw new AssertionError((new StringBuilder()).append("unknown field ref: ").append(fr).toString());
                }
            }
        }

    }

    public boolean isBasicValidator()
    {
        return true;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final FieldRefValidator INSTANCE;
    private static final FieldRefValidator $VALUES[];

    static 
    {
        INSTANCE = new FieldRefValidator("INSTANCE", 0);
        $VALUES = (new FieldRefValidator[] {
            INSTANCE
        });
    }
}
