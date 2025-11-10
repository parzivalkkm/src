// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJimpleBodyBuilder.java

package soot.javaToJimple;

import java.util.List;
import polyglot.ast.Assign;
import polyglot.ast.Block;
import polyglot.ast.Call;
import polyglot.ast.Expr;
import polyglot.ast.Field;
import polyglot.ast.Receiver;
import polyglot.ast.Stmt;
import polyglot.ast.Unary;
import soot.Local;
import soot.SootMethod;
import soot.SootMethodRef;
import soot.Type;
import soot.Value;
import soot.jimple.Constant;
import soot.jimple.FieldRef;
import soot.jimple.JimpleBody;

public abstract class AbstractJimpleBodyBuilder
{

    public AbstractJimpleBodyBuilder()
    {
        ext = null;
        base = this;
    }

    public void ext(AbstractJimpleBodyBuilder ext)
    {
        this.ext = ext;
        if(ext.ext != null)
        {
            throw new RuntimeException("Extensions created in wrong order.");
        } else
        {
            ext.base = base;
            return;
        }
    }

    public AbstractJimpleBodyBuilder ext()
    {
        if(ext == null)
            return this;
        else
            return ext;
    }

    public void base(AbstractJimpleBodyBuilder base)
    {
        this.base = base;
    }

    public AbstractJimpleBodyBuilder base()
    {
        return base;
    }

    protected JimpleBody createJimpleBody(Block block, List formals, SootMethod sootMethod)
    {
        return ext().createJimpleBody(block, formals, sootMethod);
    }

    protected Value createAggressiveExpr(Expr expr, boolean reduceAggressively, boolean reverseCondIfNec)
    {
        return ext().createAggressiveExpr(expr, reduceAggressively, reverseCondIfNec);
    }

    protected void createStmt(Stmt stmt)
    {
        ext().createStmt(stmt);
    }

    protected boolean needsAccessor(Expr expr)
    {
        return ext().needsAccessor(expr);
    }

    protected Local handlePrivateFieldAssignSet(Assign assign)
    {
        return ext().handlePrivateFieldAssignSet(assign);
    }

    protected Local handlePrivateFieldUnarySet(Unary unary)
    {
        return ext().handlePrivateFieldUnarySet(unary);
    }

    protected Value getAssignRightLocal(Assign assign, Local leftLocal)
    {
        return ext().getAssignRightLocal(assign, leftLocal);
    }

    protected Value getSimpleAssignRightLocal(Assign assign)
    {
        return ext().getSimpleAssignRightLocal(assign);
    }

    protected Local handlePrivateFieldSet(Expr expr, Value right, Value base)
    {
        return ext().handlePrivateFieldSet(expr, right, base);
    }

    protected SootMethodRef getSootMethodRef(Call call)
    {
        return ext().getSootMethodRef(call);
    }

    protected Local generateLocal(Type sootType)
    {
        return ext().generateLocal(sootType);
    }

    protected Local generateLocal(polyglot.types.Type polyglotType)
    {
        return ext().generateLocal(polyglotType);
    }

    protected Local getThis(Type sootType)
    {
        return ext().getThis(sootType);
    }

    protected Value getBaseLocal(Receiver receiver)
    {
        return ext().getBaseLocal(receiver);
    }

    protected Value createLHS(Expr expr)
    {
        return ext().createLHS(expr);
    }

    protected FieldRef getFieldRef(Field field)
    {
        return ext().getFieldRef(field);
    }

    protected Constant getConstant(Type sootType, int val)
    {
        return ext().getConstant(sootType, val);
    }

    protected JimpleBody body;
    private AbstractJimpleBodyBuilder ext;
    private AbstractJimpleBodyBuilder base;
}
