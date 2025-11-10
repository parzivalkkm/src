// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementArrayValue.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import java.util.Collection;
import soot.tagkit.AnnotationArrayElem;

// Referenced classes of package soot.JastAddJ:
//            ElementValue, ASTNode, List, ArrayDecl, 
//            TypeDecl, Annotation

public class ElementArrayValue extends ElementValue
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

    public ElementArrayValue clone()
        throws CloneNotSupportedException
    {
        ElementArrayValue node = (ElementArrayValue)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ElementArrayValue copy()
    {
        try
        {
            ElementArrayValue node = clone();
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

    public ElementArrayValue fullCopy()
    {
        ElementArrayValue tree = copy();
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
        s.append("{");
        for(int i = 0; i < getNumElementValue(); i++)
        {
            getElementValue(i).toString(s);
            s.append(", ");
        }

        s.append("}");
    }

    public void appendAsAttributeTo(Collection list, String name)
    {
        ArrayList elemVals = new ArrayList();
        for(int i = 0; i < getNumElementValue(); i++)
            getElementValue(i).appendAsAttributeTo(elemVals, "default");

        list.add(new AnnotationArrayElem(elemVals, '[', name));
    }

    public ElementArrayValue()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new List(), 0);
    }

    public ElementArrayValue(List p0)
    {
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

    public void setElementValueList(List list)
    {
        setChild(list, 0);
    }

    public int getNumElementValue()
    {
        return getElementValueList().getNumChild();
    }

    public int getNumElementValueNoTransform()
    {
        return getElementValueListNoTransform().getNumChildNoTransform();
    }

    public ElementValue getElementValue(int i)
    {
        return (ElementValue)getElementValueList().getChild(i);
    }

    public void addElementValue(ElementValue node)
    {
        List list = parent != null && state != null ? getElementValueList() : getElementValueListNoTransform();
        list.addChild(node);
    }

    public void addElementValueNoTransform(ElementValue node)
    {
        List list = getElementValueListNoTransform();
        list.addChild(node);
    }

    public void setElementValue(ElementValue node, int i)
    {
        List list = getElementValueList();
        list.setChild(node, i);
    }

    public List getElementValues()
    {
        return getElementValueList();
    }

    public List getElementValuesNoTransform()
    {
        return getElementValueListNoTransform();
    }

    public List getElementValueList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getElementValueListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public boolean validTarget(Annotation a)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumElementValue(); i++)
            if(getElementValue(i).validTarget(a))
                return true;

        return false;
    }

    public ElementValue definesElementTypeValue(String name)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumElementValue(); i++)
            if(getElementValue(i).definesElementTypeValue(name) != null)
                return getElementValue(i).definesElementTypeValue(name);

        return null;
    }

    public boolean hasValue(String s)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumElementValue(); i++)
            if(getElementValue(i).hasValue(s))
                return true;

        return false;
    }

    public boolean commensurateWithArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumElementValue(); i++)
            if(!type.componentType().commensurateWith(getElementValue(i)))
                return false;

        return true;
    }

    public ElementValue Define_ElementValue_lookupElementTypeValue(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getElementValueListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return definesElementTypeValue(name);
        } else
        {
            return getParent().Define_ElementValue_lookupElementTypeValue(this, caller, name);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ElementValue clone()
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
