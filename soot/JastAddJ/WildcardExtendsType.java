// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardExtendsType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            AbstractWildcardType, WildcardExtends, ASTNode, List, 
//            Modifiers, BodyDecl, Access, WildcardType, 
//            TypeDecl, ClassDecl, InterfaceDecl, ParClassDecl, 
//            ParInterfaceDecl, RawClassDecl, RawInterfaceDecl, TypeVariable, 
//            ArrayDecl, Parameterization

public class WildcardExtendsType extends AbstractWildcardType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        subtype_TypeDecl_values = null;
        containedIn_TypeDecl_values = null;
        sameStructure_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public WildcardExtendsType clone()
        throws CloneNotSupportedException
    {
        WildcardExtendsType node = (WildcardExtendsType)super.clone();
        node.involvesTypeParameters_visited = -1;
        node.involvesTypeParameters_computed = false;
        node.involvesTypeParameters_initialized = false;
        node.usesTypeVariable_visited = -1;
        node.usesTypeVariable_computed = false;
        node.usesTypeVariable_initialized = false;
        node.subtype_TypeDecl_values = null;
        node.containedIn_TypeDecl_values = null;
        node.sameStructure_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public WildcardExtendsType copy()
    {
        try
        {
            WildcardExtendsType node = clone();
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

    public WildcardExtendsType fullCopy()
    {
        WildcardExtendsType tree = copy();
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

    public Access substitute(Parameterization parTypeDecl)
    {
        if(!usesTypeVariable())
            return super.substitute(parTypeDecl);
        else
            return new WildcardExtends(getAccess().type().substitute(parTypeDecl));
    }

    public WildcardExtendsType()
    {
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 1);
    }

    public WildcardExtendsType(Modifiers p0, String p1, List p2, Access p3)
    {
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public WildcardExtendsType(Modifiers p0, Symbol p1, List p2, Access p3)
    {
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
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

    public void setAccess(Access node)
    {
        setChild(node, 2);
    }

    public Access getAccess()
    {
        return (Access)getChild(2);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(2);
    }

    public boolean involvesTypeParameters()
    {
        if(involvesTypeParameters_computed)
            return involvesTypeParameters_value;
        ASTNode.State state = state();
        if(!involvesTypeParameters_initialized)
        {
            involvesTypeParameters_initialized = true;
            involvesTypeParameters_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                involvesTypeParameters_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_involvesTypeParameters_value = involvesTypeParameters_compute();
                if(new_involvesTypeParameters_value != involvesTypeParameters_value)
                    state.CHANGE = true;
                involvesTypeParameters_value = new_involvesTypeParameters_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                involvesTypeParameters_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                involvesTypeParameters_compute();
                state.RESET_CYCLE = false;
                involvesTypeParameters_computed = false;
                involvesTypeParameters_initialized = false;
            }
            state.IN_CIRCLE = false;
            return involvesTypeParameters_value;
        }
        if(involvesTypeParameters_visited != state.CIRCLE_INDEX)
        {
            involvesTypeParameters_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                involvesTypeParameters_computed = false;
                involvesTypeParameters_initialized = false;
                involvesTypeParameters_visited = -1;
                return involvesTypeParameters_value;
            }
            boolean new_involvesTypeParameters_value = involvesTypeParameters_compute();
            if(new_involvesTypeParameters_value != involvesTypeParameters_value)
                state.CHANGE = true;
            involvesTypeParameters_value = new_involvesTypeParameters_value;
            return involvesTypeParameters_value;
        } else
        {
            return involvesTypeParameters_value;
        }
    }

    private boolean involvesTypeParameters_compute()
    {
        return extendsType().involvesTypeParameters();
    }

    public boolean sameSignature(Access a)
    {
        ASTNode.State state = state();
        if(a instanceof WildcardExtends)
            return getAccess().type().sameSignature(((WildcardExtends)a).getAccess());
        else
            return super.sameSignature(a);
    }

    public boolean usesTypeVariable()
    {
        if(usesTypeVariable_computed)
            return usesTypeVariable_value;
        ASTNode.State state = state();
        if(!usesTypeVariable_initialized)
        {
            usesTypeVariable_initialized = true;
            usesTypeVariable_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                usesTypeVariable_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_usesTypeVariable_value = usesTypeVariable_compute();
                if(new_usesTypeVariable_value != usesTypeVariable_value)
                    state.CHANGE = true;
                usesTypeVariable_value = new_usesTypeVariable_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                usesTypeVariable_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                usesTypeVariable_compute();
                state.RESET_CYCLE = false;
                usesTypeVariable_computed = false;
                usesTypeVariable_initialized = false;
            }
            state.IN_CIRCLE = false;
            return usesTypeVariable_value;
        }
        if(usesTypeVariable_visited != state.CIRCLE_INDEX)
        {
            usesTypeVariable_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                usesTypeVariable_computed = false;
                usesTypeVariable_initialized = false;
                usesTypeVariable_visited = -1;
                return usesTypeVariable_value;
            }
            boolean new_usesTypeVariable_value = usesTypeVariable_compute();
            if(new_usesTypeVariable_value != usesTypeVariable_value)
                state.CHANGE = true;
            usesTypeVariable_value = new_usesTypeVariable_value;
            return usesTypeVariable_value;
        } else
        {
            return usesTypeVariable_value;
        }
    }

    private boolean usesTypeVariable_compute()
    {
        return getAccess().type().usesTypeVariable();
    }

    public TypeDecl extendsType()
    {
        ASTNode.State state = state();
        return getAccess().type();
    }

    public boolean supertypeWildcard(WildcardType type)
    {
        ASTNode.State state = state();
        return typeObject().subtype(this);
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
        return type.supertypeWildcardExtends(this);
    }

    public boolean supertypeWildcardExtends(WildcardExtendsType type)
    {
        ASTNode.State state = state();
        return type.extendsType().subtype(extendsType());
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeParClassDecl(ParClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeParInterfaceDecl(ParInterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeRawClassDecl(RawClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeRawInterfaceDecl(RawInterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeTypeVariable(TypeVariable type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(extendsType());
    }

    public boolean containedIn(TypeDecl type)
    {
        Object _parameters = type;
        if(containedIn_TypeDecl_values == null)
            containedIn_TypeDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(containedIn_TypeDecl_values.containsKey(_parameters))
        {
            Object _o = containedIn_TypeDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            containedIn_TypeDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_containedIn_TypeDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_containedIn_TypeDecl_value = containedIn_compute(type);
                if(new_containedIn_TypeDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_containedIn_TypeDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                containedIn_TypeDecl_values.put(_parameters, Boolean.valueOf(new_containedIn_TypeDecl_value));
            } else
            {
                containedIn_TypeDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                containedIn_compute(type);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_containedIn_TypeDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_containedIn_TypeDecl_value = containedIn_compute(type);
            if(state.RESET_CYCLE)
                containedIn_TypeDecl_values.remove(_parameters);
            else
            if(new_containedIn_TypeDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_containedIn_TypeDecl_value);
            }
            return new_containedIn_TypeDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean containedIn_compute(TypeDecl type)
    {
        if(type == this || (type instanceof WildcardType))
            return true;
        if(type instanceof WildcardExtendsType)
            return extendsType().subtype(((WildcardExtendsType)type).extendsType());
        else
            return false;
    }

    public boolean sameStructure(TypeDecl t)
    {
        Object _parameters = t;
        if(sameStructure_TypeDecl_values == null)
            sameStructure_TypeDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(sameStructure_TypeDecl_values.containsKey(_parameters))
        {
            Object _o = sameStructure_TypeDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            sameStructure_TypeDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_sameStructure_TypeDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_sameStructure_TypeDecl_value = sameStructure_compute(t);
                if(new_sameStructure_TypeDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_sameStructure_TypeDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                sameStructure_TypeDecl_values.put(_parameters, Boolean.valueOf(new_sameStructure_TypeDecl_value));
            } else
            {
                sameStructure_TypeDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                sameStructure_compute(t);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_sameStructure_TypeDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_sameStructure_TypeDecl_value = sameStructure_compute(t);
            if(state.RESET_CYCLE)
                sameStructure_TypeDecl_values.remove(_parameters);
            else
            if(new_sameStructure_TypeDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_sameStructure_TypeDecl_value);
            }
            return new_sameStructure_TypeDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean sameStructure_compute(TypeDecl t)
    {
        return super.sameStructure(t) || (t instanceof WildcardExtendsType) && ((WildcardExtendsType)t).extendsType().sameStructure(extendsType());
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

    public volatile AbstractWildcardType clone()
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

    protected int involvesTypeParameters_visited;
    protected boolean involvesTypeParameters_computed;
    protected boolean involvesTypeParameters_initialized;
    protected boolean involvesTypeParameters_value;
    protected int usesTypeVariable_visited;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_initialized;
    protected boolean usesTypeVariable_value;
    protected Map subtype_TypeDecl_values;
    protected Map containedIn_TypeDecl_values;
    protected Map sameStructure_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
}
