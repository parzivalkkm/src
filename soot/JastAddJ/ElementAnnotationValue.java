// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementAnnotationValue.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import java.util.Collection;
import soot.tagkit.AnnotationAnnotationElem;
import soot.tagkit.AnnotationTag;

// Referenced classes of package soot.JastAddJ:
//            ElementValue, ASTNode, Annotation, TypeDecl

public class ElementAnnotationValue extends ElementValue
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

    public ElementAnnotationValue clone()
        throws CloneNotSupportedException
    {
        ElementAnnotationValue node = (ElementAnnotationValue)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ElementAnnotationValue copy()
    {
        try
        {
            ElementAnnotationValue node = clone();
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

    public ElementAnnotationValue fullCopy()
    {
        ElementAnnotationValue tree = copy();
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
        getAnnotation().toString(s);
    }

    public void appendAsAttributeTo(Collection list, String name)
    {
        ArrayList elemVals = new ArrayList();
        getAnnotation().appendAsAttributeTo(elemVals);
        list.add(new AnnotationAnnotationElem((AnnotationTag)elemVals.get(0), '@', name));
    }

    public ElementAnnotationValue()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ElementAnnotationValue(Annotation p0)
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

    public void setAnnotation(Annotation node)
    {
        setChild(node, 0);
    }

    public Annotation getAnnotation()
    {
        return (Annotation)getChild(0);
    }

    public Annotation getAnnotationNoTransform()
    {
        return (Annotation)getChildNoTransform(0);
    }

    public boolean commensurateWithTypeDecl(TypeDecl type)
    {
        ASTNode.State state = state();
        return type() == type;
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return getAnnotation().type();
    }

    public Annotation lookupAnnotation(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        Annotation lookupAnnotation_TypeDecl_value = getParent().Define_Annotation_lookupAnnotation(this, null, typeDecl);
        return lookupAnnotation_TypeDecl_value;
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getAnnotationNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public Annotation Define_Annotation_lookupAnnotation(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        if(caller == getAnnotationNoTransform())
            return getAnnotation().type() != typeDecl ? lookupAnnotation(typeDecl) : getAnnotation();
        else
            return getParent().Define_Annotation_lookupAnnotation(this, caller, typeDecl);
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
