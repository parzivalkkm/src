// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSuperConstructorAccess.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            SuperConstructorAccess, ASTNode, List, Expr, 
//            Access, NameType, SimpleSet, ConstructorAccess

public class ParSuperConstructorAccess extends SuperConstructorAccess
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

    public ParSuperConstructorAccess clone()
        throws CloneNotSupportedException
    {
        ParSuperConstructorAccess node = (ParSuperConstructorAccess)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParSuperConstructorAccess copy()
    {
        try
        {
            ParSuperConstructorAccess node = clone();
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

    public ParSuperConstructorAccess fullCopy()
    {
        ParSuperConstructorAccess tree = copy();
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

    public ParSuperConstructorAccess()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 0);
        setChild(new List(), 1);
    }

    public ParSuperConstructorAccess(String p0, List p1, List p2)
    {
        setID(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    public ParSuperConstructorAccess(Symbol p0, List p1, List p2)
    {
        setID(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public void setArgList(List list)
    {
        setChild(list, 0);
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
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getArgListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public void setTypeArgumentList(List list)
    {
        setChild(list, 1);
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
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getTypeArgumentListNoTransform()
    {
        return (List)getChildNoTransform(1);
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

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile SuperConstructorAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile SuperConstructorAccess copy()
    {
        return copy();
    }

    public volatile SuperConstructorAccess clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ConstructorAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile ConstructorAccess copy()
    {
        return copy();
    }

    public volatile ConstructorAccess clone()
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
