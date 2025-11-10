// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResourceDeclaration.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            VariableDeclaration, ASTNode, Opt, Modifiers, 
//            Access, Expr, TypeDecl, NameType, 
//            Stmt

public class ResourceDeclaration extends VariableDeclaration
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

    public ResourceDeclaration clone()
        throws CloneNotSupportedException
    {
        ResourceDeclaration node = (ResourceDeclaration)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ResourceDeclaration copy()
    {
        try
        {
            ResourceDeclaration node = clone();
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

    public ResourceDeclaration fullCopy()
    {
        ResourceDeclaration tree = copy();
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

    public void typeCheck()
    {
        TypeDecl typeAutoCloseable = lookupType("java.lang", "AutoCloseable");
        if(typeAutoCloseable == null)
            error("java.lang.AutoCloseable not found");
        else
        if(!getTypeAccess().type().instanceOf(typeAutoCloseable))
            error("Resource specification must declare an AutoCloseable resource");
    }

    public void nameCheck()
    {
        if(resourcePreviouslyDeclared(name()))
            error((new StringBuilder()).append("A resource with the name ").append(name()).append(" has already been declared in this try statement.").toString());
        super.nameCheck();
    }

    public ResourceDeclaration()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 2);
    }

    public ResourceDeclaration(Modifiers p0, Access p1, String p2, Opt p3)
    {
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
    }

    public ResourceDeclaration(Modifiers p0, Access p1, Symbol p2, Opt p3)
    {
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
    }

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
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

    public void setInitOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasInit()
    {
        return getInitOpt().getNumChild() != 0;
    }

    public Expr getInit()
    {
        return (Expr)getInitOpt().getChild(0);
    }

    public void setInit(Expr node)
    {
        getInitOpt().setChild(node, 0);
    }

    public Opt getInitOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return super.Define_NameType_nameType(caller, child);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile VariableDeclaration fullCopy()
    {
        return fullCopy();
    }

    public volatile VariableDeclaration copy()
    {
        return copy();
    }

    public volatile VariableDeclaration clone()
        throws CloneNotSupportedException
    {
        return clone();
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
}
