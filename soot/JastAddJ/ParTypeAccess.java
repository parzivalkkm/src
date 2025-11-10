// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParTypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Access, GenericTypeDecl, ParTypeDecl, ASTNode, 
//            List, TypeDecl, Expr, TypeVariable, 
//            SimpleSet

public class ParTypeAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParTypeAccess clone()
        throws CloneNotSupportedException
    {
        ParTypeAccess node = (ParTypeAccess)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParTypeAccess copy()
    {
        try
        {
            ParTypeAccess node = clone();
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

    public ParTypeAccess fullCopy()
    {
        ParTypeAccess tree = copy();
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

    public boolean isRaw()
    {
        return false;
    }

    public void typeCheck()
    {
        super.typeCheck();
        if(!genericDecl().isUnknown())
        {
            TypeDecl type = type();
            if(!genericDecl().isGenericType())
                error((new StringBuilder()).append(genericDecl().typeName()).append(" is not a generic type but used as one in ").append(this).toString());
            else
            if(!type.isRawType() && type.isNestedType() && type.enclosingType().isRawType())
            {
                error("Can not access a member type of a raw type as a parameterized type");
            } else
            {
                GenericTypeDecl decl = (GenericTypeDecl)genericDecl();
                GenericTypeDecl original = (GenericTypeDecl)decl.original();
                if(original.getNumTypeParameter() != getNumTypeArgument())
                {
                    error((new StringBuilder()).append(decl.typeName()).append(" takes ").append(original.getNumTypeParameter()).append(" type parameters, not ").append(getNumTypeArgument()).append(" as used in ").append(this).toString());
                } else
                {
                    ParTypeDecl typeDecl = (ParTypeDecl)type();
                    for(int i = 0; i < getNumTypeArgument(); i++)
                        if(!getTypeArgument(i).type().instanceOf(original.getTypeParameter(i)))
                            error((new StringBuilder()).append("type argument ").append(i).append(" is of type ").append(getTypeArgument(i).type().typeName()).append(" which is not a subtype of ").append(original.getTypeParameter(i).typeName()).toString());

                }
            }
        }
    }

    public void toString(StringBuffer s)
    {
        getTypeAccess().toString(s);
        s.append("<");
        for(int i = 0; i < getNumTypeArgument(); i++)
        {
            if(i != 0)
                s.append(", ");
            getTypeArgument(i).toString(s);
        }

        s.append(">");
    }

    public ParTypeAccess()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 1);
    }

    public ParTypeAccess(Access p0, List p1)
    {
        type_computed = false;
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(0);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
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

    public Expr unqualifiedScope()
    {
        ASTNode.State state = state();
        return (getParent() instanceof Access) ? ((Access)getParent()).unqualifiedScope() : super.unqualifiedScope();
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        TypeDecl typeDecl = genericDecl();
        if(typeDecl instanceof GenericTypeDecl)
        {
            if(unqualifiedScope().inExtendsOrImplements())
                return ((GenericTypeDecl)typeDecl).lookupParTypeDecl(this);
            ArrayList args = new ArrayList();
            for(int i = 0; i < getNumTypeArgument(); i++)
                args.add(getTypeArgument(i).type());

            return ((GenericTypeDecl)typeDecl).lookupParTypeDecl(args);
        } else
        {
            return typeDecl;
        }
    }

    public TypeDecl genericDecl()
    {
        ASTNode.State state = state();
        return getTypeAccess().type();
    }

    public boolean isTypeAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public Access substituted(Collection original, List substitution)
    {
        ASTNode.State state = state();
        List substArgs = new List();
        Access arg;
        for(Iterator iterator = getTypeArgumentList().iterator(); iterator.hasNext(); substArgs.add(arg.substituted(original, substitution)))
            arg = (Access)iterator.next();

        return new ParTypeAccess(getTypeAccess().substituted(original, substitution), substArgs);
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getTypeArgumentListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupType(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
        }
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

    protected boolean type_computed;
    protected TypeDecl type_value;
}
