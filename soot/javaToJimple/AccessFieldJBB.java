// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessFieldJBB.java

package soot.javaToJimple;

import java.util.ArrayList;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.Flags;
import polyglot.types.MethodInstance;
import soot.*;
import soot.javaToJimple.jj.ast.JjAccessField_c;
import soot.jimple.*;

// Referenced classes of package soot.javaToJimple:
//            AbstractJimpleBodyBuilder, Util

public class AccessFieldJBB extends AbstractJimpleBodyBuilder
{

    public AccessFieldJBB()
    {
    }

    protected boolean needsAccessor(Expr expr)
    {
        if(expr instanceof JjAccessField_c)
            return true;
        else
            return ext().needsAccessor(expr);
    }

    protected Local handlePrivateFieldUnarySet(Unary unary)
    {
        if(unary.expr() instanceof JjAccessField_c)
        {
            JjAccessField_c accessField = (JjAccessField_c)unary.expr();
            Local baseLocal = (Local)base().getBaseLocal(accessField.field().target());
            Local fieldGetLocal = handleCall(accessField.field(), accessField.getMeth(), null, baseLocal);
            Local tmp = base().generateLocal(accessField.field().type());
            AssignStmt stmt1 = Jimple.v().newAssignStmt(tmp, fieldGetLocal);
            ext().body.getUnits().add(stmt1);
            Util.addLnPosTags(stmt1, unary.position());
            Value incVal = base().getConstant(Util.getSootType(accessField.field().type()), 1);
            BinopExpr binExpr;
            if(unary.operator() == Unary.PRE_INC || unary.operator() == Unary.POST_INC)
                binExpr = Jimple.v().newAddExpr(tmp, incVal);
            else
                binExpr = Jimple.v().newSubExpr(tmp, incVal);
            Local tmp2 = generateLocal(accessField.field().type());
            AssignStmt assign = Jimple.v().newAssignStmt(tmp2, binExpr);
            ext().body.getUnits().add(assign);
            if(unary.operator() == Unary.PRE_INC || unary.operator() == Unary.PRE_DEC)
            {
                return base().handlePrivateFieldSet(accessField, tmp2, baseLocal);
            } else
            {
                base().handlePrivateFieldSet(accessField, tmp2, baseLocal);
                return tmp;
            }
        } else
        {
            return ext().handlePrivateFieldUnarySet(unary);
        }
    }

    protected Local handlePrivateFieldAssignSet(Assign assign)
    {
        if(assign.left() instanceof JjAccessField_c)
        {
            JjAccessField_c accessField = (JjAccessField_c)assign.left();
            Local baseLocal = (Local)base().getBaseLocal(accessField.field().target());
            if(assign.operator() == Assign.ASSIGN)
            {
                Value right = base().getSimpleAssignRightLocal(assign);
                return base().handlePrivateFieldSet(accessField, right, baseLocal);
            } else
            {
                Local leftLocal = handleCall(accessField.field(), accessField.getMeth(), null, baseLocal);
                Value right = base().getAssignRightLocal(assign, leftLocal);
                return handleFieldSet(accessField, right, baseLocal);
            }
        } else
        {
            return ext().handlePrivateFieldAssignSet(assign);
        }
    }

    private Local handleCall(Field field, Call call, Value param, Local base)
    {
        Type sootRecType = Util.getSootType(call.target().type());
        SootClass receiverTypeClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
        if(sootRecType instanceof RefType)
            receiverTypeClass = ((RefType)sootRecType).getSootClass();
        SootMethodRef methToCall = base().getSootMethodRef(call);
        List params = new ArrayList();
        if(param != null)
            params.add(param);
        Local baseLocal = base;
        if(base == null)
            baseLocal = (Local)ext().getBaseLocal(call.target());
        InvokeExpr invoke;
        if(methToCall.isStatic())
            invoke = Jimple.v().newStaticInvokeExpr(methToCall, params);
        else
        if(Modifier.isInterface(receiverTypeClass.getModifiers()) && call.methodInstance().flags().isAbstract())
            invoke = Jimple.v().newInterfaceInvokeExpr(baseLocal, methToCall, params);
        else
            invoke = Jimple.v().newVirtualInvokeExpr(baseLocal, methToCall, params);
        Local retLocal = base().generateLocal(field.type());
        AssignStmt assignStmt = Jimple.v().newAssignStmt(retLocal, invoke);
        ext().body.getUnits().add(assignStmt);
        return retLocal;
    }

    protected Local handlePrivateFieldSet(Expr expr, Value right, Value baseLocal)
    {
        if(expr instanceof JjAccessField_c)
        {
            JjAccessField_c accessField = (JjAccessField_c)expr;
            return handleCall(accessField.field(), accessField.setMeth(), right, null);
        } else
        {
            return ext().handlePrivateFieldSet(expr, right, baseLocal);
        }
    }

    private Local handleFieldSet(JjAccessField_c accessField, Value right, Local base)
    {
        return handleCall(accessField.field(), accessField.setMeth(), right, base);
    }

    protected Value createAggressiveExpr(Expr expr, boolean redAgg, boolean revIfNec)
    {
        if(expr instanceof JjAccessField_c)
        {
            JjAccessField_c accessField = (JjAccessField_c)expr;
            return handleCall(accessField.field(), accessField.getMeth(), null, null);
        } else
        {
            return ext().createAggressiveExpr(expr, redAgg, revIfNec);
        }
    }

    protected Value createLHS(Expr expr)
    {
        if(expr instanceof JjAccessField_c)
        {
            JjAccessField_c accessField = (JjAccessField_c)expr;
            return handleCall(accessField.field(), accessField.getMeth(), null, null);
        } else
        {
            return ext().createLHS(expr);
        }
    }
}
