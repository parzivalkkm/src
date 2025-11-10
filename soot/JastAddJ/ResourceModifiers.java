// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResourceModifiers.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Modifiers, ASTNode, List, Modifier

public class ResourceModifiers extends Modifiers
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isFinal_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ResourceModifiers clone()
        throws CloneNotSupportedException
    {
        ResourceModifiers node = (ResourceModifiers)super.clone();
        node.isFinal_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ResourceModifiers copy()
    {
        try
        {
            ResourceModifiers node = clone();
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

    public ResourceModifiers fullCopy()
    {
        ResourceModifiers tree = copy();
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

    public ResourceModifiers()
    {
        isFinal_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new List(), 0);
    }

    public ResourceModifiers(List p0)
    {
        isFinal_computed = false;
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifierList(List list)
    {
        setChild(list, 0);
    }

    public int getNumModifier()
    {
        return getModifierList().getNumChild();
    }

    public int getNumModifierNoTransform()
    {
        return getModifierListNoTransform().getNumChildNoTransform();
    }

    public Modifier getModifier(int i)
    {
        return (Modifier)getModifierList().getChild(i);
    }

    public void addModifier(Modifier node)
    {
        List list = parent != null && state != null ? getModifierList() : getModifierListNoTransform();
        list.addChild(node);
    }

    public void addModifierNoTransform(Modifier node)
    {
        List list = getModifierListNoTransform();
        list.addChild(node);
    }

    public void setModifier(Modifier node, int i)
    {
        List list = getModifierList();
        list.setChild(node, i);
    }

    public List getModifiers()
    {
        return getModifierList();
    }

    public List getModifiersNoTransform()
    {
        return getModifierListNoTransform();
    }

    public List getModifierList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getModifierListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public boolean isFinal()
    {
        if(isFinal_computed)
            return isFinal_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isFinal_value = isFinal_compute();
        if(isFinal && num == state().boundariesCrossed)
            isFinal_computed = true;
        return isFinal_value;
    }

    private boolean isFinal_compute()
    {
        return true;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Modifiers fullCopy()
    {
        return fullCopy();
    }

    public volatile Modifiers copy()
    {
        return copy();
    }

    public volatile Modifiers clone()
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

    protected boolean isFinal_computed;
    protected boolean isFinal_value;
}
