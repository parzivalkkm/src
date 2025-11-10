// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InlinerSafetyManager.java

package soot.jimple.toolkits.invoke;

import java.io.PrintStream;
import java.util.Iterator;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.invoke:
//            AccessManager

public class InlinerSafetyManager
{

    public static boolean checkSpecialInlineRestrictions(SootMethod container, SootMethod target, String options)
    {
        boolean accessors = "accessors".equals(options);
        for(Iterator iterator = target.getActiveBody().getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Stmt st = (Stmt)u;
            if(st.containsInvokeExpr())
            {
                InvokeExpr ie1 = st.getInvokeExpr();
                if(ie1 instanceof SpecialInvokeExpr)
                {
                    SootClass containerDeclaringClass = container.getDeclaringClass();
                    if(specialInvokePerformsLookupIn(ie1, containerDeclaringClass) || specialInvokePerformsLookupIn(ie1, target.getDeclaringClass()))
                        return false;
                    SootMethod specialTarget = ie1.getMethod();
                    if(specialTarget.isPrivate() && specialTarget.getDeclaringClass() != containerDeclaringClass && !accessors)
                        return false;
                }
            }
        }

        return true;
    }

    public static boolean checkAccessRestrictions(SootMethod container, SootMethod target, String modifierOptions)
    {
        for(Iterator iterator = target.getActiveBody().getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Stmt st = (Stmt)u;
            if(st.containsInvokeExpr() && !AccessManager.ensureAccess(container, st.getInvokeExpr().getMethod(), modifierOptions))
                return false;
            if(st instanceof AssignStmt)
            {
                Value lhs = ((AssignStmt)st).getLeftOp();
                Value rhs = ((AssignStmt)st).getRightOp();
                if((lhs instanceof FieldRef) && !AccessManager.ensureAccess(container, ((FieldRef)lhs).getField(), modifierOptions) || (rhs instanceof FieldRef) && !AccessManager.ensureAccess(container, ((FieldRef)rhs).getField(), modifierOptions))
                    return false;
            }
        }

        return true;
    }

    public static boolean ensureInlinability(SootMethod target, Stmt toInline, SootMethod container, String modifierOptions)
    {
        if(!canSafelyInlineInto(target, toInline, container))
        {
            System.out.println("[InlinerSafetyManager] failed canSafelyInlineInto checks");
            return false;
        }
        if(!AccessManager.ensureAccess(container, target, modifierOptions))
        {
            System.out.println("[InlinerSafetyManager] failed AccessManager.ensureAccess checks");
            return false;
        }
        if(!checkSpecialInlineRestrictions(container, target, modifierOptions))
        {
            System.out.println("[InlinerSafetyManager] failed checkSpecialInlineRestrictions checks");
            return false;
        }
        if(!checkAccessRestrictions(container, target, modifierOptions))
        {
            System.out.println("[InlinerSafetyManager] failed checkAccessRestrictions checks");
            return false;
        } else
        {
            return true;
        }
    }

    private static boolean canSafelyInlineInto(SootMethod inlinee, Stmt toInline, SootMethod container)
    {
        if("<init>".equals(inlinee.getName()))
        {
            System.out.println("[InlinerSafetyManager] cannot inline constructors");
            return false;
        }
        if(inlinee.getSignature().equals(container.getSignature()))
        {
            System.out.println("[InlinerSafetyManager] cannot inline method into itself");
            return false;
        }
        if(inlinee.isNative() || inlinee.isAbstract())
        {
            System.out.println("[InlinerSafetyManager] cannot inline native or abstract methods");
            return false;
        }
        InvokeExpr ie = toInline.getInvokeExpr();
        if(ie instanceof InstanceInvokeExpr)
        {
            soot.Type baseTy = ((InstanceInvokeExpr)ie).getBase().getType();
            if((baseTy instanceof RefType) && invokeThrowsAccessErrorIn(((RefType)baseTy).getSootClass(), inlinee, container))
            {
                System.out.println("[InlinerSafetyManager] cannot inline away IllegalAccessErrors");
                return false;
            }
        }
        if((ie instanceof SpecialInvokeExpr) && (specialInvokePerformsLookupIn(ie, inlinee.getDeclaringClass()) || specialInvokePerformsLookupIn(ie, container.getDeclaringClass())))
        {
            System.out.println("[InlinerSafetyManager] cannot inline if changes semantics of invokespecial");
            return false;
        } else
        {
            return true;
        }
    }

    private static boolean invokeThrowsAccessErrorIn(SootClass base, SootMethod inlinee, SootMethod container)
    {
        SootClass inlineeClass = inlinee.getDeclaringClass();
        SootClass containerClass = container.getDeclaringClass();
        if(inlinee.isPrivate() && !inlineeClass.getName().equals(containerClass.getName()))
            return true;
        if(!inlinee.isPrivate() && !inlinee.isProtected() && !inlinee.isPublic() && !inlineeClass.getPackageName().equals(containerClass.getPackageName()))
            return true;
        if(inlinee.isProtected())
        {
            Hierarchy h = Scene.v().getActiveHierarchy();
            if(!h.isClassSuperclassOfIncluding(inlineeClass, containerClass) && (base == null || !h.isClassSuperclassOfIncluding(base, containerClass)))
                return true;
        }
        return false;
    }

    static boolean specialInvokePerformsLookupIn(InvokeExpr ie, SootClass containerClass)
    {
        if(!$assertionsDisabled && !(ie instanceof SpecialInvokeExpr))
            throw new AssertionError();
        SootMethod m = ie.getMethod();
        if("<init>".equals(m.getName()) || m.isPrivate())
        {
            return false;
        } else
        {
            Hierarchy h = Scene.v().getActiveHierarchy();
            return h.isClassSuperclassOf(m.getDeclaringClass(), containerClass);
        }
    }

    private InlinerSafetyManager()
    {
    }

    private static final boolean PRINT_FAILURE_REASONS = true;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/invoke/InlinerSafetyManager.desiredAssertionStatus();

}
