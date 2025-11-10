// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeValidator.java

package soot.jimple.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class InvokeValidator extends Enum
    implements BodyValidator
{

    public static InvokeValidator[] values()
    {
        return (InvokeValidator[])$VALUES.clone();
    }

    public static InvokeValidator valueOf(String name)
    {
        return (InvokeValidator)Enum.valueOf(soot/jimple/validation/InvokeValidator, name);
    }

    private InvokeValidator(String s, int i)
    {
        super(s, i);
    }

    public static InvokeValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        SootClass objClass = Scene.v().getObjectType().getSootClass();
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            if(unit instanceof Stmt)
            {
                Stmt statement = (Stmt)unit;
                if(statement.containsInvokeExpr())
                {
                    InvokeExpr ie = statement.getInvokeExpr();
                    SootMethodRef methodRef = ie.getMethodRef();
                    try
                    {
                        SootMethod method = methodRef.resolve();
                        if(!method.isPhantom())
                            if(method.isStaticInitializer())
                                exceptions.add(new ValidationException(unit, "Calling <clinit> methods is not allowed."));
                            else
                            if(method.isStatic())
                            {
                                if(!(ie instanceof StaticInvokeExpr))
                                    exceptions.add(new ValidationException(unit, "Should use staticinvoke for static methods."));
                            } else
                            {
                                SootClass clazzDeclaring = method.getDeclaringClass();
                                if(clazzDeclaring.isInterface())
                                {
                                    if(!(ie instanceof InterfaceInvokeExpr) && !(ie instanceof VirtualInvokeExpr) && !(ie instanceof SpecialInvokeExpr))
                                        exceptions.add(new ValidationException(unit, "Should use interface/virtual/specialinvoke for interface methods."));
                                } else
                                if(method.isPrivate() || method.isConstructor())
                                {
                                    if(!(ie instanceof SpecialInvokeExpr))
                                    {
                                        String type = method.isPrivate() ? "private methods" : "constructors";
                                        exceptions.add(new ValidationException(unit, (new StringBuilder()).append("Should use specialinvoke for ").append(type).append(".").toString()));
                                    }
                                } else
                                if(methodRef.getDeclaringClass().isInterface() && objClass.equals(clazzDeclaring))
                                {
                                    if(!(ie instanceof InterfaceInvokeExpr) && !(ie instanceof VirtualInvokeExpr) && !(ie instanceof SpecialInvokeExpr))
                                        exceptions.add(new ValidationException(unit, "Should use interface/virtual/specialinvoke for java.lang.Object methods."));
                                } else
                                if(!(ie instanceof VirtualInvokeExpr) && !(ie instanceof SpecialInvokeExpr))
                                    exceptions.add(new ValidationException(unit, "Should use virtualinvoke or specialinvoke."));
                            }
                    }
                    catch(Exception exception) { }
                }
            }
        } while(true);
    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final InvokeValidator INSTANCE;
    private static final InvokeValidator $VALUES[];

    static 
    {
        INSTANCE = new InvokeValidator("INSTANCE", 0);
        $VALUES = (new InvokeValidator[] {
            INSTANCE
        });
    }
}
