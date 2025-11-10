// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessManager.java

package soot.jimple.toolkits.invoke;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class AccessManager
{

    public static boolean isAccessLegal(SootMethod container, ClassMember target)
    {
        SootClass targetClass = target.getDeclaringClass();
        if(!isAccessLegal(container, targetClass))
            return false;
        SootClass containerClass = container.getDeclaringClass();
        if(target.isPrivate() && !targetClass.getName().equals(containerClass.getName()))
            return false;
        if(!target.isPrivate() && !target.isProtected() && !target.isPublic() && !targetClass.getPackageName().equals(containerClass.getPackageName()))
            return false;
        if(target.isProtected() && !targetClass.getPackageName().equals(containerClass.getPackageName()))
        {
            Hierarchy h = Scene.v().getActiveHierarchy();
            return h.isClassSuperclassOfIncluding(targetClass, containerClass);
        } else
        {
            return true;
        }
    }

    public static boolean isAccessLegal(SootMethod container, SootClass target)
    {
        return target.isPublic() || container.getDeclaringClass().getPackageName().equals(target.getPackageName());
    }

    public static boolean isAccessLegal(SootMethod container, Stmt stmt)
    {
        if(stmt.containsInvokeExpr())
            return isAccessLegal(container, ((ClassMember) (stmt.getInvokeExpr().getMethod())));
        if(stmt instanceof AssignStmt)
        {
            AssignStmt as = (AssignStmt)stmt;
            Value rightOp = as.getRightOp();
            if(rightOp instanceof FieldRef)
                return isAccessLegal(container, ((ClassMember) (((FieldRef)rightOp).getField())));
            Value leftOp = as.getLeftOp();
            if(leftOp instanceof FieldRef)
                return isAccessLegal(container, ((ClassMember) (((FieldRef)leftOp).getField())));
        }
        return true;
    }

    public static void createAccessorMethods(Body body, Stmt before, Stmt after)
    {
        Chain units = body.getUnits();
        if(before != null && !units.contains(before) || after != null && !units.contains(after))
            throw new RuntimeException();
        boolean bInside = before == null;
        Iterator iterator = (new ArrayList(units)).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            Stmt s = (Stmt)unit;
            if(bInside)
            {
                if(s == after)
                    return;
                SootMethod m = body.getMethod();
                if(!isAccessLegal(m, s))
                    createAccessorMethod(m, s);
            } else
            if(s == before)
                bInside = true;
        } while(true);
    }

    public static String createAccessorName(ClassMember member, boolean setter)
    {
        StringBuilder name = new StringBuilder("access$");
        if(member instanceof SootField)
        {
            name.append(setter ? "set$" : "get$");
            SootField f = (SootField)member;
            name.append(f.getName());
        } else
        {
            SootMethod m = (SootMethod)member;
            name.append(m.getName()).append('$');
            Type type;
            for(Iterator iterator = m.getParameterTypes().iterator(); iterator.hasNext(); name.append(type.toString().replaceAll("\\.", "\\$\\$")).append('$'))
                type = (Type)iterator.next();

        }
        return name.toString();
    }

    public static void createAccessorMethod(SootMethod container, Stmt stmt)
    {
        if(!container.getActiveBody().getUnits().contains(stmt))
            throw new RuntimeException();
        if(stmt.containsInvokeExpr())
            createInvokeAccessor(container, stmt);
        else
        if(stmt instanceof AssignStmt)
        {
            AssignStmt as = (AssignStmt)stmt;
            Value leftOp = as.getLeftOp();
            if(leftOp instanceof FieldRef)
            {
                createSetAccessor(container, as, (FieldRef)leftOp);
            } else
            {
                Value rightOp = as.getRightOp();
                if(rightOp instanceof FieldRef)
                    createGetAccessor(container, as, (FieldRef)rightOp);
                else
                    throw new RuntimeException("Expected class member access");
            }
        } else
        {
            throw new RuntimeException("Expected class member access");
        }
    }

    private static void createGetAccessor(SootMethod container, AssignStmt as, FieldRef ref)
    {
        Jimple jimp = Jimple.v();
        SootClass target = ref.getField().getDeclaringClass();
        String name = createAccessorName(ref.getField(), false);
        SootMethod accessor = target.getMethodByNameUnsafe(name);
        if(accessor == null)
        {
            JimpleBody accessorBody = jimp.newBody();
            Chain accStmts = accessorBody.getUnits();
            LocalGenerator lg = Scene.v().createLocalGenerator(accessorBody);
            Type targetType = target.getType();
            Local thisLocal = lg.generateLocal(targetType);
            List parameterTypes;
            if(ref instanceof InstanceFieldRef)
            {
                accStmts.addFirst(jimp.newIdentityStmt(thisLocal, jimp.newParameterRef(targetType, 0)));
                parameterTypes = Collections.singletonList(targetType);
            } else
            {
                parameterTypes = Collections.emptyList();
            }
            Type refFieldType = ref.getField().getType();
            Local l = lg.generateLocal(refFieldType);
            accStmts.add(jimp.newAssignStmt(l, ((Value) ((ref instanceof InstanceFieldRef) ? ((Value) (jimp.newInstanceFieldRef(thisLocal, ref.getFieldRef()))) : ((Value) (jimp.newStaticFieldRef(ref.getFieldRef())))))));
            accStmts.add(jimp.newReturnStmt(l));
            accessor = Scene.v().makeSootMethod(name, parameterTypes, refFieldType, 9, Collections.emptyList());
            accessorBody.setMethod(accessor);
            accessor.setActiveBody(accessorBody);
            target.addMethod(accessor);
        }
        List args = (ref instanceof InstanceFieldRef) ? Collections.singletonList(((InstanceFieldRef)ref).getBase()) : Collections.emptyList();
        as.setRightOp(jimp.newStaticInvokeExpr(accessor.makeRef(), args));
    }

    private static void createSetAccessor(SootMethod container, AssignStmt as, FieldRef ref)
    {
        Jimple jimp = Jimple.v();
        SootClass target = ref.getField().getDeclaringClass();
        String name = createAccessorName(ref.getField(), true);
        SootMethod accessor = target.getMethodByNameUnsafe(name);
        if(accessor == null)
        {
            JimpleBody accessorBody = jimp.newBody();
            Chain accStmts = accessorBody.getUnits();
            LocalGenerator lg = Scene.v().createLocalGenerator(accessorBody);
            Local thisLocal = lg.generateLocal(target.getType());
            List parameterTypes = new ArrayList(2);
            int paramID = 0;
            if(ref instanceof InstanceFieldRef)
            {
                accStmts.add(jimp.newIdentityStmt(thisLocal, jimp.newParameterRef(target.getType(), paramID)));
                parameterTypes.add(target.getType());
                paramID++;
            }
            parameterTypes.add(ref.getField().getType());
            Local l = lg.generateLocal(ref.getField().getType());
            accStmts.add(jimp.newIdentityStmt(l, jimp.newParameterRef(ref.getField().getType(), paramID)));
            paramID++;
            if(ref instanceof InstanceFieldRef)
                accStmts.add(jimp.newAssignStmt(jimp.newInstanceFieldRef(thisLocal, ref.getFieldRef()), l));
            else
                accStmts.add(jimp.newAssignStmt(jimp.newStaticFieldRef(ref.getFieldRef()), l));
            accStmts.addLast(jimp.newReturnVoidStmt());
            accessor = Scene.v().makeSootMethod(name, parameterTypes, VoidType.v(), 9, Collections.emptyList());
            accessorBody.setMethod(accessor);
            accessor.setActiveBody(accessorBody);
            target.addMethod(accessor);
        }
        ArrayList args = new ArrayList(2);
        if(ref instanceof InstanceFieldRef)
            args.add(((InstanceFieldRef)ref).getBase());
        args.add(as.getRightOp());
        Chain containerStmts = container.getActiveBody().getUnits();
        containerStmts.insertAfter(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(accessor.makeRef(), args)), as);
        containerStmts.remove(as);
    }

    private static void createInvokeAccessor(SootMethod container, Stmt stmt)
    {
        Jimple jimp = Jimple.v();
        InvokeExpr expr = stmt.getInvokeExpr();
        SootMethod method = expr.getMethod();
        SootClass target = method.getDeclaringClass();
        String name = createAccessorName(method, true);
        SootMethod accessor = target.getMethodByNameUnsafe(name);
        if(accessor == null)
        {
            JimpleBody accessorBody = jimp.newBody();
            Chain accStmts = accessorBody.getUnits();
            LocalGenerator lg = Scene.v().createLocalGenerator(accessorBody);
            List parameterTypes = new ArrayList();
            if(expr instanceof InstanceInvokeExpr)
                parameterTypes.add(target.getType());
            parameterTypes.addAll(method.getParameterTypes());
            List arguments = new ArrayList();
            int paramID = 0;
            for(Iterator iterator = parameterTypes.iterator(); iterator.hasNext();)
            {
                Type type = (Type)iterator.next();
                Local l = lg.generateLocal(type);
                accStmts.add(jimp.newIdentityStmt(l, jimp.newParameterRef(type, paramID)));
                arguments.add(l);
                paramID++;
            }

            InvokeExpr accExpr;
            if(expr instanceof StaticInvokeExpr)
                accExpr = jimp.newStaticInvokeExpr(method.makeRef(), arguments);
            else
            if(expr instanceof VirtualInvokeExpr)
            {
                Local thisLocal = (Local)arguments.get(0);
                arguments.remove(0);
                accExpr = jimp.newVirtualInvokeExpr(thisLocal, method.makeRef(), arguments);
            } else
            if(expr instanceof SpecialInvokeExpr)
            {
                Local thisLocal = (Local)arguments.get(0);
                arguments.remove(0);
                accExpr = jimp.newSpecialInvokeExpr(thisLocal, method.makeRef(), arguments);
            } else
            {
                throw new RuntimeException();
            }
            Type returnType = method.getReturnType();
            if(returnType instanceof VoidType)
            {
                Stmt s = jimp.newInvokeStmt(accExpr);
                accStmts.add(s);
                accStmts.add(jimp.newReturnVoidStmt());
            } else
            {
                Local resultLocal = lg.generateLocal(returnType);
                Stmt s = jimp.newAssignStmt(resultLocal, accExpr);
                accStmts.add(s);
                accStmts.add(jimp.newReturnStmt(resultLocal));
            }
            accessor = Scene.v().makeSootMethod(name, parameterTypes, returnType, 9, method.getExceptions());
            accessorBody.setMethod(accessor);
            accessor.setActiveBody(accessorBody);
            target.addMethod(accessor);
        }
        List args = new ArrayList();
        if(expr instanceof InstanceInvokeExpr)
            args.add(((InstanceInvokeExpr)expr).getBase());
        args.addAll(expr.getArgs());
        stmt.getInvokeExprBox().setValue(jimp.newStaticInvokeExpr(accessor.makeRef(), args));
    }

    public static boolean ensureAccess(SootMethod container, ClassMember target, String options)
    {
        SootClass targetClass = target.getDeclaringClass();
        if(!ensureAccess(container, targetClass, options))
            return false;
        if(isAccessLegal(container, target))
            return true;
        if(!targetClass.isApplicationClass())
            return false;
        if(options != null)
        {
            String s = options;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case 3387192: 
                if(s.equals("none"))
                    byte0 = 0;
                break;

            case -2115023092: 
                if(s.equals("accessors"))
                    byte0 = 1;
                break;

            case -840246874: 
                if(s.equals("unsafe"))
                    byte0 = 2;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
                return false;

            case 1: // '\001'
                return true;

            case 2: // '\002'
                target.setModifiers(target.getModifiers() | 1);
                return true;
            }
        }
        throw new RuntimeException("Not implemented yet!");
    }

    public static boolean ensureAccess(SootMethod container, SootClass target, String options)
    {
        if(isAccessLegal(container, target))
            return true;
        if(options != null)
        {
            String s = options;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case -2115023092: 
                if(s.equals("accessors"))
                    byte0 = 0;
                break;

            case 3387192: 
                if(s.equals("none"))
                    byte0 = 1;
                break;

            case -840246874: 
                if(s.equals("unsafe"))
                    byte0 = 2;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
                return false;

            case 1: // '\001'
                return false;

            case 2: // '\002'
                if(target.isApplicationClass())
                {
                    target.setModifiers(target.getModifiers() | 1);
                    return true;
                } else
                {
                    return false;
                }
            }
        }
        throw new RuntimeException("Not implemented yet!");
    }

    private AccessManager()
    {
    }
}
