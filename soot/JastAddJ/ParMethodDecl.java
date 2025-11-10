// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMethodDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            MethodDecl, ASTNode, List, Opt, 
//            Modifiers, Access, ParameterDeclaration, Block, 
//            Parameterization, GenericMethodDecl, TypeDecl, TypeVariable, 
//            MemberDecl, BodyDecl

public class ParMethodDecl extends MethodDecl
    implements Cloneable, Parameterization
{

    public void flushCache()
    {
        super.flushCache();
        genericMethodDecl_computed = false;
        genericMethodDecl_value = null;
        sourceMethodDecl_computed = false;
        sourceMethodDecl_value = null;
        moreSpecificThan_MethodDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParMethodDecl clone()
        throws CloneNotSupportedException
    {
        ParMethodDecl node = (ParMethodDecl)super.clone();
        node.genericMethodDecl_computed = false;
        node.genericMethodDecl_value = null;
        node.sourceMethodDecl_computed = false;
        node.sourceMethodDecl_value = null;
        node.moreSpecificThan_MethodDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParMethodDecl copy()
    {
        try
        {
            ParMethodDecl node = clone();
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

    public ParMethodDecl fullCopy()
    {
        ParMethodDecl tree = copy();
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

    public void collectErrors()
    {
    }

    public TypeDecl substitute(TypeVariable typeVariable)
    {
        for(int i = 0; i < numTypeParameter(); i++)
            if(typeParameter(i) == typeVariable)
                return getTypeArgument(i).type();

        return genericMethodDecl().hostType().substitute(typeVariable);
    }

    public boolean isRawType()
    {
        return false;
    }

    public int numTypeParameter()
    {
        return genericMethodDecl().original().getNumTypeParameter();
    }

    public TypeVariable typeParameter(int index)
    {
        return genericMethodDecl().original().getTypeParameter(index);
    }

    public void transformation()
    {
    }

    public ParMethodDecl()
    {
        genericMethodDecl_computed = false;
        sourceMethodDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[6];
        setChild(new List(), 2);
        setChild(new List(), 3);
        setChild(new Opt(), 4);
        setChild(new List(), 5);
    }

    public ParMethodDecl(Modifiers p0, Access p1, String p2, List p3, List p4, Opt p5, List p6, 
            GenericMethodDecl p7)
    {
        genericMethodDecl_computed = false;
        sourceMethodDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
        setGenericMethodDecl(p7);
    }

    public ParMethodDecl(Modifiers p0, Access p1, Symbol p2, List p3, List p4, Opt p5, List p6, 
            GenericMethodDecl p7)
    {
        genericMethodDecl_computed = false;
        sourceMethodDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
        setGenericMethodDecl(p7);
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

    public void setGenericMethodDecl(GenericMethodDecl value)
    {
        tokenGenericMethodDecl_GenericMethodDecl = value;
    }

    public GenericMethodDecl getGenericMethodDecl()
    {
        return tokenGenericMethodDecl_GenericMethodDecl;
    }

    public GenericMethodDecl genericMethodDecl()
    {
        if(genericMethodDecl_computed)
            return genericMethodDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        genericMethodDecl_value = genericMethodDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            genericMethodDecl_computed = true;
        return genericMethodDecl_value;
    }

    private GenericMethodDecl genericMethodDecl_compute()
    {
        return getGenericMethodDecl();
    }

    public MethodDecl sourceMethodDecl()
    {
        if(sourceMethodDecl_computed)
            return sourceMethodDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceMethodDecl_value = sourceMethodDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceMethodDecl_computed = true;
        return sourceMethodDecl_value;
    }

    private MethodDecl sourceMethodDecl_compute()
    {
        return genericMethodDecl().original().sourceMethodDecl();
    }

    public boolean moreSpecificThan(MethodDecl m)
    {
        Object _parameters = m;
        if(moreSpecificThan_MethodDecl_values == null)
            moreSpecificThan_MethodDecl_values = new HashMap(4);
        if(moreSpecificThan_MethodDecl_values.containsKey(_parameters))
            return ((Boolean)moreSpecificThan_MethodDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean moreSpecificThan_MethodDecl_value = moreSpecificThan_compute(m);
        if(isFinal && num == state().boundariesCrossed)
            moreSpecificThan_MethodDecl_values.put(_parameters, Boolean.valueOf(moreSpecificThan_MethodDecl_value));
        return moreSpecificThan_MethodDecl_value;
    }

    private boolean moreSpecificThan_compute(MethodDecl m)
    {
        return genericMethodDecl().moreSpecificThan(((MethodDecl) ((m instanceof ParMethodDecl) ? ((MethodDecl) (((ParMethodDecl)m).genericMethodDecl())) : m)));
    }

    public MethodDecl erasedMethod()
    {
        ASTNode.State state = state();
        return genericMethodDecl().erasedMethod();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected GenericMethodDecl tokenGenericMethodDecl_GenericMethodDecl;
    protected boolean genericMethodDecl_computed;
    protected GenericMethodDecl genericMethodDecl_value;
    protected boolean sourceMethodDecl_computed;
    protected MethodDecl sourceMethodDecl_value;
    protected Map moreSpecificThan_MethodDecl_values;
}
