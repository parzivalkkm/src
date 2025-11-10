// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParConstructorDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ConstructorDecl, ASTNode, List, Opt, 
//            Modifiers, ParameterDeclaration, Access, Stmt, 
//            Block, GenericConstructorDecl, BodyDecl

public class ParConstructorDecl extends ConstructorDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        genericConstructorDecl_computed = false;
        genericConstructorDecl_value = null;
        sourceConstructorDecl_computed = false;
        sourceConstructorDecl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParConstructorDecl clone()
        throws CloneNotSupportedException
    {
        ParConstructorDecl node = (ParConstructorDecl)super.clone();
        node.genericConstructorDecl_computed = false;
        node.genericConstructorDecl_value = null;
        node.sourceConstructorDecl_computed = false;
        node.sourceConstructorDecl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParConstructorDecl copy()
    {
        try
        {
            ParConstructorDecl node = clone();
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

    public ParConstructorDecl fullCopy()
    {
        ParConstructorDecl tree = copy();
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

    public ParConstructorDecl()
    {
        genericConstructorDecl_computed = false;
        sourceConstructorDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[6];
        setChild(new List(), 1);
        setChild(new List(), 2);
        setChild(new Opt(), 3);
        setChild(new List(), 5);
    }

    public ParConstructorDecl(Modifiers p0, String p1, List p2, List p3, Opt p4, Block p5, List p6)
    {
        genericConstructorDecl_computed = false;
        sourceConstructorDecl_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
    }

    public ParConstructorDecl(Modifiers p0, Symbol p1, List p2, List p3, Opt p4, Block p5, List p6)
    {
        genericConstructorDecl_computed = false;
        sourceConstructorDecl_computed = false;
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

    public void setTypeArgumentList(List list)
    {
        setChild(list, 5);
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
        List list = (List)getChild(5);
        list.getNumChild();
        return list;
    }

    public List getTypeArgumentListNoTransform()
    {
        return (List)getChildNoTransform(5);
    }

    public GenericConstructorDecl genericConstructorDecl()
    {
        if(genericConstructorDecl_computed)
            return genericConstructorDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        genericConstructorDecl_value = genericConstructorDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            genericConstructorDecl_computed = true;
        return genericConstructorDecl_value;
    }

    private GenericConstructorDecl genericConstructorDecl_compute()
    {
        if(getParent() != null && (getParent().getParent() instanceof GenericConstructorDecl))
            return (GenericConstructorDecl)getParent().getParent();
        else
            return null;
    }

    public ConstructorDecl sourceConstructorDecl()
    {
        if(sourceConstructorDecl_computed)
            return sourceConstructorDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceConstructorDecl_value = sourceConstructorDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceConstructorDecl_computed = true;
        return sourceConstructorDecl_value;
    }

    private ConstructorDecl sourceConstructorDecl_compute()
    {
        return genericConstructorDecl().original().sourceConstructorDecl();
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

    protected boolean genericConstructorDecl_computed;
    protected GenericConstructorDecl genericConstructorDecl_value;
    protected boolean sourceConstructorDecl_computed;
    protected ConstructorDecl sourceConstructorDecl_value;
}
