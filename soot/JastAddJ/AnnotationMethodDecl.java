// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationMethodDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import soot.SootMethod;
import soot.tagkit.AnnotationDefaultTag;
import soot.tagkit.AnnotationElem;

// Referenced classes of package soot.JastAddJ:
//            MethodDecl, ASTNode, List, Opt, 
//            Modifiers, Access, ParameterDeclaration, Block, 
//            ElementValue, TypeDecl, MemberDecl, BodyDecl

public class AnnotationMethodDecl extends MethodDecl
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

    public AnnotationMethodDecl clone()
        throws CloneNotSupportedException
    {
        AnnotationMethodDecl node = (AnnotationMethodDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AnnotationMethodDecl copy()
    {
        try
        {
            AnnotationMethodDecl node = clone();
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

    public AnnotationMethodDecl fullCopy()
    {
        AnnotationMethodDecl tree = copy();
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
        super.typeCheck();
        if(hasDefaultValue() && !type().commensurateWith(getDefaultValue()))
            error((new StringBuilder()).append(type().typeName()).append(" is not commensurate with ").append(getDefaultValue().type().typeName()).toString());
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(name()).append("()").toString());
        if(hasDefaultValue())
        {
            s.append(" default ");
            getDefaultValue().toString(s);
        }
        s.append(";\n");
    }

    public void addAttributes()
    {
        super.addAttributes();
        if(hasDefaultValue())
        {
            ArrayList elements = new ArrayList(1);
            getDefaultValue().appendAsAttributeTo(elements, "default");
            AnnotationDefaultTag tag = new AnnotationDefaultTag((AnnotationElem)elements.get(0));
            sootMethod.addTag(tag);
        }
    }

    public AnnotationMethodDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[6];
        setChild(new List(), 2);
        setChild(new List(), 3);
        setChild(new Opt(), 4);
        setChild(new Opt(), 5);
    }

    public AnnotationMethodDecl(Modifiers p0, Access p1, String p2, List p3, List p4, Opt p5, Opt p6)
    {
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
    }

    public AnnotationMethodDecl(Modifiers p0, Access p1, Symbol p2, List p3, List p4, Opt p5, Opt p6)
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

    public void setDefaultValueOpt(Opt opt)
    {
        setChild(opt, 5);
    }

    public boolean hasDefaultValue()
    {
        return getDefaultValueOpt().getNumChild() != 0;
    }

    public ElementValue getDefaultValue()
    {
        return (ElementValue)getDefaultValueOpt().getChild(0);
    }

    public void setDefaultValue(ElementValue node)
    {
        getDefaultValueOpt().setChild(node, 0);
    }

    public Opt getDefaultValueOpt()
    {
        return (Opt)getChild(5);
    }

    public Opt getDefaultValueOptNoTransform()
    {
        return (Opt)getChildNoTransform(5);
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
}
