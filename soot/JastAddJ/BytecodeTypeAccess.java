// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytecodeTypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Iterator;

// Referenced classes of package soot.JastAddJ:
//            TypeAccess, TypeDecl, Access, SimpleSet, 
//            ASTNode, Expr

public class BytecodeTypeAccess extends TypeAccess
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

    public BytecodeTypeAccess clone()
        throws CloneNotSupportedException
    {
        BytecodeTypeAccess node = (BytecodeTypeAccess)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BytecodeTypeAccess copy()
    {
        try
        {
            BytecodeTypeAccess node = clone();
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

    public BytecodeTypeAccess fullCopy()
    {
        BytecodeTypeAccess tree = copy();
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

    public BytecodeTypeAccess()
    {
    }

    public void init$Children()
    {
    }

    public BytecodeTypeAccess(String p0, String p1)
    {
        setPackage(p0);
        setID(p1);
    }

    public BytecodeTypeAccess(Symbol p0, Symbol p1)
    {
        setPackage(p0);
        setID(p1);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return true;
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

    public ASTNode rewriteTo()
    {
        state().duringBoundNames++;
        ASTNode result = rewriteRule0();
        state().duringBoundNames--;
        return result;
    }

    private Access rewriteRule0()
    {
        if(name().indexOf("$") == -1)
            return new TypeAccess(packageName(), name());
        String names[] = name().split("\\$");
        Access a = null;
        String newName = null;
        TypeDecl type = null;
        for(int i = 0; i < names.length; i++)
        {
            newName = newName != null ? (new StringBuilder()).append(newName).append("$").append(names[i]).toString() : names[i];
            SimpleSet set;
            if(type != null)
                set = type.memberTypes(newName);
            else
            if(packageName().equals(""))
            {
                set = lookupType(newName);
            } else
            {
                TypeDecl typeDecl = lookupType(packageName(), newName);
                set = SimpleSet.emptySet;
                if(typeDecl != null)
                    set = set.add(typeDecl);
            }
            if(!set.isEmpty())
            {
                a = ((Access) (a != null ? ((Access) (a.qualifiesAccess(new TypeAccess(newName)))) : ((Access) (new TypeAccess(packageName(), newName)))));
                type = (TypeDecl)set.iterator().next();
                newName = null;
            }
        }

        if(a == null)
            a = new TypeAccess(packageName(), name());
        return a;
    }

    public volatile TypeAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile TypeAccess copy()
    {
        return copy();
    }

    public volatile TypeAccess clone()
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
