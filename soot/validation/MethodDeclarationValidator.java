// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodDeclarationValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;

// Referenced classes of package soot.validation:
//            ValidationException, ClassValidator

public final class MethodDeclarationValidator extends Enum
    implements ClassValidator
{

    public static MethodDeclarationValidator[] values()
    {
        return (MethodDeclarationValidator[])$VALUES.clone();
    }

    public static MethodDeclarationValidator valueOf(String name)
    {
        return (MethodDeclarationValidator)Enum.valueOf(soot/validation/MethodDeclarationValidator, name);
    }

    private MethodDeclarationValidator(String s, int i)
    {
        super(s, i);
    }

    public static MethodDeclarationValidator v()
    {
        return INSTANCE;
    }

    public void validate(SootClass sc, List exceptions)
    {
        if(sc.isConcrete())
        {
            for(Iterator iterator = sc.getMethods().iterator(); iterator.hasNext();)
            {
                SootMethod sm = (SootMethod)iterator.next();
                Iterator iterator1 = sm.getParameterTypes().iterator();
                while(iterator1.hasNext()) 
                {
                    Type tp = (Type)iterator1.next();
                    if(tp == null)
                    {
                        exceptions.add(new ValidationException(sm, "Null parameter types are invalid"));
                    } else
                    {
                        if(tp instanceof VoidType)
                            exceptions.add(new ValidationException(sm, "Void parameter types are invalid"));
                        if(!tp.isAllowedInFinalCode())
                            exceptions.add(new ValidationException(sm, "Parameter type not allowed in final code"));
                    }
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
        validate((SootClass)obj, list);
    }

    public static final MethodDeclarationValidator INSTANCE;
    private static final MethodDeclarationValidator $VALUES[];

    static 
    {
        INSTANCE = new MethodDeclarationValidator("INSTANCE", 0);
        $VALUES = (new MethodDeclarationValidator[] {
            INSTANCE
        });
    }
}
