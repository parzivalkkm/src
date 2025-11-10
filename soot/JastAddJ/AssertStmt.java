// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssertStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            Stmt, Expr, List, CastExpr, 
//            TypeAccess, IfStmt, LogNotExpr, ParExpr, 
//            OrLogicalExpr, BoundFieldAccess, ThrowStmt, ClassInstanceExpr, 
//            Opt, ASTNode, FieldDeclaration, Variable, 
//            TypeDecl

public class AssertStmt extends Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AssertStmt clone()
        throws CloneNotSupportedException
    {
        AssertStmt node = (AssertStmt)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AssertStmt copy()
    {
        try
        {
            AssertStmt node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public AssertStmt fullCopy()
    {
        AssertStmt tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("assert ");
        getfirst().toString(s);
        if(hasExpr())
        {
            s.append(" : ");
            getExpr().toString(s);
        }
        s.append(";");
    }

    public void typeCheck()
    {
        if(!getfirst().type().isBoolean())
            error("Assert requires boolean condition");
        if(hasExpr() && getExpr().type().isVoid())
            error("The second part of an assert statement may not be void");
    }

    public void transformation()
    {
        super.transformation();
        FieldDeclaration f = hostType().topLevelType().createStaticClassField(hostType().topLevelType().referenceClassFieldName());
        FieldDeclaration assertionsDisabled = hostType().createAssertionsDisabled();
        Expr condition = (Expr)getfirst().fullCopy();
        List args = new List();
        if(hasExpr())
            if(getExpr().type().isString())
                args.add(new CastExpr(new TypeAccess("java.lang", "Object"), (Expr)getExpr().fullCopy()));
            else
                args.add(getExpr().fullCopy());
        Stmt stmt = new IfStmt(new LogNotExpr(new ParExpr(new OrLogicalExpr(new BoundFieldAccess(assertionsDisabled), condition))), new ThrowStmt(new ClassInstanceExpr(lookupType("java.lang", "AssertionError").createQualifiedAccess(), args, new Opt())), new Opt());
        replace(this).with(stmt);
        stmt.transformation();
    }

    public AssertStmt()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new Opt(), 1);
    }

    public AssertStmt(Expr p0, Opt p1)
    {
        setChild(p0, 0);
        setChild(p1, 1);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setfirst(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getfirst()
    {
        return (Expr)getChild(0);
    }

    public Expr getfirstNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setExprOpt(Opt opt)
    {
        setChild(opt, 1);
    }

    public boolean hasExpr()
    {
        return getExprOpt().getNumChild() != 0;
    }

    public Expr getExpr()
    {
        return (Expr)getExprOpt().getChild(0);
    }

    public void setExpr(Expr node)
    {
        getExprOpt().setChild(node, 0);
    }

    public Opt getExprOpt()
    {
        return (Opt)getChild(1);
    }

    public Opt getExprOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public boolean isDAafter(Variable v)
    {
        Object _parameters = v;
        if(isDAafter_Variable_values == null)
            isDAafter_Variable_values = new HashMap(4);
        if(isDAafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafter_Variable_value = isDAafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafter_Variable_values.put(_parameters, Boolean.valueOf(isDAafter_Variable_value));
        return isDAafter_Variable_value;
    }

    private boolean isDAafter_compute(Variable v)
    {
        return getfirst().isDAafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        Object _parameters = v;
        if(isDUafter_Variable_values == null)
            isDUafter_Variable_values = new HashMap(4);
        if(isDUafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafter_Variable_value = isDUafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafter_Variable_values.put(_parameters, Boolean.valueOf(isDUafter_Variable_value));
        return isDUafter_Variable_value;
    }

    private boolean isDUafter_compute(Variable v)
    {
        return getfirst().isDUafter(v);
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getExprOptNoTransform())
            return getfirst().isDAafter(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Stmt clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
}
