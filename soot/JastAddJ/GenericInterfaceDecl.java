// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericInterfaceDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            InterfaceDecl, GenericInterfaceDeclSubstituted, List, GenericTypeDecl, 
//            TypeDecl, ASTNode, Modifiers, Access, 
//            BodyDecl, TypeVariable, RawInterfaceDecl, ParInterfaceDecl, 
//            ParTypeAccess, SimpleSet, ParClassDecl, Signatures, 
//            Parameterization, ReferenceType

public class GenericInterfaceDecl extends InterfaceDecl
    implements Cloneable, GenericTypeDecl
{

    public void flushCache()
    {
        super.flushCache();
        rawType_computed = false;
        rawType_value = null;
        lookupParTypeDecl_ArrayList_values = null;
        lookupParTypeDecl_ArrayList_list = null;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        subtype_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
        lookupParTypeDecl_ParTypeAccess_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public GenericInterfaceDecl clone()
        throws CloneNotSupportedException
    {
        GenericInterfaceDecl node = (GenericInterfaceDecl)super.clone();
        node.rawType_computed = false;
        node.rawType_value = null;
        node.lookupParTypeDecl_ArrayList_values = null;
        node.lookupParTypeDecl_ArrayList_list = null;
        node.usesTypeVariable_visited = -1;
        node.usesTypeVariable_computed = false;
        node.usesTypeVariable_initialized = false;
        node.subtype_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.lookupParTypeDecl_ParTypeAccess_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public GenericInterfaceDecl copy()
    {
        try
        {
            GenericInterfaceDecl node = clone();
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

    public GenericInterfaceDecl fullCopy()
    {
        GenericInterfaceDecl tree = copy();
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
        if(instanceOf(typeThrowable()))
            error((new StringBuilder()).append(" generic interface ").append(typeName()).append(" may not directly or indirectly inherit java.lang.Throwable").toString());
    }

    public InterfaceDecl substitutedInterfaceDecl(Parameterization parTypeDecl)
    {
        GenericInterfaceDecl c = new GenericInterfaceDeclSubstituted(getModifiers().fullCopy(), getID(), getSuperInterfaceIdList().substitute(parTypeDecl), new List(), this);
        return c;
    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        s.append((new StringBuilder()).append("interface ").append(getID()).toString());
        s.append('<');
        if(getNumTypeParameter() > 0)
        {
            getTypeParameter(0).toString(s);
            for(int i = 1; i < getNumTypeParameter(); i++)
            {
                s.append(", ");
                getTypeParameter(i).toString(s);
            }

        }
        s.append('>');
        if(getNumSuperInterfaceId() > 0)
        {
            s.append(" extends ");
            getSuperInterfaceId(0).toString(s);
            for(int i = 1; i < getNumSuperInterfaceId(); i++)
            {
                s.append(", ");
                getSuperInterfaceId(i).toString(s);
            }

        }
        ppBodyDecls(s);
    }

    public TypeDecl makeGeneric(Signatures.ClassSignature s)
    {
        return this;
    }

    public SimpleSet addTypeVariables(SimpleSet c, String name)
    {
        GenericTypeDecl original = (GenericTypeDecl)original();
        for(int i = 0; i < original.getNumTypeParameter(); i++)
        {
            TypeVariable p = original.getTypeParameter(i);
            if(p.name().equals(name))
                c = c.add(p);
        }

        return c;
    }

    public List createArgumentList(ArrayList params)
    {
        GenericTypeDecl original = (GenericTypeDecl)original();
        List list = new List();
        if(params.isEmpty())
        {
            for(int i = 0; i < original.getNumTypeParameter(); i++)
                list.add(original.getTypeParameter(i).erasure().createBoundAccess());

        } else
        {
            for(Iterator iter = params.iterator(); iter.hasNext(); list.add(((TypeDecl)iter.next()).createBoundAccess()));
        }
        return list;
    }

    public GenericInterfaceDecl()
    {
        rawType_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 1);
        setChild(new List(), 2);
        setChild(new List(), 3);
    }

    public GenericInterfaceDecl(Modifiers p0, String p1, List p2, List p3, List p4)
    {
        rawType_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
    }

    public GenericInterfaceDecl(Modifiers p0, Symbol p1, List p2, List p3, List p4)
    {
        rawType_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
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

    public void setSuperInterfaceIdList(List list)
    {
        setChild(list, 1);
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

    public List getSuperInterfaceIdList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getSuperInterfaceIdListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setBodyDeclList(List list)
    {
        setChild(list, 2);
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
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setTypeParameterList(List list)
    {
        setChild(list, 3);
    }

    public int getNumTypeParameter()
    {
        return getTypeParameterList().getNumChild();
    }

    public int getNumTypeParameterNoTransform()
    {
        return getTypeParameterListNoTransform().getNumChildNoTransform();
    }

    public TypeVariable getTypeParameter(int i)
    {
        return (TypeVariable)getTypeParameterList().getChild(i);
    }

    public void addTypeParameter(TypeVariable node)
    {
        List list = parent != null && state != null ? getTypeParameterList() : getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void addTypeParameterNoTransform(TypeVariable node)
    {
        List list = getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void setTypeParameter(TypeVariable node, int i)
    {
        List list = getTypeParameterList();
        list.setChild(node, i);
    }

    public List getTypeParameters()
    {
        return getTypeParameterList();
    }

    public List getTypeParametersNoTransform()
    {
        return getTypeParameterListNoTransform();
    }

    public List getTypeParameterList()
    {
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getTypeParameterListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    public TypeDecl rawType()
    {
        if(rawType_computed)
            return rawType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        rawType_value = rawType_compute();
        if(isFinal && num == state().boundariesCrossed)
            rawType_computed = true;
        return rawType_value;
    }

    private TypeDecl rawType_compute()
    {
        return lookupParTypeDecl(new ArrayList());
    }

    public TypeDecl lookupParTypeDecl(ArrayList list)
    {
        Object _parameters = list;
        if(lookupParTypeDecl_ArrayList_values == null)
            lookupParTypeDecl_ArrayList_values = new HashMap(4);
        if(lookupParTypeDecl_ArrayList_values.containsKey(_parameters))
            return (TypeDecl)lookupParTypeDecl_ArrayList_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl lookupParTypeDecl_ArrayList_value = lookupParTypeDecl_compute(list);
        if(lookupParTypeDecl_ArrayList_list == null)
        {
            lookupParTypeDecl_ArrayList_list = new List();
            lookupParTypeDecl_ArrayList_list.is$Final = true;
            lookupParTypeDecl_ArrayList_list.setParent(this);
        }
        lookupParTypeDecl_ArrayList_list.add(lookupParTypeDecl_ArrayList_value);
        if(lookupParTypeDecl_ArrayList_value != null)
            lookupParTypeDecl_ArrayList_value.is$Final = true;
        lookupParTypeDecl_ArrayList_values.put(_parameters, lookupParTypeDecl_ArrayList_value);
        return lookupParTypeDecl_ArrayList_value;
    }

    private TypeDecl lookupParTypeDecl_compute(ArrayList list)
    {
        ParInterfaceDecl typeDecl = ((ParInterfaceDecl) (list.size() != 0 ? new ParInterfaceDecl() : ((ParInterfaceDecl) (new RawInterfaceDecl()))));
        typeDecl.setModifiers(getModifiers().fullCopy());
        typeDecl.setID(getID());
        if(!(typeDecl instanceof RawInterfaceDecl))
            typeDecl.setArgumentList(createArgumentList(list));
        return typeDecl;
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
        return true;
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
        return type.supertypeGenericInterfaceDecl(this);
    }

    public boolean supertypeParClassDecl(ParClassDecl type)
    {
        ASTNode.State state = state();
        return type.genericDecl().original().subtype(this);
    }

    public boolean supertypeParInterfaceDecl(ParInterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.genericDecl().original().subtype(this);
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

    public boolean isGenericType()
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl lookupParTypeDecl(ParTypeAccess p)
    {
        Object _parameters = p;
        if(lookupParTypeDecl_ParTypeAccess_values == null)
            lookupParTypeDecl_ParTypeAccess_values = new HashMap(4);
        if(lookupParTypeDecl_ParTypeAccess_values.containsKey(_parameters))
            return (TypeDecl)lookupParTypeDecl_ParTypeAccess_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl lookupParTypeDecl_ParTypeAccess_value = lookupParTypeDecl_compute(p);
        if(isFinal && num == state().boundariesCrossed)
            lookupParTypeDecl_ParTypeAccess_values.put(_parameters, lookupParTypeDecl_ParTypeAccess_value);
        return lookupParTypeDecl_ParTypeAccess_value;
    }

    private TypeDecl lookupParTypeDecl_compute(ParTypeAccess p)
    {
        ArrayList typeArguments = new ArrayList();
        for(int i = 0; i < p.getNumTypeArgument(); i++)
            typeArguments.add(p.getTypeArgument(i).type());

        return lookupParTypeDecl(typeArguments);
    }

    public TypeDecl typeThrowable()
    {
        ASTNode.State state = state();
        TypeDecl typeThrowable_value = getParent().Define_TypeDecl_typeThrowable(this, null);
        return typeThrowable_value;
    }

    public boolean Define_boolean_isNestedType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return super.Define_boolean_isNestedType(caller, child);
        }
    }

    public TypeDecl Define_TypeDecl_enclosingType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return this;
        } else
        {
            return super.Define_TypeDecl_enclosingType(caller, child);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            SimpleSet c = memberTypes(name);
            if(getBodyDecl(index).visibleTypeParameters())
                c = addTypeVariables(c, name);
            if(!c.isEmpty())
                return c;
            if(isClassDecl() && isStatic() && !isTopLevelType())
            {
                Iterator iter = lookupType(name).iterator();
                do
                {
                    if(!iter.hasNext())
                        break;
                    TypeDecl d = (TypeDecl)iter.next();
                    if(d.isStatic() || d.enclosingType() != null && instanceOf(d.enclosingType()))
                        c = c.add(d);
                } while(true);
            } else
            {
                c = lookupType(name);
            }
            if(!c.isEmpty())
                return c;
            else
                return topLevelType().lookupType(name);
        }
        if(caller == getTypeParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            SimpleSet c = memberTypes(name);
            c = addTypeVariables(c, name);
            if(!c.isEmpty())
                return c;
            if(isClassDecl() && isStatic() && !isTopLevelType())
            {
                Iterator iter = lookupType(name).iterator();
                do
                {
                    if(!iter.hasNext())
                        break;
                    TypeDecl d = (TypeDecl)iter.next();
                    if(d.isStatic() || d.enclosingType() != null && instanceOf(d.enclosingType()))
                        c = c.add(d);
                } while(true);
            } else
            {
                c = lookupType(name);
            }
            if(!c.isEmpty())
                return c;
            else
                return topLevelType().lookupType(name);
        }
        if(caller == getSuperInterfaceIdListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            SimpleSet c = addTypeVariables(SimpleSet.emptySet, name);
            return c.isEmpty() ? lookupType(name) : c;
        } else
        {
            return super.Define_SimpleSet_lookupType(caller, child, name);
        }
    }

    public TypeDecl Define_TypeDecl_genericDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return this;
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

    protected boolean rawType_computed;
    protected TypeDecl rawType_value;
    protected Map lookupParTypeDecl_ArrayList_values;
    protected List lookupParTypeDecl_ArrayList_list;
    protected int usesTypeVariable_visited;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_initialized;
    protected boolean usesTypeVariable_value;
    protected Map subtype_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
    protected Map lookupParTypeDecl_ParTypeAccess_values;
}
