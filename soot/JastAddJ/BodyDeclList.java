// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BodyDeclList.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            List, BodyDecl, MemberClassDecl, MemberInterfaceDecl, 
//            MethodDecl, MemberSubstitutor, FieldDeclaration, ClassDecl, 
//            InterfaceDecl, ConstructorDecl, ASTNode

public class BodyDeclList extends soot.JastAddJ.List
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values = null;
        localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list = null;
        localFieldCopy_FieldDeclaration_MemberSubstitutor_values = null;
        localFieldCopy_FieldDeclaration_MemberSubstitutor_list = null;
        localClassDeclCopy_ClassDecl_MemberSubstitutor_values = null;
        localClassDeclCopy_ClassDecl_MemberSubstitutor_list = null;
        localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values = null;
        localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list = null;
        constructorCopy_ConstructorDecl_MemberSubstitutor_values = null;
        constructorCopy_ConstructorDecl_MemberSubstitutor_list = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BodyDeclList clone()
        throws CloneNotSupportedException
    {
        BodyDeclList node = (BodyDeclList)super.clone();
        node.localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values = null;
        node.localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list = null;
        node.localFieldCopy_FieldDeclaration_MemberSubstitutor_values = null;
        node.localFieldCopy_FieldDeclaration_MemberSubstitutor_list = null;
        node.localClassDeclCopy_ClassDecl_MemberSubstitutor_values = null;
        node.localClassDeclCopy_ClassDecl_MemberSubstitutor_list = null;
        node.localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values = null;
        node.localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list = null;
        node.constructorCopy_ConstructorDecl_MemberSubstitutor_values = null;
        node.constructorCopy_ConstructorDecl_MemberSubstitutor_list = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BodyDeclList copy()
    {
        try
        {
            BodyDeclList node = clone();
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

    public BodyDeclList fullCopy()
    {
        BodyDeclList tree = copy();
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

    public BodyDeclList()
    {
        is$Final(true);
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public BodyDecl localMethodSignatureCopy(MethodDecl originalMethod, MemberSubstitutor m)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(originalMethod);
        _parameters.add(m);
        if(localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values == null)
            localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values = new HashMap(4);
        if(localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values.containsKey(_parameters))
            return (BodyDecl)localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        BodyDecl localMethodSignatureCopy_MethodDecl_MemberSubstitutor_value = localMethodSignatureCopy_compute(originalMethod, m);
        if(localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list == null)
        {
            localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list = new soot.JastAddJ.List();
            localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list.is$Final = true;
            localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list.setParent(this);
        }
        localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list.add(localMethodSignatureCopy_MethodDecl_MemberSubstitutor_value);
        if(localMethodSignatureCopy_MethodDecl_MemberSubstitutor_value != null)
            localMethodSignatureCopy_MethodDecl_MemberSubstitutor_value.is$Final = true;
        localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values.put(_parameters, localMethodSignatureCopy_MethodDecl_MemberSubstitutor_value);
        return localMethodSignatureCopy_MethodDecl_MemberSubstitutor_value;
    }

    private BodyDecl localMethodSignatureCopy_compute(MethodDecl originalMethod, MemberSubstitutor m)
    {
        return originalMethod.substitutedBodyDecl(m);
    }

    public BodyDecl localFieldCopy(FieldDeclaration originalDecl, MemberSubstitutor m)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(originalDecl);
        _parameters.add(m);
        if(localFieldCopy_FieldDeclaration_MemberSubstitutor_values == null)
            localFieldCopy_FieldDeclaration_MemberSubstitutor_values = new HashMap(4);
        if(localFieldCopy_FieldDeclaration_MemberSubstitutor_values.containsKey(_parameters))
            return (BodyDecl)localFieldCopy_FieldDeclaration_MemberSubstitutor_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        BodyDecl localFieldCopy_FieldDeclaration_MemberSubstitutor_value = localFieldCopy_compute(originalDecl, m);
        if(localFieldCopy_FieldDeclaration_MemberSubstitutor_list == null)
        {
            localFieldCopy_FieldDeclaration_MemberSubstitutor_list = new soot.JastAddJ.List();
            localFieldCopy_FieldDeclaration_MemberSubstitutor_list.is$Final = true;
            localFieldCopy_FieldDeclaration_MemberSubstitutor_list.setParent(this);
        }
        localFieldCopy_FieldDeclaration_MemberSubstitutor_list.add(localFieldCopy_FieldDeclaration_MemberSubstitutor_value);
        if(localFieldCopy_FieldDeclaration_MemberSubstitutor_value != null)
            localFieldCopy_FieldDeclaration_MemberSubstitutor_value.is$Final = true;
        localFieldCopy_FieldDeclaration_MemberSubstitutor_values.put(_parameters, localFieldCopy_FieldDeclaration_MemberSubstitutor_value);
        return localFieldCopy_FieldDeclaration_MemberSubstitutor_value;
    }

    private BodyDecl localFieldCopy_compute(FieldDeclaration originalDecl, MemberSubstitutor m)
    {
        return originalDecl.substitutedBodyDecl(m);
    }

    public MemberClassDecl localClassDeclCopy(ClassDecl originalDecl, MemberSubstitutor m)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(originalDecl);
        _parameters.add(m);
        if(localClassDeclCopy_ClassDecl_MemberSubstitutor_values == null)
            localClassDeclCopy_ClassDecl_MemberSubstitutor_values = new HashMap(4);
        if(localClassDeclCopy_ClassDecl_MemberSubstitutor_values.containsKey(_parameters))
            return (MemberClassDecl)localClassDeclCopy_ClassDecl_MemberSubstitutor_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        MemberClassDecl localClassDeclCopy_ClassDecl_MemberSubstitutor_value = localClassDeclCopy_compute(originalDecl, m);
        if(localClassDeclCopy_ClassDecl_MemberSubstitutor_list == null)
        {
            localClassDeclCopy_ClassDecl_MemberSubstitutor_list = new soot.JastAddJ.List();
            localClassDeclCopy_ClassDecl_MemberSubstitutor_list.is$Final = true;
            localClassDeclCopy_ClassDecl_MemberSubstitutor_list.setParent(this);
        }
        localClassDeclCopy_ClassDecl_MemberSubstitutor_list.add(localClassDeclCopy_ClassDecl_MemberSubstitutor_value);
        if(localClassDeclCopy_ClassDecl_MemberSubstitutor_value != null)
            localClassDeclCopy_ClassDecl_MemberSubstitutor_value.is$Final = true;
        localClassDeclCopy_ClassDecl_MemberSubstitutor_values.put(_parameters, localClassDeclCopy_ClassDecl_MemberSubstitutor_value);
        return localClassDeclCopy_ClassDecl_MemberSubstitutor_value;
    }

    private MemberClassDecl localClassDeclCopy_compute(ClassDecl originalDecl, MemberSubstitutor m)
    {
        ClassDecl copy = originalDecl.substitutedClassDecl(m);
        return new MemberClassDecl(copy);
    }

    public MemberInterfaceDecl localInterfaceDeclCopy(InterfaceDecl originalDecl, MemberSubstitutor m)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(originalDecl);
        _parameters.add(m);
        if(localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values == null)
            localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values = new HashMap(4);
        if(localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values.containsKey(_parameters))
            return (MemberInterfaceDecl)localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        MemberInterfaceDecl localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_value = localInterfaceDeclCopy_compute(originalDecl, m);
        if(localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list == null)
        {
            localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list = new soot.JastAddJ.List();
            localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list.is$Final = true;
            localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list.setParent(this);
        }
        localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list.add(localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_value);
        if(localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_value != null)
            localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_value.is$Final = true;
        localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values.put(_parameters, localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_value);
        return localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_value;
    }

    private MemberInterfaceDecl localInterfaceDeclCopy_compute(InterfaceDecl originalDecl, MemberSubstitutor m)
    {
        InterfaceDecl copy = originalDecl.substitutedInterfaceDecl(m);
        return new MemberInterfaceDecl(copy);
    }

    public BodyDecl constructorCopy(ConstructorDecl originalDecl, MemberSubstitutor m)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(originalDecl);
        _parameters.add(m);
        if(constructorCopy_ConstructorDecl_MemberSubstitutor_values == null)
            constructorCopy_ConstructorDecl_MemberSubstitutor_values = new HashMap(4);
        if(constructorCopy_ConstructorDecl_MemberSubstitutor_values.containsKey(_parameters))
            return (BodyDecl)constructorCopy_ConstructorDecl_MemberSubstitutor_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        BodyDecl constructorCopy_ConstructorDecl_MemberSubstitutor_value = constructorCopy_compute(originalDecl, m);
        if(constructorCopy_ConstructorDecl_MemberSubstitutor_list == null)
        {
            constructorCopy_ConstructorDecl_MemberSubstitutor_list = new soot.JastAddJ.List();
            constructorCopy_ConstructorDecl_MemberSubstitutor_list.is$Final = true;
            constructorCopy_ConstructorDecl_MemberSubstitutor_list.setParent(this);
        }
        constructorCopy_ConstructorDecl_MemberSubstitutor_list.add(constructorCopy_ConstructorDecl_MemberSubstitutor_value);
        if(constructorCopy_ConstructorDecl_MemberSubstitutor_value != null)
            constructorCopy_ConstructorDecl_MemberSubstitutor_value.is$Final = true;
        constructorCopy_ConstructorDecl_MemberSubstitutor_values.put(_parameters, constructorCopy_ConstructorDecl_MemberSubstitutor_value);
        return constructorCopy_ConstructorDecl_MemberSubstitutor_value;
    }

    private BodyDecl constructorCopy_compute(ConstructorDecl originalDecl, MemberSubstitutor m)
    {
        return originalDecl.substitutedBodyDecl(m);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile soot.JastAddJ.List fullCopy()
    {
        return fullCopy();
    }

    public volatile soot.JastAddJ.List copy()
    {
        return copy();
    }

    public volatile soot.JastAddJ.List clone()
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

    protected Map localMethodSignatureCopy_MethodDecl_MemberSubstitutor_values;
    protected soot.JastAddJ.List localMethodSignatureCopy_MethodDecl_MemberSubstitutor_list;
    protected Map localFieldCopy_FieldDeclaration_MemberSubstitutor_values;
    protected soot.JastAddJ.List localFieldCopy_FieldDeclaration_MemberSubstitutor_list;
    protected Map localClassDeclCopy_ClassDecl_MemberSubstitutor_values;
    protected soot.JastAddJ.List localClassDeclCopy_ClassDecl_MemberSubstitutor_list;
    protected Map localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_values;
    protected soot.JastAddJ.List localInterfaceDeclCopy_InterfaceDecl_MemberSubstitutor_list;
    protected Map constructorCopy_ConstructorDecl_MemberSubstitutor_values;
    protected soot.JastAddJ.List constructorCopy_ConstructorDecl_MemberSubstitutor_list;
}
