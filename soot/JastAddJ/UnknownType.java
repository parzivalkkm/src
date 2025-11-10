// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            ClassDecl, ASTNode, Opt, List, 
//            Modifiers, Access, BodyDecl, TypeDecl, 
//            InterfaceDecl, ArrayDecl, PrimitiveType, NullType, 
//            ReferenceType

public class UnknownType extends ClassDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        instanceOf_TypeDecl_values = null;
        subtype_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public UnknownType clone()
        throws CloneNotSupportedException
    {
        UnknownType node = (UnknownType)super.clone();
        node.instanceOf_TypeDecl_values = null;
        node.subtype_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public UnknownType copy()
    {
        try
        {
            UnknownType node = clone();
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

    public UnknownType fullCopy()
    {
        UnknownType tree = copy();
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

    public UnknownType()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
        setChild(new List(), 3);
    }

    public UnknownType(Modifiers p0, String p1, Opt p2, List p3, List p4)
    {
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
    }

    public UnknownType(Modifiers p0, Symbol p1, Opt p2, List p3, List p4)
    {
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
    }

    protected int numChildren()
    {
        return 4;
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

    public void setSuperClassAccessOpt(Opt opt)
    {
        setChild(opt, 1);
    }

    public boolean hasSuperClassAccess()
    {
        return getSuperClassAccessOpt().getNumChild() != 0;
    }

    public Access getSuperClassAccess()
    {
        return (Access)getSuperClassAccessOpt().getChild(0);
    }

    public void setSuperClassAccess(Access node)
    {
        getSuperClassAccessOpt().setChild(node, 0);
    }

    public Opt getSuperClassAccessOpt()
    {
        return (Opt)getChild(1);
    }

    public Opt getSuperClassAccessOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public void setImplementsList(List list)
    {
        setChild(list, 2);
    }

    public int getNumImplements()
    {
        return getImplementsList().getNumChild();
    }

    public int getNumImplementsNoTransform()
    {
        return getImplementsListNoTransform().getNumChildNoTransform();
    }

    public Access getImplements(int i)
    {
        return (Access)getImplementsList().getChild(i);
    }

    public void addImplements(Access node)
    {
        List list = parent != null && state != null ? getImplementsList() : getImplementsListNoTransform();
        list.addChild(node);
    }

    public void addImplementsNoTransform(Access node)
    {
        List list = getImplementsListNoTransform();
        list.addChild(node);
    }

    public void setImplements(Access node, int i)
    {
        List list = getImplementsList();
        list.setChild(node, i);
    }

    public List getImplementss()
    {
        return getImplementsList();
    }

    public List getImplementssNoTransform()
    {
        return getImplementsListNoTransform();
    }

    public List getImplementsList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getImplementsListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setBodyDeclList(List list)
    {
        setChild(list, 3);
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
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    public boolean isReferenceType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isPrimitiveType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isNumericType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isIntegralType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isBoolean()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isInt()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isUnknown()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean instanceOf(TypeDecl type)
    {
        Object _parameters = type;
        if(instanceOf_TypeDecl_values == null)
            instanceOf_TypeDecl_values = new HashMap(4);
        if(instanceOf_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)instanceOf_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean instanceOf_TypeDecl_value = instanceOf_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            instanceOf_TypeDecl_values.put(_parameters, Boolean.valueOf(instanceOf_TypeDecl_value));
        return instanceOf_TypeDecl_value;
    }

    private boolean instanceOf_compute(TypeDecl type)
    {
        return subtype(type);
    }

    public boolean isSupertypeOfClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isSupertypeOfInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isSupertypeOfArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isSupertypeOfPrimitiveType(PrimitiveType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isSupertypeOfNullType(NullType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl unaryNumericPromotion()
    {
        ASTNode.State state = state();
        return this;
    }

    public TypeDecl binaryNumericPromotion(TypeDecl type)
    {
        ASTNode.State state = state();
        return this;
    }

    public boolean subtype(TypeDecl type)
    {
        Object _parameters = type;
        if(subtype_TypeDecl_values == null)
            subtype_TypeDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(subtype_TypeDecl_values.containsKey(_parameters))
        {
            Object _o = subtype_TypeDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            subtype_TypeDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_subtype_TypeDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_subtype_TypeDecl_value = subtype_compute(type);
                if(new_subtype_TypeDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_subtype_TypeDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                subtype_TypeDecl_values.put(_parameters, Boolean.valueOf(new_subtype_TypeDecl_value));
            } else
            {
                subtype_TypeDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                subtype_compute(type);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_subtype_TypeDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_subtype_TypeDecl_value = subtype_compute(type);
            if(state.RESET_CYCLE)
                subtype_TypeDecl_values.remove(_parameters);
            else
            if(new_subtype_TypeDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_subtype_TypeDecl_value);
            }
            return new_subtype_TypeDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean subtype_compute(TypeDecl type)
    {
        return true;
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean supertypePrimitiveType(PrimitiveType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean supertypeNullType(NullType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ClassDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile ClassDecl copy()
    {
        return copy();
    }

    public volatile ClassDecl clone()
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

    protected Map instanceOf_TypeDecl_values;
    protected Map subtype_TypeDecl_values;
}
