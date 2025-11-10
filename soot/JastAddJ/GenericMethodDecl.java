// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericMethodDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            MethodDecl, RawMethodDecl, ParMethodDecl, List, 
//            TypeDecl, Opt, ASTNode, Modifiers, 
//            Access, ParameterDeclaration, Block, TypeVariable, 
//            SimpleSet, NameType, Parameterization, BodyDecl, 
//            MemberDecl

public class GenericMethodDecl extends MethodDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        rawMethodDecl_computed = false;
        rawMethodDecl_value = null;
        lookupParMethodDecl_java_util_List_values = null;
        lookupParMethodDecl_java_util_List_list = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public GenericMethodDecl clone()
        throws CloneNotSupportedException
    {
        GenericMethodDecl node = (GenericMethodDecl)super.clone();
        node.rawMethodDecl_computed = false;
        node.rawMethodDecl_value = null;
        node.lookupParMethodDecl_java_util_List_values = null;
        node.lookupParMethodDecl_java_util_List_list = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public GenericMethodDecl copy()
    {
        try
        {
            GenericMethodDecl node = clone();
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

    public GenericMethodDecl fullCopy()
    {
        GenericMethodDecl tree = copy();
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

    public ParMethodDecl newParMethodDecl(List typeArguments)
    {
        ParMethodDecl methodDecl = ((ParMethodDecl) (typeArguments.isEmpty() ? ((ParMethodDecl) (new RawMethodDecl())) : new ParMethodDecl()));
        methodDecl.setGenericMethodDecl(this);
        soot.JastAddJ.List list = new soot.JastAddJ.List();
        if(typeArguments.isEmpty())
        {
            GenericMethodDecl original = original();
            for(int i = 0; i < original.getNumTypeParameter(); i++)
                list.add(original.getTypeParameter(i).erasure().createBoundAccess());

        } else
        {
            for(Iterator iter = typeArguments.iterator(); iter.hasNext(); list.add(((TypeDecl)iter.next()).createBoundAccess()));
        }
        methodDecl.setTypeArgumentList(list);
        methodDecl.setModifiers(getModifiers().fullCopy());
        methodDecl.setTypeAccess(getTypeAccess().type().substituteReturnType(methodDecl));
        methodDecl.setID(getID());
        methodDecl.setParameterList(getParameterList().substitute(methodDecl));
        methodDecl.setExceptionList(getExceptionList().substitute(methodDecl));
        return methodDecl;
    }

    private void ppTypeParameters(StringBuffer s)
    {
        s.append(" <");
        for(int i = 0; i < getNumTypeParameter(); i++)
        {
            if(i != 0)
                s.append(", ");
            original().getTypeParameter(i).toString(s);
        }

        s.append("> ");
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        ppTypeParameters(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(getID()).toString());
        s.append("(");
        if(getNumParameter() > 0)
        {
            getParameter(0).toString(s);
            for(int i = 1; i < getNumParameter(); i++)
            {
                s.append(", ");
                getParameter(i).toString(s);
            }

        }
        s.append(")");
        if(getNumException() > 0)
        {
            s.append(" throws ");
            getException(0).toString(s);
            for(int i = 1; i < getNumException(); i++)
            {
                s.append(", ");
                getException(i).toString(s);
            }

        }
        if(hasBlock())
        {
            s.append(" ");
            getBlock().toString(s);
        } else
        {
            s.append(";\n");
        }
    }

    public BodyDecl substitutedBodyDecl(Parameterization parTypeDecl)
    {
        GenericMethodDecl m = new GenericMethodDecl(getModifiers().fullCopy(), getTypeAccess().type().substituteReturnType(parTypeDecl), getID(), getParameterList().substitute(parTypeDecl), getExceptionList().substitute(parTypeDecl), new Opt(), getTypeParameterList().fullCopy());
        m.original = this;
        return m;
    }

    public GenericMethodDecl()
    {
        rawMethodDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[6];
        setChild(new soot.JastAddJ.List(), 2);
        setChild(new soot.JastAddJ.List(), 3);
        setChild(new Opt(), 4);
        setChild(new soot.JastAddJ.List(), 5);
    }

    public GenericMethodDecl(Modifiers p0, Access p1, String p2, soot.JastAddJ.List p3, soot.JastAddJ.List p4, Opt p5, soot.JastAddJ.List p6)
    {
        rawMethodDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
        setChild(p6, 5);
    }

    public GenericMethodDecl(Modifiers p0, Access p1, Symbol p2, soot.JastAddJ.List p3, soot.JastAddJ.List p4, Opt p5, soot.JastAddJ.List p6)
    {
        rawMethodDecl_computed = false;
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

    public void setParameterList(soot.JastAddJ.List list)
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
        soot.JastAddJ.List list = parent != null && state != null ? getParameterList() : getParameterListNoTransform();
        list.addChild(node);
    }

    public void addParameterNoTransform(ParameterDeclaration node)
    {
        soot.JastAddJ.List list = getParameterListNoTransform();
        list.addChild(node);
    }

    public void setParameter(ParameterDeclaration node, int i)
    {
        soot.JastAddJ.List list = getParameterList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getParameters()
    {
        return getParameterList();
    }

    public soot.JastAddJ.List getParametersNoTransform()
    {
        return getParameterListNoTransform();
    }

    public soot.JastAddJ.List getParameterList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(2);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getParameterListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(2);
    }

    public void setExceptionList(soot.JastAddJ.List list)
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
        soot.JastAddJ.List list = parent != null && state != null ? getExceptionList() : getExceptionListNoTransform();
        list.addChild(node);
    }

    public void addExceptionNoTransform(Access node)
    {
        soot.JastAddJ.List list = getExceptionListNoTransform();
        list.addChild(node);
    }

    public void setException(Access node, int i)
    {
        soot.JastAddJ.List list = getExceptionList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getExceptions()
    {
        return getExceptionList();
    }

    public soot.JastAddJ.List getExceptionsNoTransform()
    {
        return getExceptionListNoTransform();
    }

    public soot.JastAddJ.List getExceptionList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(3);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getExceptionListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(3);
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

    public void setTypeParameterList(soot.JastAddJ.List list)
    {
        setChild(list, 5);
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
        soot.JastAddJ.List list = parent != null && state != null ? getTypeParameterList() : getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void addTypeParameterNoTransform(TypeVariable node)
    {
        soot.JastAddJ.List list = getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void setTypeParameter(TypeVariable node, int i)
    {
        soot.JastAddJ.List list = getTypeParameterList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getTypeParameters()
    {
        return getTypeParameterList();
    }

    public soot.JastAddJ.List getTypeParametersNoTransform()
    {
        return getTypeParameterListNoTransform();
    }

    public soot.JastAddJ.List getTypeParameterList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(5);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getTypeParameterListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(5);
    }

    public MethodDecl rawMethodDecl()
    {
        if(rawMethodDecl_computed)
        {
            return rawMethodDecl_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            rawMethodDecl_value = rawMethodDecl_compute();
            rawMethodDecl_computed = true;
            return rawMethodDecl_value;
        }
    }

    private MethodDecl rawMethodDecl_compute()
    {
        return lookupParMethodDecl(new ArrayList());
    }

    public MethodDecl lookupParMethodDecl(List typeArguments)
    {
        Object _parameters = typeArguments;
        if(lookupParMethodDecl_java_util_List_values == null)
            lookupParMethodDecl_java_util_List_values = new HashMap(4);
        if(lookupParMethodDecl_java_util_List_values.containsKey(_parameters))
            return (MethodDecl)lookupParMethodDecl_java_util_List_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        MethodDecl lookupParMethodDecl_java_util_List_value = lookupParMethodDecl_compute(typeArguments);
        if(lookupParMethodDecl_java_util_List_list == null)
        {
            lookupParMethodDecl_java_util_List_list = new soot.JastAddJ.List();
            lookupParMethodDecl_java_util_List_list.is$Final = true;
            lookupParMethodDecl_java_util_List_list.setParent(this);
        }
        lookupParMethodDecl_java_util_List_list.add(lookupParMethodDecl_java_util_List_value);
        if(lookupParMethodDecl_java_util_List_value != null)
            lookupParMethodDecl_java_util_List_value.is$Final = true;
        lookupParMethodDecl_java_util_List_values.put(_parameters, lookupParMethodDecl_java_util_List_value);
        return lookupParMethodDecl_java_util_List_value;
    }

    private MethodDecl lookupParMethodDecl_compute(List typeArguments)
    {
        return newParMethodDecl(typeArguments);
    }

    public SimpleSet localLookupType(String name)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumTypeParameter(); i++)
            if(original().getTypeParameter(i).name().equals(name))
                return SimpleSet.emptySet.add(original().getTypeParameter(i));

        return SimpleSet.emptySet;
    }

    public GenericMethodDecl original()
    {
        ASTNode.State state = state();
        return original == null ? this : original;
    }

    public SimpleSet lookupType(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        return lookupType_String_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return super.Define_NameType_nameType(caller, child);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return localLookupType(name).isEmpty() ? lookupType(name) : localLookupType(name);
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

    public GenericMethodDecl original;
    protected boolean rawMethodDecl_computed;
    protected MethodDecl rawMethodDecl_value;
    protected Map lookupParMethodDecl_java_util_List_values;
    protected soot.JastAddJ.List lookupParMethodDecl_java_util_List_list;
}
