// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LUBType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.SootClass;

// Referenced classes of package soot.JastAddJ:
//            ReferenceType, TypeDecl, TypeVariable, ParTypeDecl, 
//            GenericTypeDecl, WildcardExtendsType, WildcardSuperType, ClassDecl, 
//            InterfaceDecl, ASTNode, List, Modifiers, 
//            BodyDecl, Access, GLBTypeFactory, GLBType

public class LUBType extends ReferenceType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        lub_computed = false;
        lub_value = null;
        subtype_TypeDecl_values = null;
        getSootClassDecl_computed = false;
        getSootClassDecl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public LUBType clone()
        throws CloneNotSupportedException
    {
        LUBType node = (LUBType)super.clone();
        node.lub_computed = false;
        node.lub_value = null;
        node.subtype_TypeDecl_values = null;
        node.getSootClassDecl_computed = false;
        node.getSootClassDecl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public LUBType copy()
    {
        try
        {
            LUBType node = clone();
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

    public LUBType fullCopy()
    {
        LUBType tree = copy();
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

    public static HashSet EC(ArrayList list)
    {
        HashSet result = new HashSet();
        boolean first = true;
        for(Iterator iter = list.iterator(); iter.hasNext();)
        {
            TypeDecl U = (TypeDecl)iter.next();
            HashSet EST = EST(U);
            if(first)
            {
                result.addAll(EST);
                first = false;
            } else
            {
                result.retainAll(EST);
            }
        }

        return result;
    }

    public static HashSet MEC(ArrayList list)
    {
        HashSet EC = EC(list);
        if(EC.size() == 1)
            return EC;
        HashSet MEC = new HashSet();
        Iterator iter = EC.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl V = (TypeDecl)iter.next();
            boolean keep = true;
            Iterator i2 = EC.iterator();
            do
            {
                if(!i2.hasNext())
                    break;
                TypeDecl W = (TypeDecl)i2.next();
                if(!(V instanceof TypeVariable) && V != W && W.instanceOf(V))
                    keep = false;
            } while(true);
            if(keep)
                MEC.add(V);
        } while(true);
        return MEC;
    }

    public static HashSet Inv(TypeDecl G, ArrayList Us)
    {
        HashSet result = new HashSet();
        for(Iterator iter = Us.iterator(); iter.hasNext();)
        {
            TypeDecl U = (TypeDecl)iter.next();
            Iterator i2 = ST(U).iterator();
            while(i2.hasNext()) 
            {
                TypeDecl V = (TypeDecl)i2.next();
                if((V instanceof ParTypeDecl) && !V.isRawType() && ((ParTypeDecl)V).genericDecl() == G)
                    result.add(V);
            }
        }

        return result;
    }

    public TypeDecl lci(HashSet set, TypeDecl G)
    {
        ArrayList list = new ArrayList();
        boolean first = true;
        for(Iterator iter = set.iterator(); iter.hasNext();)
        {
            ParTypeDecl decl = (ParTypeDecl)iter.next();
            if(first)
            {
                first = false;
                int i = 0;
                while(i < decl.getNumArgument()) 
                {
                    list.add(decl.getArgument(i).type());
                    i++;
                }
            } else
            {
                int i = 0;
                while(i < decl.getNumArgument()) 
                {
                    list.set(i, lcta((TypeDecl)list.get(i), decl.getArgument(i).type()));
                    i++;
                }
            }
        }

        return ((GenericTypeDecl)G).lookupParTypeDecl(list);
    }

    public TypeDecl lcta(TypeDecl X, TypeDecl Y)
    {
        if(!X.isWildcard() && !Y.isWildcard())
        {
            TypeDecl U = X;
            TypeDecl V = Y;
            return U != V ? lub(U, V).asWildcardExtends() : U;
        }
        if(!X.isWildcard() && (Y instanceof WildcardExtendsType))
        {
            TypeDecl U = X;
            TypeDecl V = ((WildcardExtendsType)Y).getAccess().type();
            return lub(U, V).asWildcardExtends();
        }
        if(!X.isWildcard() && (Y instanceof WildcardSuperType))
        {
            TypeDecl U = X;
            TypeDecl V = ((WildcardSuperType)Y).getAccess().type();
            ArrayList bounds = new ArrayList();
            bounds.add(U);
            bounds.add(V);
            return GLBTypeFactory.glb(bounds).asWildcardSuper();
        }
        if((X instanceof WildcardExtendsType) && (Y instanceof WildcardExtendsType))
        {
            TypeDecl U = ((WildcardExtendsType)X).getAccess().type();
            TypeDecl V = ((WildcardExtendsType)Y).getAccess().type();
            return lub(U, V).asWildcardExtends();
        }
        if((X instanceof WildcardExtendsType) && (Y instanceof WildcardSuperType))
        {
            TypeDecl U = ((WildcardExtendsType)X).getAccess().type();
            TypeDecl V = ((WildcardSuperType)Y).getAccess().type();
            return U != V ? U.typeWildcard() : U;
        }
        if((X instanceof WildcardSuperType) && (Y instanceof WildcardSuperType))
        {
            TypeDecl U = ((WildcardSuperType)X).getAccess().type();
            TypeDecl V = ((WildcardSuperType)Y).getAccess().type();
            ArrayList bounds = new ArrayList();
            bounds.add(U);
            bounds.add(V);
            return GLBTypeFactory.glb(bounds).asWildcardSuper();
        } else
        {
            throw new Error((new StringBuilder()).append("lcta not defined for (").append(X.getClass().getName()).append(", ").append(Y.getClass().getName()).toString());
        }
    }

    public TypeDecl lub(TypeDecl X, TypeDecl Y)
    {
        ArrayList list = new ArrayList(2);
        list.add(X);
        list.add(Y);
        return lub(list);
    }

    public TypeDecl lub(ArrayList list)
    {
        return lookupLUBType(list);
    }

    public static HashSet EST(TypeDecl t)
    {
        HashSet result = new HashSet();
        for(Iterator iter = ST(t).iterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl instanceof TypeVariable)
                result.add(typeDecl);
            else
                result.add(typeDecl.erasure());
        }

        return result;
    }

    public static HashSet ST(TypeDecl t)
    {
        HashSet result = new HashSet();
        addSupertypes(result, t);
        return result;
    }

    public static void addSupertypes(HashSet set, TypeDecl t)
    {
        set.add(t);
        if(t instanceof ClassDecl)
        {
            ClassDecl type = (ClassDecl)t;
            if(type.hasSuperclass())
                addSupertypes(set, ((TypeDecl) (type.superclass())));
            for(int i = 0; i < type.getNumImplements(); i++)
                addSupertypes(set, type.getImplements(i).type());

        } else
        if(t instanceof InterfaceDecl)
        {
            InterfaceDecl type = (InterfaceDecl)t;
            for(int i = 0; i < type.getNumSuperInterfaceId(); i++)
                addSupertypes(set, type.getSuperInterfaceId(i).type());

            if(type.getNumSuperInterfaceId() == 0)
                set.add(type.typeObject());
        } else
        if(t instanceof TypeVariable)
        {
            TypeVariable type = (TypeVariable)t;
            for(int i = 0; i < type.getNumTypeBound(); i++)
                addSupertypes(set, type.getTypeBound(i).type());

            if(type.getNumTypeBound() == 0)
                set.add(type.typeObject());
        } else
        if(t instanceof LUBType)
        {
            LUBType type = (LUBType)t;
            for(int i = 0; i < type.getNumTypeBound(); i++)
                addSupertypes(set, type.getTypeBound(i).type());

            if(type.getNumTypeBound() == 0)
                set.add(type.typeObject());
        } else
        {
            throw new Error((new StringBuilder()).append("Operation not supported for ").append(t.fullName()).append(", ").append(t.getClass().getName()).toString());
        }
    }

    public HashSet implementedInterfaces()
    {
        HashSet ret = new HashSet();
        for(int i = 0; i < getNumTypeBound(); i++)
            ret.addAll(getTypeBound(i).type().implementedInterfaces());

        return ret;
    }

    public LUBType()
    {
        lub_computed = false;
        getSootClassDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 1);
        setChild(new List(), 2);
    }

    public LUBType(Modifiers p0, String p1, List p2, List p3)
    {
        lub_computed = false;
        getSootClassDecl_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public LUBType(Modifiers p0, Symbol p1, List p2, List p3)
    {
        lub_computed = false;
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

    public TypeDecl lub()
    {
        if(lub_computed)
            return lub_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        lub_value = lub_compute();
        if(isFinal && num == state().boundariesCrossed)
            lub_computed = true;
        return lub_value;
    }

    private TypeDecl lub_compute()
    {
        ArrayList list = new ArrayList();
        for(int i = 0; i < getNumTypeBound(); i++)
            list.add(getTypeBound(i).type());

        ArrayList bounds = new ArrayList();
        TypeDecl C;
        for(Iterator iter = MEC(list).iterator(); iter.hasNext(); bounds.add(C))
        {
            TypeDecl W = (TypeDecl)iter.next();
            C = (W instanceof GenericTypeDecl) ? lci(Inv(W, list), W) : W;
        }

        if(bounds.size() == 1)
            return (TypeDecl)bounds.iterator().next();
        else
            return lookupLUBType(bounds);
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
        return type.supertypeLUBType(this);
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(lub());
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(lub());
    }

    public boolean supertypeGLBType(GLBType type)
    {
        ASTNode.State state = state();
        ArrayList bounds = new ArrayList(getNumTypeBound());
        for(int i = 0; i < getNumTypeBound(); i++)
            bounds.add(getTypeBound(i));

        return type == lookupGLBType(bounds);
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

    protected boolean lub_computed;
    protected TypeDecl lub_value;
    protected Map subtype_TypeDecl_values;
    protected boolean getSootClassDecl_computed;
    protected SootClass getSootClassDecl_value;
}
