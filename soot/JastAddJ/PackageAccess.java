// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageAccess.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Access, ClassInstanceExpr, SimpleSet, TypeDecl, 
//            ASTNode, Expr, NameType

public class PackageAccess extends Access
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

    public PackageAccess clone()
        throws CloneNotSupportedException
    {
        PackageAccess node = (PackageAccess)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PackageAccess copy()
    {
        try
        {
            PackageAccess node = clone();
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

    public PackageAccess fullCopy()
    {
        PackageAccess tree = copy();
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
        if(!hasPackage(packageName()))
            error((new StringBuilder()).append(packageName()).append(" not found").toString());
    }

    public PackageAccess(String name, int start, int end)
    {
        this(name);
        this.start = Packagestart = start;
        this.end = Packageend = end;
    }

    public void toString(StringBuffer s)
    {
        s.append(getPackage());
    }

    public PackageAccess()
    {
    }

    public void init$Children()
    {
    }

    public PackageAccess(String p0)
    {
        setPackage(p0);
    }

    public PackageAccess(Symbol p0)
    {
        setPackage(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setPackage(String value)
    {
        tokenString_Package = value;
    }

    public void setPackage(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setPackage is only valid for String lexemes");
        } else
        {
            tokenString_Package = (String)symbol.value;
            Packagestart = symbol.getStart();
            Packageend = symbol.getEnd();
            return;
        }
    }

    public String getPackage()
    {
        return tokenString_Package == null ? "" : tokenString_Package;
    }

    public boolean hasQualifiedPackage(String packageName)
    {
        ASTNode.State state = state();
        return hasPackage((new StringBuilder()).append(packageName()).append(".").append(packageName).toString());
    }

    public SimpleSet qualifiedLookupType(String name)
    {
        ASTNode.State state = state();
        SimpleSet c = SimpleSet.emptySet;
        TypeDecl typeDecl = lookupType(packageName(), name);
        if(nextAccess() instanceof ClassInstanceExpr)
        {
            if(typeDecl != null && typeDecl.accessibleFrom(hostType()))
                c = c.add(typeDecl);
            return c;
        }
        if(typeDecl != null)
            if(hostType() != null && typeDecl.accessibleFrom(hostType()))
                c = c.add(typeDecl);
            else
            if(hostType() == null && typeDecl.accessibleFromPackage(hostPackage()))
                c = c.add(typeDecl);
        return c;
    }

    public SimpleSet qualifiedLookupVariable(String name)
    {
        ASTNode.State state = state();
        return SimpleSet.emptySet;
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getPackage()).append("]").toString();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getPackage();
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
        s.append(getPackage());
        return s.toString();
    }

    public boolean isPackageAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.PACKAGE_NAME;
    }

    public boolean isUnknown()
    {
        ASTNode.State state = state();
        return !hasPackage(packageName());
    }

    public boolean hasPackage(String packageName)
    {
        ASTNode.State state = state();
        boolean hasPackage_String_value = getParent().Define_boolean_hasPackage(this, null, packageName);
        return hasPackage_String_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected String tokenString_Package;
    public int Packagestart;
    public int Packageend;
}
