// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            InterfaceDecl, List, MethodDecl, ASTNode, 
//            Modifiers, BodyDecl, Access, TypeAccess, 
//            TypeDecl, ReferenceType

public class AnnotationDecl extends InterfaceDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        getSuperInterfaceIdList_computed = false;
        getSuperInterfaceIdList_value = null;
        containsElementOf_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AnnotationDecl clone()
        throws CloneNotSupportedException
    {
        AnnotationDecl node = (AnnotationDecl)super.clone();
        node.getSuperInterfaceIdList_computed = false;
        node.getSuperInterfaceIdList_value = null;
        node.containsElementOf_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AnnotationDecl copy()
    {
        try
        {
            AnnotationDecl node = clone();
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

    public AnnotationDecl fullCopy()
    {
        AnnotationDecl tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 3: // '\003'
                    tree.children[i] = new List();
                    break;

                default:
                    ASTNode child = children[i];
                    if(child != null)
                    {
                        child = child.fullCopy();
                        tree.setChild(child, i);
                    }
                    break;
                }

        }
        return tree;
    }

    public void typeCheck()
    {
        super.typeCheck();
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(!(getBodyDecl(i) instanceof MethodDecl))
                continue;
            MethodDecl m = (MethodDecl)getBodyDecl(i);
            if(!m.type().isValidAnnotationMethodReturnType())
                m.error("invalid type for annotation member");
            if(m.annotationMethodOverride())
                m.error((new StringBuilder()).append("annotation method overrides ").append(m.signature()).toString());
        }

        if(containsElementOf(this))
            error("cyclic annotation element type");
    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        s.append((new StringBuilder()).append("@interface ").append(name()).toString());
        s.append(" {");
        for(int i = 0; i < getNumBodyDecl(); i++)
            getBodyDecl(i).toString(s);

        s.append((new StringBuilder()).append(indent()).append("}").toString());
    }

    public AnnotationDecl()
    {
        getSuperInterfaceIdList_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 1);
        setChild(new List(), 2);
    }

    public AnnotationDecl(Modifiers p0, String p1, List p2)
    {
        getSuperInterfaceIdList_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
    }

    public AnnotationDecl(Modifiers p0, Symbol p1, List p2)
    {
        getSuperInterfaceIdList_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
    }

    protected int numChildren()
    {
        return 2;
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

    public void setBodyDeclList(List list)
    {
        setChild(list, 1);
    }

    public int getNumBodyDecl()
    {
        return getBodyDeclList().getNumChild();
    }

    public int getNumBodyDeclNoTransform()
    {
        return getBodyDeclListNoTransform().getNumChildNoTransform();
    }

    public BodyDecl getBodyDecl(int i)
    {
        return (BodyDecl)getBodyDeclList().getChild(i);
    }

    public void addBodyDecl(BodyDecl node)
    {
        List list = parent != null && state != null ? getBodyDeclList() : getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void addBodyDeclNoTransform(BodyDecl node)
    {
        List list = getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void setBodyDecl(BodyDecl node, int i)
    {
        List list = getBodyDeclList();
        list.setChild(node, i);
    }

    public List getBodyDecls()
    {
        return getBodyDeclList();
    }

    public List getBodyDeclsNoTransform()
    {
        return getBodyDeclListNoTransform();
    }

    public List getBodyDeclList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setSuperInterfaceIdList(List list)
    {
        setChild(list, 2);
    }

    public int getNumSuperInterfaceId()
    {
        return getSuperInterfaceIdList().getNumChild();
    }

    public int getNumSuperInterfaceIdNoTransform()
    {
        return getSuperInterfaceIdListNoTransform().getNumChildNoTransform();
    }

    public Access getSuperInterfaceId(int i)
    {
        return (Access)getSuperInterfaceIdList().getChild(i);
    }

    public void addSuperInterfaceId(Access node)
    {
        List list = parent != null && state != null ? getSuperInterfaceIdList() : getSuperInterfaceIdListNoTransform();
        list.addChild(node);
    }

    public void addSuperInterfaceIdNoTransform(Access node)
    {
        List list = getSuperInterfaceIdListNoTransform();
        list.addChild(node);
    }

    public void setSuperInterfaceId(Access node, int i)
    {
        List list = getSuperInterfaceIdList();
        list.setChild(node, i);
    }

    public List getSuperInterfaceIds()
    {
        return getSuperInterfaceIdList();
    }

    public List getSuperInterfaceIdsNoTransform()
    {
        return getSuperInterfaceIdListNoTransform();
    }

    public List getSuperInterfaceIdListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    protected int getSuperInterfaceIdListChildPosition()
    {
        return 2;
    }

    public List getSuperInterfaceIdList()
    {
        if(getSuperInterfaceIdList_computed)
            return (List)getChild(getSuperInterfaceIdListChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSuperInterfaceIdList_value = getSuperInterfaceIdList_compute();
        setSuperInterfaceIdList(getSuperInterfaceIdList_value);
        if(isFinal && num == state().boundariesCrossed)
            getSuperInterfaceIdList_computed = true;
        return (List)getChild(getSuperInterfaceIdListChildPosition());
    }

    private List getSuperInterfaceIdList_compute()
    {
        return (new List()).add(new TypeAccess("java.lang.annotation", "Annotation"));
    }

    public boolean isValidAnnotationMethodReturnType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean containsElementOf(TypeDecl typeDecl)
    {
        Object _parameters = typeDecl;
        if(containsElementOf_TypeDecl_values == null)
            containsElementOf_TypeDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(containsElementOf_TypeDecl_values.containsKey(_parameters))
        {
            Object _o = containsElementOf_TypeDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            containsElementOf_TypeDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(false);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_containsElementOf_TypeDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_containsElementOf_TypeDecl_value = containsElementOf_compute(typeDecl);
                if(new_containsElementOf_TypeDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_containsElementOf_TypeDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                containsElementOf_TypeDecl_values.put(_parameters, Boolean.valueOf(new_containsElementOf_TypeDecl_value));
            } else
            {
                containsElementOf_TypeDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                containsElementOf_compute(typeDecl);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_containsElementOf_TypeDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_containsElementOf_TypeDecl_value = containsElementOf_compute(typeDecl);
            if(state.RESET_CYCLE)
                containsElementOf_TypeDecl_values.remove(_parameters);
            else
            if(new_containsElementOf_TypeDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_containsElementOf_TypeDecl_value);
            }
            return new_containsElementOf_TypeDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean containsElementOf_compute(TypeDecl typeDecl)
    {
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(!(getBodyDecl(i) instanceof MethodDecl))
                continue;
            MethodDecl m = (MethodDecl)getBodyDecl(i);
            if(m.type() == typeDecl)
                return true;
            if((m.type() instanceof AnnotationDecl) && ((AnnotationDecl)m.type()).containsElementOf(typeDecl))
                return true;
        }

        return false;
    }

    public boolean isAnnotationDecl()
    {
        ASTNode.State state = state();
        return true;
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        return super.sootTypeModifiers() | 0x2000;
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("ANNOTATION_TYPE") || name.equals("TYPE");
        else
            return super.Define_boolean_mayUseAnnotationTarget(caller, child, name);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile InterfaceDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile InterfaceDecl copy()
    {
        return copy();
    }

    public volatile InterfaceDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ReferenceType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile TypeDecl clone()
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

    protected boolean getSuperInterfaceIdList_computed;
    protected List getSuperInterfaceIdList_value;
    protected Map containsElementOf_TypeDecl_values;
}
