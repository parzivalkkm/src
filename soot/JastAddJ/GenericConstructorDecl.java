// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericConstructorDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ConstructorDecl, ASTNode, List, Opt, 
//            Modifiers, ParameterDeclaration, Access, Stmt, 
//            Block, TypeVariable, SimpleSet, NameType, 
//            BodyDecl

public class GenericConstructorDecl extends ConstructorDecl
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

    public GenericConstructorDecl clone()
        throws CloneNotSupportedException
    {
        GenericConstructorDecl node = (GenericConstructorDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public GenericConstructorDecl copy()
    {
        try
        {
            GenericConstructorDecl node = clone();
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

    public GenericConstructorDecl fullCopy()
    {
        GenericConstructorDecl tree = copy();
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
        getModifiers().toString(s);
        s.append(" <");
        for(int i = 0; i < getNumTypeParameter(); i++)
        {
            if(i != 0)
                s.append(", ");
            original().getTypeParameter(i).toString(s);
        }

        s.append("> ");
        s.append((new StringBuilder()).append(getID()).append("(").toString());
        if(getNumParameter() > 0)
        {
            getParameter(0).toString(s);
            for(int i = 1; i < getNumParameter(); i++)
            {
                s.append(", ");
                getParameter(i).toString(s);
            }

        }
        s.append(")");
        if(getNumException() > 0)
        {
            s.append(" throws ");
            getException(0).toString(s);
            for(int i = 1; i < getNumException(); i++)
            {
                s.append(", ");
                getException(i).toString(s);
            }

        }
        s.append(" {");
        if(hasConstructorInvocation())
        {
            s.append(indent());
            getConstructorInvocation().toString(s);
        }
        for(int i = 0; i < getBlock().getNumStmt(); i++)
        {
            s.append(indent());
            getBlock().getStmt(i).toString(s);
        }

        s.append(indent());
        s.append("}");
    }

    public GenericConstructorDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[6];
        setChild(new List(), 1);
        setChild(new List(), 2);
        setChild(new Opt(), 3);
        setChild(new List(), 5);
    }

    public GenericConstructorDecl(Modifiers p0, String p1, List p2, List p3, Opt p4, Block p5, List p6)
    {
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
    }

    public GenericConstructorDecl(Modifiers p0, Symbol p1, List p2, List p3, Opt p4, Block p5, List p6)
    {
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
    }

    protected int numChildren()
    {
        return 6;
    }

    public boolean mayHaveRewrite()
    {
        return true;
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

    public void setParameterList(List list)
    {
        setChild(list, 1);
    }

    public int getNumParameter()
    {
        return getParameterList().getNumChild();
    }

    public int getNumParameterNoTransform()
    {
        return getParameterListNoTransform().getNumChildNoTransform();
    }

    public ParameterDeclaration getParameter(int i)
    {
        return (ParameterDeclaration)getParameterList().getChild(i);
    }

    public void addParameter(ParameterDeclaration node)
    {
        List list = parent != null && state != null ? getParameterList() : getParameterListNoTransform();
        list.addChild(node);
    }

    public void addParameterNoTransform(ParameterDeclaration node)
    {
        List list = getParameterListNoTransform();
        list.addChild(node);
    }

    public void setParameter(ParameterDeclaration node, int i)
    {
        List list = getParameterList();
        list.setChild(node, i);
    }

    public List getParameters()
    {
        return getParameterList();
    }

    public List getParametersNoTransform()
    {
        return getParameterListNoTransform();
    }

    public List getParameterList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getParameterListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setExceptionList(List list)
    {
        setChild(list, 2);
    }

    public int getNumException()
    {
        return getExceptionList().getNumChild();
    }

    public int getNumExceptionNoTransform()
    {
        return getExceptionListNoTransform().getNumChildNoTransform();
    }

    public Access getException(int i)
    {
        return (Access)getExceptionList().getChild(i);
    }

    public void addException(Access node)
    {
        List list = parent != null && state != null ? getExceptionList() : getExceptionListNoTransform();
        list.addChild(node);
    }

    public void addExceptionNoTransform(Access node)
    {
        List list = getExceptionListNoTransform();
        list.addChild(node);
    }

    public void setException(Access node, int i)
    {
        List list = getExceptionList();
        list.setChild(node, i);
    }

    public List getExceptions()
    {
        return getExceptionList();
    }

    public List getExceptionsNoTransform()
    {
        return getExceptionListNoTransform();
    }

    public List getExceptionList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getExceptionListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setConstructorInvocationOpt(Opt opt)
    {
        setChild(opt, 3);
    }

    public boolean hasConstructorInvocation()
    {
        return getConstructorInvocationOpt().getNumChild() != 0;
    }

    public Stmt getConstructorInvocation()
    {
        return (Stmt)getConstructorInvocationOpt().getChild(0);
    }

    public void setConstructorInvocation(Stmt node)
    {
        getConstructorInvocationOpt().setChild(node, 0);
    }

    public Opt getConstructorInvocationOpt()
    {
        return (Opt)getChild(3);
    }

    public Opt getConstructorInvocationOptNoTransform()
    {
        return (Opt)getChildNoTransform(3);
    }

    public void setBlock(Block node)
    {
        setChild(node, 4);
    }

    public Block getBlock()
    {
        return (Block)getChild(4);
    }

    public Block getBlockNoTransform()
    {
        return (Block)getChildNoTransform(4);
    }

    public void setTypeParameterList(List list)
    {
        setChild(list, 5);
    }

    public int getNumTypeParameter()
    {
        return getTypeParameterList().getNumChild();
    }

    public int getNumTypeParameterNoTransform()
    {
        return getTypeParameterListNoTransform().getNumChildNoTransform();
    }

    public TypeVariable getTypeParameter(int i)
    {
        return (TypeVariable)getTypeParameterList().getChild(i);
    }

    public void addTypeParameter(TypeVariable node)
    {
        List list = parent != null && state != null ? getTypeParameterList() : getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void addTypeParameterNoTransform(TypeVariable node)
    {
        List list = getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void setTypeParameter(TypeVariable node, int i)
    {
        List list = getTypeParameterList();
        list.setChild(node, i);
    }

    public List getTypeParameters()
    {
        return getTypeParameterList();
    }

    public List getTypeParametersNoTransform()
    {
        return getTypeParameterListNoTransform();
    }

    public List getTypeParameterList()
    {
        List list = (List)getChild(5);
        list.getNumChild();
        return list;
    }

    public List getTypeParameterListNoTransform()
    {
        return (List)getChildNoTransform(5);
    }

    public SimpleSet localLookupType(String name)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumTypeParameter(); i++)
            if(original().getTypeParameter(i).name().equals(name))
                return SimpleSet.emptySet.add(original().getTypeParameter(i));

        return SimpleSet.emptySet;
    }

    public GenericConstructorDecl original()
    {
        ASTNode.State state = state();
        return original == null ? this : original;
    }

    public SimpleSet lookupType(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        return lookupType_String_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeParameterListNoTransform())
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
        int childIndex = getIndexOfChild(caller);
        return localLookupType(name).isEmpty() ? lookupType(name) : localLookupType(name);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ConstructorDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile ConstructorDecl copy()
    {
        return copy();
    }

    public volatile ConstructorDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile BodyDecl clone()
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

    public GenericConstructorDecl original;
}
