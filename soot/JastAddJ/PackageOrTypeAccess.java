// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageOrTypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Access, TypeAccess, PackageAccess, ASTNode, 
//            SimpleSet, Expr, NameType

public class PackageOrTypeAccess extends Access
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

    public PackageOrTypeAccess clone()
        throws CloneNotSupportedException
    {
        PackageOrTypeAccess node = (PackageOrTypeAccess)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PackageOrTypeAccess copy()
    {
        try
        {
            PackageOrTypeAccess node = clone();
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

    public PackageOrTypeAccess fullCopy()
    {
        PackageOrTypeAccess tree = copy();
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

    public void nameCheck()
    {
        error((new StringBuilder()).append("packageortype name ").append(name()).toString());
    }

    public PackageOrTypeAccess(String name, int start, int end)
    {
        this(name);
        this.start = IDstart = start;
        this.end = IDend = end;
    }

    public PackageOrTypeAccess()
    {
    }

    public void init$Children()
    {
    }

    public PackageOrTypeAccess(String p0)
    {
        setID(p0);
    }

    public PackageOrTypeAccess(Symbol p0)
    {
        setID(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return true;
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

    public SimpleSet qualifiedLookupType(String name)
    {
        ASTNode.State state = state();
        return SimpleSet.emptySet;
    }

    public SimpleSet qualifiedLookupVariable(String name)
    {
        ASTNode.State state = state();
        return SimpleSet.emptySet;
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public String packageName()
    {
        ASTNode.State state = state();
        StringBuffer s = new StringBuffer();
        if(hasPrevExpr())
        {
            s.append(prevExpr().packageName());
            s.append(".");
        }
        s.append(name());
        return s.toString();
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.PACKAGE_OR_TYPE_NAME;
    }

    public ASTNode rewriteTo()
    {
        if(!duringSyntacticClassification())
        {
            state().duringNameResolution++;
            ASTNode result = rewriteRule0();
            state().duringNameResolution--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private Access rewriteRule0()
    {
        if(!lookupType(name()).isEmpty())
            return new TypeAccess(name(), start(), end());
        else
            return new PackageAccess(name(), start(), end());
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

    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
}
