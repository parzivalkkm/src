// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParClassInstanceExpr.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ClassInstanceExpr, ASTNode, List, Opt, 
//            Access, Expr, TypeDecl, NameType, 
//            SimpleSet

public class ParClassInstanceExpr extends ClassInstanceExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParClassInstanceExpr clone()
        throws CloneNotSupportedException
    {
        ParClassInstanceExpr node = (ParClassInstanceExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParClassInstanceExpr copy()
    {
        try
        {
            ParClassInstanceExpr node = clone();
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

    public ParClassInstanceExpr fullCopy()
    {
        ParClassInstanceExpr tree = copy();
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
        s.append("<");
        for(int i = 0; i < getNumTypeArgument(); i++)
        {
            if(i != 0)
                s.append(", ");
            getTypeArgument(i).toString(s);
        }

        s.append(">");
        super.toString(s);
    }

    public ParClassInstanceExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 1);
        setChild(new Opt(), 2);
        setChild(new List(), 3);
    }

    public ParClassInstanceExpr(Access p0, List p1, Opt p2, List p3)
    {
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
        setChild(p3, 3);
    }

    protected int numChildren()
    {
        return 4;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getAccess()
    {
        return (Access)getChild(0);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
    }

    public void setArgList(List list)
    {
        setChild(list, 1);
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

    public List getArgList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getArgListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setTypeDeclOpt(Opt opt)
    {
        setChild(opt, 2);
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
        return (Opt)getChild(2);
    }

    public Opt getTypeDeclOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    public void setTypeArgumentList(List list)
    {
        setChild(list, 3);
    }

    public int getNumTypeArgument()
    {
        return getTypeArgumentList().getNumChild();
    }

    public int getNumTypeArgumentNoTransform()
    {
        return getTypeArgumentListNoTransform().getNumChildNoTransform();
    }

    public Access getTypeArgument(int i)
    {
        return (Access)getTypeArgumentList().getChild(i);
    }

    public void addTypeArgument(Access node)
    {
        List list = parent != null && state != null ? getTypeArgumentList() : getTypeArgumentListNoTransform();
        list.addChild(node);
    }

    public void addTypeArgumentNoTransform(Access node)
    {
        List list = getTypeArgumentListNoTransform();
        list.addChild(node);
    }

    public void setTypeArgument(Access node, int i)
    {
        List list = getTypeArgumentList();
        list.setChild(node, i);
    }

    public List getTypeArguments()
    {
        return getTypeArgumentList();
    }

    public List getTypeArgumentsNoTransform()
    {
        return getTypeArgumentListNoTransform();
    }

    public List getTypeArgumentList()
    {
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getTypeArgumentListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeArgumentListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return super.Define_NameType_nameType(caller, child);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getTypeArgumentListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupType(name);
        } else
        {
            return super.Define_SimpleSet_lookupType(caller, child, name);
        }
    }

    public boolean Define_boolean_isExplicitGenericConstructorAccess(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return true;
        else
            return getParent().Define_boolean_isExplicitGenericConstructorAccess(this, caller);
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
}
