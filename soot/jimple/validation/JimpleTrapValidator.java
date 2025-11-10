// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleTrapValidator.java

package soot.jimple.validation;

import java.util.*;
import soot.*;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.IdentityStmt;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class JimpleTrapValidator extends Enum
    implements BodyValidator
{

    public static JimpleTrapValidator[] values()
    {
        return (JimpleTrapValidator[])$VALUES.clone();
    }

    public static JimpleTrapValidator valueOf(String name)
    {
        return (JimpleTrapValidator)Enum.valueOf(soot/jimple/validation/JimpleTrapValidator, name);
    }

    private JimpleTrapValidator(String s, int i)
    {
        super(s, i);
    }

    public static JimpleTrapValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        Set caughtUnits = new HashSet();
        Iterator iterator = body.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            caughtUnits.add(trap.getHandlerUnit());
            if(!(trap.getHandlerUnit() instanceof IdentityStmt))
            {
                exceptions.add(new ValidationException(trap, "Trap handler does not start with caught exception reference"));
            } else
            {
                IdentityStmt is = (IdentityStmt)trap.getHandlerUnit();
                if(!(is.getRightOp() instanceof CaughtExceptionRef))
                    exceptions.add(new ValidationException(trap, "Trap handler does not start with caught exception reference"));
            }
        } while(true);
        iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof IdentityStmt)
            {
                IdentityStmt id = (IdentityStmt)u;
                if((id.getRightOp() instanceof CaughtExceptionRef) && !caughtUnits.contains(id))
                    exceptions.add(new ValidationException(id, "Could not find a corresponding trap using this statement as handler", (new StringBuilder()).append("Body of method ").append(body.getMethod().getSignature()).append(" contains a caught exception reference,but not a corresponding trap using this statement as handler").toString()));
            }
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

    public static final JimpleTrapValidator INSTANCE;
    private static final JimpleTrapValidator $VALUES[];

    static 
    {
        INSTANCE = new JimpleTrapValidator("INSTANCE", 0);
        $VALUES = (new JimpleTrapValidator[] {
            INSTANCE
        });
    }
}
