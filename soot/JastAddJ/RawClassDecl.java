// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RawClassDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ParClassDecl, Opt, List, ASTNode, 
//            Modifiers, Access, BodyDecl, TypeAccess, 
//            GenericClassDecl, TypeDecl, ClassDecl, InterfaceDecl, 
//            Parameterization, ReferenceType

public class RawClassDecl extends ParClassDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        getArgumentList_computed = false;
        getArgumentList_value = null;
        subtype_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public RawClassDecl clone()
        throws CloneNotSupportedException
    {
        RawClassDecl node = (RawClassDecl)super.clone();
        node.getArgumentList_computed = false;
        node.getArgumentList_value = null;
        node.subtype_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public RawClassDecl copy()
    {
        try
        {
            RawClassDecl node = clone();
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

    public RawClassDecl fullCopy()
    {
        RawClassDecl tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 2: // '\002'
                    tree.children[i] = new Opt();
                    break;

                case 3: // '\003'
                case 4: // '\004'
                case 5: // '\005'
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

    public Access substitute(Parameterization parTypeDecl)
    {
        return createBoundAccess();
    }

    public Access substituteReturnType(Parameterization parTypeDecl)
    {
        return createBoundAccess();
    }

    public Access substituteParameterType(Parameterization parTypeDecl)
    {
        return createBoundAccess();
    }

    public RawClassDecl()
    {
        getArgumentList_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[5];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
        setChild(new List(), 3);
        setChild(new List(), 4);
    }

    public RawClassDecl(Modifiers p0, String p1)
    {
        getArgumentList_computed = false;
        setChild(p0, 0);
        setID(p1);
    }

    public RawClassDecl(Modifiers p0, Symbol p1)
    {
        getArgumentList_computed = false;
        setChild(p0, 0);
        setID(p1);
    }

    protected int numChildren()
    {
        return 1;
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

    public Opt getSuperClassAccessOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    protected int getSuperClassAccessOptChildPosition()
    {
        return 1;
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

    public List getImplementsListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    protected int getImplementsListChildPosition()
    {
        return 2;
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

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    protected int getBodyDeclListChildPosition()
    {
        return 3;
    }

    public void setArgumentList(List list)
    {
        setChild(list, 4);
    }

    public int getNumArgument()
    {
        return getArgumentList().getNumChild();
    }

    public int getNumArgumentNoTransform()
    {
        return getArgumentListNoTransform().getNumChildNoTransform();
    }

    public Access getArgument(int i)
    {
        return (Access)getArgumentList().getChild(i);
    }

    public void addArgument(Access node)
    {
        List list = parent != null && state != null ? getArgumentList() : getArgumentListNoTransform();
        list.addChild(node);
    }

    public void addArgumentNoTransform(Access node)
    {
        List list = getArgumentListNoTransform();
        list.addChild(node);
    }

    public void setArgument(Access node, int i)
    {
        List list = getArgumentList();
        list.setChild(node, i);
    }

    public List getArguments()
    {
        return getArgumentList();
    }

    public List getArgumentsNoTransform()
    {
        return getArgumentListNoTransform();
    }

    public List getArgumentListNoTransform()
    {
        return (List)getChildNoTransform(4);
    }

    protected int getArgumentListChildPosition()
    {
        return 4;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        return original();
    }

    public boolean isRawType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean sameSignature(Access a)
    {
        ASTNode.State state = state();
        return (a instanceof TypeAccess) && a.type() == this;
    }

    public List getArgumentList()
    {
        if(getArgumentList_computed)
        {
            return (List)getChild(getArgumentListChildPosition());
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            getArgumentList_value = getArgumentList_compute();
            setArgumentList(getArgumentList_value);
            getArgumentList_computed = true;
            return (List)getChild(getArgumentListChildPosition());
        }
    }

    private List getArgumentList_compute()
    {
        return ((GenericClassDecl)genericDecl()).createArgumentList(new ArrayList());
    }

    public String nameWithArgs()
    {
        ASTNode.State state = state();
        return name();
    }

    public boolean supertypeGenericClassDecl(GenericClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(genericDecl().original());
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
        return type.supertypeRawClassDecl(this);
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(genericDecl().original());
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(genericDecl().original());
    }

    public boolean supertypeParClassDecl(ParClassDecl type)
    {
        ASTNode.State state = state();
        return type.genericDecl().original().subtype(genericDecl().original());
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

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ParClassDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile ParClassDecl copy()
    {
        return copy();
    }

    public volatile ParClassDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean getArgumentList_computed;
    protected List getArgumentList_value;
    protected Map subtype_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
}
