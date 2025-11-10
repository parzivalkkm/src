// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GLBType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.SootClass;

// Referenced classes of package soot.JastAddJ:
//            ReferenceType, ASTNode, List, Modifiers, 
//            BodyDecl, Access, TypeDecl, LUBType

public class GLBType extends ReferenceType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        subtype_TypeDecl_values = null;
        getSootClassDecl_computed = false;
        getSootClassDecl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public GLBType clone()
        throws CloneNotSupportedException
    {
        GLBType node = (GLBType)super.clone();
        node.subtype_TypeDecl_values = null;
        node.getSootClassDecl_computed = false;
        node.getSootClassDecl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public GLBType copy()
    {
        try
        {
            GLBType node = clone();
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

    public GLBType fullCopy()
    {
        GLBType tree = copy();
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

    public HashSet implementedInterfaces()
    {
        HashSet ret = new HashSet();
        for(int i = 0; i < getNumTypeBound(); i++)
            ret.addAll(getTypeBound(i).type().implementedInterfaces());

        return ret;
    }

    public GLBType()
    {
        getSootClassDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 1);
        setChild(new List(), 2);
    }

    public GLBType(Modifiers p0, String p1, List p2, List p3)
    {
        getSootClassDecl_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public GLBType(Modifiers p0, Symbol p1, List p2, List p3)
    {
        getSootClassDecl_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    protected int numChildren()
    {
        return 3;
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

    public void setTypeBoundList(List list)
    {
        setChild(list, 2);
    }

    public int getNumTypeBound()
    {
        return getTypeBoundList().getNumChild();
    }

    public int getNumTypeBoundNoTransform()
    {
        return getTypeBoundListNoTransform().getNumChildNoTransform();
    }

    public Access getTypeBound(int i)
    {
        return (Access)getTypeBoundList().getChild(i);
    }

    public void addTypeBound(Access node)
    {
        List list = parent != null && state != null ? getTypeBoundList() : getTypeBoundListNoTransform();
        list.addChild(node);
    }

    public void addTypeBoundNoTransform(Access node)
    {
        List list = getTypeBoundListNoTransform();
        list.addChild(node);
    }

    public void setTypeBound(Access node, int i)
    {
        List list = getTypeBoundList();
        list.setChild(node, i);
    }

    public List getTypeBounds()
    {
        return getTypeBoundList();
    }

    public List getTypeBoundsNoTransform()
    {
        return getTypeBoundListNoTransform();
    }

    public List getTypeBoundList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getTypeBoundListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public String typeName()
    {
        ASTNode.State state = state();
        if(getNumTypeBound() == 0)
            return "<NOTYPE>";
        StringBuffer s = new StringBuffer();
        s.append(getTypeBound(0).type().typeName());
        for(int i = 1; i < getNumTypeBound(); i++)
            s.append((new StringBuilder()).append(" & ").append(getTypeBound(i).type().typeName()).toString());

        return s.toString();
    }

    public boolean supertypeLUBType(LUBType type)
    {
        ASTNode.State state = state();
        ArrayList bounds = new ArrayList(getNumTypeBound());
        for(int i = 0; i < getNumTypeBound(); i++)
            bounds.add(getTypeBound(i));

        return type == lookupLUBType(bounds);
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
        return type.supertypeGLBType(this);
    }

    public boolean supertypeGLBType(GLBType type)
    {
        ASTNode.State state = state();
        return this == type;
    }

    public SootClass getSootClassDecl()
    {
        if(getSootClassDecl_computed)
            return getSootClassDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSootClassDecl_value = getSootClassDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            getSootClassDecl_computed = true;
        return getSootClassDecl_value;
    }

    private SootClass getSootClassDecl_compute()
    {
        return typeObject().getSootClassDecl();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected Map subtype_TypeDecl_values;
    protected boolean getSootClassDecl_computed;
    protected SootClass getSootClassDecl_value;
}
