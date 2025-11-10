// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlaceholderMethodDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            GenericMethodDecl, ASTNode, List, Opt, 
//            Modifiers, Access, ParameterDeclaration, Block, 
//            TypeVariable, MethodDecl, MemberDecl, BodyDecl

public class PlaceholderMethodDecl extends GenericMethodDecl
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

    public PlaceholderMethodDecl clone()
        throws CloneNotSupportedException
    {
        PlaceholderMethodDecl node = (PlaceholderMethodDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PlaceholderMethodDecl copy()
    {
        try
        {
            PlaceholderMethodDecl node = clone();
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

    public PlaceholderMethodDecl fullCopy()
    {
        PlaceholderMethodDecl tree = copy();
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
    }

    public void typeCheck()
    {
    }

    public void exceptionHandling()
    {
    }

    public void checkUnreachableStmt()
    {
    }

    public void definiteAssignment()
    {
    }

    public void checkModifiers()
    {
    }

    public void toString(StringBuffer stringbuffer)
    {
    }

    public PlaceholderMethodDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[6];
        setChild(new List(), 2);
        setChild(new List(), 3);
        setChild(new Opt(), 4);
        setChild(new List(), 5);
    }

    public PlaceholderMethodDecl(Modifiers p0, Access p1, String p2, List p3, List p4, Opt p5, List p6)
    {
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
    }

    public PlaceholderMethodDecl(Modifiers p0, Access p1, Symbol p2, List p3, List p4, Opt p5, List p6)
    {
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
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

    public void setParameterList(List list)
    {
        setChild(list, 2);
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
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getParameterListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setExceptionList(List list)
    {
        setChild(list, 3);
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
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getExceptionListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    public void setBlockOpt(Opt opt)
    {
        setChild(opt, 4);
    }

    public boolean hasBlock()
    {
        return getBlockOpt().getNumChild() != 0;
    }

    public Block getBlock()
    {
        return (Block)getBlockOpt().getChild(0);
    }

    public void setBlock(Block node)
    {
        getBlockOpt().setChild(node, 0);
    }

    public Opt getBlockOpt()
    {
        return (Opt)getChild(4);
    }

    public Opt getBlockOptNoTransform()
    {
        return (Opt)getChildNoTransform(4);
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

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile GenericMethodDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile GenericMethodDecl copy()
    {
        return copy();
    }

    public volatile GenericMethodDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile MethodDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile MethodDecl copy()
    {
        return copy();
    }

    public volatile MethodDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile MemberDecl clone()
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
}
