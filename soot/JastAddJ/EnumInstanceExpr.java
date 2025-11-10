// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumInstanceExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Iterator;

// Referenced classes of package soot.JastAddJ:
//            ClassInstanceExpr, List, ASTNode, Opt, 
//            TypeDecl, Access, Expr, EnumConstant, 
//            Literal

public class EnumInstanceExpr extends ClassInstanceExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        getAccess_computed = false;
        getAccess_value = null;
        getArgList_computed = false;
        getArgList_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public EnumInstanceExpr clone()
        throws CloneNotSupportedException
    {
        EnumInstanceExpr node = (EnumInstanceExpr)super.clone();
        node.getAccess_computed = false;
        node.getAccess_value = null;
        node.getArgList_computed = false;
        node.getArgList_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public EnumInstanceExpr copy()
    {
        try
        {
            EnumInstanceExpr node = clone();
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

    public EnumInstanceExpr fullCopy()
    {
        EnumInstanceExpr tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 1: // '\001'
                    tree.children[i] = null;
                    break;

                case 2: // '\002'
                    tree.children[i] = new List();
                    break;

                default:
                    ASTNode child = children[i];
                    if(child != null)
                    {
                        child = child.fullCopy();
                        tree.setChild(child, i);
                    }
                    break;
                }

        }
        return tree;
    }

    public EnumInstanceExpr()
    {
        getAccess_computed = false;
        getArgList_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 0);
        setChild(new List(), 2);
    }

    public EnumInstanceExpr(Opt p0)
    {
        getAccess_computed = false;
        getArgList_computed = false;
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setTypeDeclOpt(Opt opt)
    {
        setChild(opt, 0);
    }

    public boolean hasTypeDecl()
    {
        return getTypeDeclOpt().getNumChild() != 0;
    }

    public TypeDecl getTypeDecl()
    {
        return (TypeDecl)getTypeDeclOpt().getChild(0);
    }

    public void setTypeDecl(TypeDecl node)
    {
        getTypeDeclOpt().setChild(node, 0);
    }

    public Opt getTypeDeclOpt()
    {
        return (Opt)getChild(0);
    }

    public Opt getTypeDeclOptNoTransform()
    {
        return (Opt)getChildNoTransform(0);
    }

    public void setAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
    }

    protected int getAccessChildPosition()
    {
        return 1;
    }

    public void setArgList(List list)
    {
        setChild(list, 2);
    }

    public int getNumArg()
    {
        return getArgList().getNumChild();
    }

    public int getNumArgNoTransform()
    {
        return getArgListNoTransform().getNumChildNoTransform();
    }

    public Expr getArg(int i)
    {
        return (Expr)getArgList().getChild(i);
    }

    public void addArg(Expr node)
    {
        List list = parent != null && state != null ? getArgList() : getArgListNoTransform();
        list.addChild(node);
    }

    public void addArgNoTransform(Expr node)
    {
        List list = getArgListNoTransform();
        list.addChild(node);
    }

    public void setArg(Expr node, int i)
    {
        List list = getArgList();
        list.setChild(node, i);
    }

    public List getArgs()
    {
        return getArgList();
    }

    public List getArgsNoTransform()
    {
        return getArgListNoTransform();
    }

    public List getArgListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    protected int getArgListChildPosition()
    {
        return 2;
    }

    public Access getAccess()
    {
        if(getAccess_computed)
            return (Access)getChild(getAccessChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getAccess_value = getAccess_compute();
        setAccess(getAccess_value);
        if(isFinal && num == state().boundariesCrossed)
            getAccess_computed = true;
        return (Access)getChild(getAccessChildPosition());
    }

    private Access getAccess_compute()
    {
        return hostType().createQualifiedAccess();
    }

    public List getArgList()
    {
        if(getArgList_computed)
            return (List)getChild(getArgListChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getArgList_value = getArgList_compute();
        setArgList(getArgList_value);
        if(isFinal && num == state().boundariesCrossed)
            getArgList_computed = true;
        return (List)getChild(getArgListChildPosition());
    }

    private List getArgList_compute()
    {
        EnumConstant ec = (EnumConstant)getParent().getParent();
        List ecs = (List)ec.getParent();
        int idx = ecs.getIndexOfChild(ec);
        if(idx == -1)
            throw new Error("internal: cannot determine numeric value of enum constant");
        List argList = new List();
        argList.add(Literal.buildStringLiteral(ec.name()));
        argList.add(Literal.buildIntegerLiteral(idx));
        Expr arg;
        for(Iterator iterator = ec.getArgs().iterator(); iterator.hasNext(); argList.add((Expr)arg.fullCopy()))
            arg = (Expr)iterator.next();

        return argList;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ClassInstanceExpr fullCopy()
    {
        return fullCopy();
    }

    public volatile ClassInstanceExpr copy()
    {
        return copy();
    }

    public volatile ClassInstanceExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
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

    protected boolean getAccess_computed;
    protected Access getAccess_value;
    protected boolean getArgList_computed;
    protected List getArgList_value;
}
