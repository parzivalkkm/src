// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterfaceDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.tagkit.SourceFileTag;

// Referenced classes of package soot.JastAddJ:
//            ReferenceType, SimpleSet, MethodDecl, GenericInterfaceDecl, 
//            TypeDecl, InterfaceDeclSubstituted, ClassDecl, Modifiers, 
//            List, Opt, ASTNode, Access, 
//            BodyDecl, MethodDeclSubstituted, FieldDeclaration, CompilationUnit, 
//            ArrayDecl, Expr, Options, NameType, 
//            Signatures, Parameterization

public class InterfaceDecl extends ReferenceType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        methodsSignatureMap_computed = false;
        methodsSignatureMap_value = null;
        ancestorMethods_String_values = null;
        memberTypes_String_values = null;
        memberFieldsMap_computed = false;
        memberFieldsMap_value = null;
        memberFields_String_values = null;
        isStatic_computed = false;
        castingConversionTo_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        implementedInterfaces_value = null;
        subtype_TypeDecl_values = null;
        sootClass_computed = false;
        sootClass_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public InterfaceDecl clone()
        throws CloneNotSupportedException
    {
        InterfaceDecl node = (InterfaceDecl)super.clone();
        node.methodsSignatureMap_computed = false;
        node.methodsSignatureMap_value = null;
        node.ancestorMethods_String_values = null;
        node.memberTypes_String_values = null;
        node.memberFieldsMap_computed = false;
        node.memberFieldsMap_value = null;
        node.memberFields_String_values = null;
        node.isStatic_computed = false;
        node.castingConversionTo_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.isCircular_visited = -1;
        node.isCircular_computed = false;
        node.isCircular_initialized = false;
        node.implementedInterfaces_computed = false;
        node.implementedInterfaces_value = null;
        node.subtype_TypeDecl_values = null;
        node.sootClass_computed = false;
        node.sootClass_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public InterfaceDecl copy()
    {
        try
        {
            InterfaceDecl node = clone();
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

    public InterfaceDecl fullCopy()
    {
        InterfaceDecl tree = copy();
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

    public void accessControl()
    {
        super.accessControl();
        if(!isCircular())
        {
            HashSet set = new HashSet();
            for(int i = 0; i < getNumSuperInterfaceId(); i++)
            {
                TypeDecl decl = getSuperInterfaceId(i).type();
                if(!decl.isInterfaceDecl() && !decl.isUnknown())
                    error((new StringBuilder()).append("interface ").append(fullName()).append(" tries to extend non interface type ").append(decl.fullName()).toString());
                if(!decl.isCircular() && !decl.accessibleFrom(this))
                    error((new StringBuilder()).append("interface ").append(fullName()).append(" can not extend non accessible type ").append(decl.fullName()).toString());
                if(set.contains(decl))
                    error((new StringBuilder()).append("extended interface ").append(decl.fullName()).append(" mentionened multiple times in extends clause").toString());
                set.add(decl);
            }

        }
    }

    public void checkModifiers()
    {
        super.checkModifiers();
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        s.append((new StringBuilder()).append("interface ").append(name()).toString());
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

    public Iterator superinterfacesIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                computeNextCurrent();
                return current != null;
            }

            public Object next()
            {
                return current;
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private void computeNextCurrent()
            {
                current = null;
                if(isCircular())
                    return;
                while(index < getNumSuperInterfaceId()) 
                {
                    TypeDecl typeDecl = getSuperInterfaceId(index++).type();
                    if(!typeDecl.isCircular() && typeDecl.isInterfaceDecl())
                    {
                        current = typeDecl;
                        return;
                    }
                }
            }

            private int index;
            private TypeDecl current;
            final InterfaceDecl this$0;

            
            {
                this.this$0 = InterfaceDecl.this;
                super();
                index = 0;
                current = null;
            }
        }
;
    }

    public void nameCheck()
    {
        super.nameCheck();
        if(isCircular())
        {
            error((new StringBuilder()).append("circular inheritance dependency in ").append(typeName()).toString());
        } else
        {
            for(int i = 0; i < getNumSuperInterfaceId(); i++)
            {
                TypeDecl typeDecl = getSuperInterfaceId(i).type();
                if(typeDecl.isCircular())
                    error((new StringBuilder()).append("circular inheritance dependency in ").append(typeName()).toString());
            }

        }
        for(Iterator iter = methodsSignatureMap().values().iterator(); iter.hasNext();)
        {
            SimpleSet set = (SimpleSet)iter.next();
            if(set.size() > 1)
            {
                Iterator i2 = set.iterator();
                MethodDecl m = (MethodDecl)i2.next();
                while(i2.hasNext()) 
                {
                    MethodDecl n = (MethodDecl)i2.next();
                    if(!n.mayOverrideReturn(m) && !m.mayOverrideReturn(n))
                        error("multiply inherited methods with the same signature must have the same return type");
                }
            }
        }

    }

    public TypeDecl makeGeneric(Signatures.ClassSignature s)
    {
        if(s.hasFormalTypeParameters())
        {
            ASTNode node = getParent();
            int index = node.getIndexOfChild(this);
            node.setChild(new GenericInterfaceDecl(getModifiersNoTransform(), getID(), s.hasSuperinterfaceSignature() ? s.superinterfaceSignature() : getSuperInterfaceIdListNoTransform(), getBodyDeclListNoTransform(), s.typeParameters()), index);
            return (TypeDecl)node.getChildNoTransform(index);
        }
        if(s.hasSuperinterfaceSignature())
            setSuperInterfaceIdList(s.superinterfaceSignature());
        return this;
    }

    public InterfaceDecl substitutedInterfaceDecl(Parameterization parTypeDecl)
    {
        InterfaceDecl c = new InterfaceDeclSubstituted(getModifiers().fullCopy(), getID(), getSuperInterfaceIdList().substitute(parTypeDecl), this);
        return c;
    }

    public FieldDeclaration createStaticClassField(String name)
    {
        return methodHolder().createStaticClassField(name);
    }

    public MethodDecl createStaticClassMethod()
    {
        return methodHolder().createStaticClassMethod();
    }

    public TypeDecl methodHolder()
    {
        if(methodHolder != null)
        {
            return methodHolder;
        } else
        {
            String name = (new StringBuilder()).append("$").append(nextAnonymousIndex()).toString();
            ClassDecl c = addMemberClass(new ClassDecl(new Modifiers(new List()), name, new Opt(), new List(), new List()));
            methodHolder = c;
            return c;
        }
    }

    public void jimplify1phase2()
    {
        SootClass sc = getSootClassDecl();
        sc.setResolvingLevel(0);
        sc.setModifiers(sootTypeModifiers());
        sc.setApplicationClass();
        SourceFileTag st = new SourceFileTag(sourceNameWithoutPath());
        st.setAbsolutePath(compilationUnit().pathName());
        sc.addTag(st);
        sc.setSuperclass(typeObject().getSootClassDecl());
        Iterator iter = superinterfacesIterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl != typeObject() && !sc.implementsInterface(typeDecl.getSootClassDecl().getName()))
                sc.addInterface(typeDecl.getSootClassDecl());
        } while(true);
        if(isNestedType())
            sc.setOuterClass(enclosingType().getSootClassDecl());
        sc.setResolvingLevel(1);
        super.jimplify1phase2();
        sc.setResolvingLevel(2);
    }

    public InterfaceDecl()
    {
        methodHolder = null;
        methodsSignatureMap_computed = false;
        memberFieldsMap_computed = false;
        isStatic_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        sootClass_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 1);
        setChild(new List(), 2);
    }

    public InterfaceDecl(Modifiers p0, String p1, List p2, List p3)
    {
        methodHolder = null;
        methodsSignatureMap_computed = false;
        memberFieldsMap_computed = false;
        isStatic_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        sootClass_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public InterfaceDecl(Modifiers p0, Symbol p1, List p2, List p3)
    {
        methodHolder = null;
        methodsSignatureMap_computed = false;
        memberFieldsMap_computed = false;
        isStatic_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        sootClass_computed = false;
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

    private boolean refined_Generics_InterfaceDecl_castingConversionTo_TypeDecl(TypeDecl type)
    {
        TypeDecl S = this;
        TypeDecl T = type;
        if(T.isArrayDecl())
            return T.instanceOf(S);
        if(T.isReferenceType() && !T.isFinal())
            return true;
        else
            return T.instanceOf(S);
    }

    public Collection lookupSuperConstructor()
    {
        ASTNode.State state = state();
        return typeObject().constructors();
    }

    public HashMap methodsSignatureMap()
    {
        if(methodsSignatureMap_computed)
            return methodsSignatureMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        methodsSignatureMap_value = methodsSignatureMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            methodsSignatureMap_computed = true;
        return methodsSignatureMap_value;
    }

    private HashMap methodsSignatureMap_compute()
    {
        HashMap map = new HashMap(localMethodsSignatureMap());
        for(Iterator outerIter = superinterfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)outerIter.next();
            Iterator iter = typeDecl.methodsIterator();
            while(iter.hasNext()) 
            {
                MethodDecl m = (MethodDecl)iter.next();
                if(!m.isPrivate() && m.accessibleFrom(this) && !localMethodsSignatureMap().containsKey(m.signature()) && (!(m instanceof MethodDeclSubstituted) || !localMethodsSignatureMap().containsKey(m.sourceMethodDecl().signature())))
                    putSimpleSetElement(map, m.signature(), m);
            }
        }

        Iterator iter = typeObject().methodsIterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(m.isPublic() && !map.containsKey(m.signature()))
                putSimpleSetElement(map, m.signature(), m);
        } while(true);
        return map;
    }

    public SimpleSet ancestorMethods(String signature)
    {
        Object _parameters = signature;
        if(ancestorMethods_String_values == null)
            ancestorMethods_String_values = new HashMap(4);
        if(ancestorMethods_String_values.containsKey(_parameters))
            return (SimpleSet)ancestorMethods_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet ancestorMethods_String_value = ancestorMethods_compute(signature);
        if(isFinal && num == state().boundariesCrossed)
            ancestorMethods_String_values.put(_parameters, ancestorMethods_String_value);
        return ancestorMethods_String_value;
    }

    private SimpleSet ancestorMethods_compute(String signature)
    {
        SimpleSet set = SimpleSet.emptySet;
        for(Iterator outerIter = superinterfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)outerIter.next();
            Iterator iter = typeDecl.methodsSignature(signature).iterator();
            while(iter.hasNext()) 
            {
                MethodDecl m = (MethodDecl)iter.next();
                set = set.add(m);
            }
        }

        if(!superinterfacesIterator().hasNext())
        {
            Iterator iter = typeObject().methodsSignature(signature).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl m = (MethodDecl)iter.next();
                if(m.isPublic())
                    set = set.add(m);
            } while(true);
        }
        return set;
    }

    public SimpleSet memberTypes(String name)
    {
        Object _parameters = name;
        if(memberTypes_String_values == null)
            memberTypes_String_values = new HashMap(4);
        if(memberTypes_String_values.containsKey(_parameters))
            return (SimpleSet)memberTypes_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet memberTypes_String_value = memberTypes_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            memberTypes_String_values.put(_parameters, memberTypes_String_value);
        return memberTypes_String_value;
    }

    private SimpleSet memberTypes_compute(String name)
    {
        SimpleSet set = localTypeDecls(name);
        if(!set.isEmpty())
            return set;
        for(Iterator outerIter = superinterfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)outerIter.next();
            Iterator iter = typeDecl.memberTypes(name).iterator();
            while(iter.hasNext()) 
            {
                TypeDecl decl = (TypeDecl)iter.next();
                if(!decl.isPrivate())
                    set = set.add(decl);
            }
        }

        return set;
    }

    public HashMap memberFieldsMap()
    {
        if(memberFieldsMap_computed)
            return memberFieldsMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        memberFieldsMap_value = memberFieldsMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            memberFieldsMap_computed = true;
        return memberFieldsMap_value;
    }

    private HashMap memberFieldsMap_compute()
    {
        HashMap map = new HashMap(localFieldsMap());
        for(Iterator outerIter = superinterfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)outerIter.next();
            Iterator iter = typeDecl.fieldsIterator();
            while(iter.hasNext()) 
            {
                FieldDeclaration f = (FieldDeclaration)iter.next();
                if(f.accessibleFrom(this) && !f.isPrivate() && !localFieldsMap().containsKey(f.name()))
                    putSimpleSetElement(map, f.name(), f);
            }
        }

        return map;
    }

    public SimpleSet memberFields(String name)
    {
        Object _parameters = name;
        if(memberFields_String_values == null)
            memberFields_String_values = new HashMap(4);
        if(memberFields_String_values.containsKey(_parameters))
            return (SimpleSet)memberFields_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet memberFields_String_value = memberFields_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            memberFields_String_values.put(_parameters, memberFields_String_value);
        return memberFields_String_value;
    }

    private SimpleSet memberFields_compute(String name)
    {
        SimpleSet fields = localFields(name);
        if(!fields.isEmpty())
            return fields;
        for(Iterator outerIter = superinterfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)outerIter.next();
            Iterator iter = typeDecl.memberFields(name).iterator();
            while(iter.hasNext()) 
            {
                FieldDeclaration f = (FieldDeclaration)iter.next();
                if(f.accessibleFrom(this) && !f.isPrivate())
                    fields = fields.add(f);
            }
        }

        return fields;
    }

    public boolean isAbstract()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isStatic()
    {
        if(isStatic_computed)
            return isStatic_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isStatic_value = isStatic_compute();
        if(isFinal && num == state().boundariesCrossed)
            isStatic_computed = true;
        return isStatic_value;
    }

    private boolean isStatic_compute()
    {
        return getModifiers().isStatic() || isMemberType();
    }

    public boolean castingConversionTo(TypeDecl type)
    {
        Object _parameters = type;
        if(castingConversionTo_TypeDecl_values == null)
            castingConversionTo_TypeDecl_values = new HashMap(4);
        if(castingConversionTo_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)castingConversionTo_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean castingConversionTo_TypeDecl_value = castingConversionTo_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            castingConversionTo_TypeDecl_values.put(_parameters, Boolean.valueOf(castingConversionTo_TypeDecl_value));
        return castingConversionTo_TypeDecl_value;
    }

    private boolean castingConversionTo_compute(TypeDecl type)
    {
        if(refined_Generics_InterfaceDecl_castingConversionTo_TypeDecl(type))
            return true;
        boolean canUnboxThis = !unboxed().isUnknown();
        boolean canUnboxType = !type.unboxed().isUnknown();
        if(canUnboxThis && !canUnboxType)
            return unboxed().wideningConversionTo(type);
        else
            return false;
    }

    public boolean isInterfaceDecl()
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
        if(super.isSupertypeOfClassDecl(type))
            return true;
        for(Iterator iter = type.interfacesIterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl.instanceOf(this))
                return true;
        }

        return type.hasSuperclass() && type.superclass() != null && type.superclass().instanceOf(this);
    }

    public boolean isSupertypeOfInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        if(super.isSupertypeOfInterfaceDecl(type))
            return true;
        for(Iterator iter = type.superinterfacesIterator(); iter.hasNext();)
        {
            TypeDecl superinterface = (TypeDecl)iter.next();
            if(superinterface.instanceOf(this))
                return true;
        }

        return false;
    }

    public boolean isSupertypeOfArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        if(super.isSupertypeOfArrayDecl(type))
            return true;
        for(Iterator iter = type.interfacesIterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl.instanceOf(this))
                return true;
        }

        return false;
    }

    public boolean isCircular()
    {
        if(isCircular_computed)
            return isCircular_value;
        ASTNode.State state = state();
        if(!isCircular_initialized)
        {
            isCircular_initialized = true;
            isCircular_value = true;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                isCircular_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_isCircular_value = isCircular_compute();
                if(new_isCircular_value != isCircular_value)
                    state.CHANGE = true;
                isCircular_value = new_isCircular_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isCircular_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                isCircular_compute();
                state.RESET_CYCLE = false;
                isCircular_computed = false;
                isCircular_initialized = false;
            }
            state.IN_CIRCLE = false;
            return isCircular_value;
        }
        if(isCircular_visited != state.CIRCLE_INDEX)
        {
            isCircular_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                isCircular_computed = false;
                isCircular_initialized = false;
                isCircular_visited = -1;
                return isCircular_value;
            }
            boolean new_isCircular_value = isCircular_compute();
            if(new_isCircular_value != isCircular_value)
                state.CHANGE = true;
            isCircular_value = new_isCircular_value;
            return isCircular_value;
        } else
        {
            return isCircular_value;
        }
    }

    private boolean isCircular_compute()
    {
        for(int i = 0; i < getNumSuperInterfaceId(); i++)
        {
            for(Access a = getSuperInterfaceId(i).lastAccess(); a != null; a = !a.isQualified() || !a.qualifier().isTypeAccess() ? null : (Access)a.qualifier())
                if(a.type().isCircular())
                    return true;

        }

        return false;
    }

    public HashSet implementedInterfaces()
    {
        if(implementedInterfaces_computed)
            return implementedInterfaces_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        implementedInterfaces_value = implementedInterfaces_compute();
        if(isFinal && num == state().boundariesCrossed)
            implementedInterfaces_computed = true;
        return implementedInterfaces_value;
    }

    private HashSet implementedInterfaces_compute()
    {
        HashSet set = new HashSet();
        set.addAll(typeObject().implementedInterfaces());
        InterfaceDecl decl;
        for(Iterator iter = superinterfacesIterator(); iter.hasNext(); set.addAll(decl.implementedInterfaces()))
        {
            decl = (InterfaceDecl)iter.next();
            set.add(decl);
        }

        return set;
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
        return type.supertypeInterfaceDecl(this);
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        if(super.supertypeClassDecl(type))
            return true;
        for(Iterator iter = type.interfacesIterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl.subtype(this))
                return true;
        }

        return type.hasSuperclass() && type.superclass() != null && type.superclass().subtype(this);
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        if(super.supertypeInterfaceDecl(type))
            return true;
        for(Iterator iter = type.superinterfacesIterator(); iter.hasNext();)
        {
            TypeDecl superinterface = (TypeDecl)iter.next();
            if(superinterface.subtype(this))
                return true;
        }

        return false;
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        if(super.supertypeArrayDecl(type))
            return true;
        for(Iterator iter = type.interfacesIterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl.subtype(this))
                return true;
        }

        return false;
    }

    public SootClass sootClass()
    {
        if(sootClass_computed)
            return sootClass_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sootClass_value = sootClass_compute();
        if(isFinal && num == state().boundariesCrossed)
            sootClass_computed = true;
        return sootClass_value;
    }

    private SootClass sootClass_compute()
    {
        if(options().verbose())
            System.out.println((new StringBuilder()).append("Creating from source ").append(jvmName()).toString());
        SootClass sc = SootResolver.v().makeClassRef(jvmName());
        sc.setModifiers(sootTypeModifiers());
        return sc;
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        return super.sootTypeModifiers() | 0x200;
    }

    public String typeDescriptor()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append("L").append(jvmName().replace('.', '/')).append(";").toString();
    }

    public SimpleSet bridgeCandidates(String signature)
    {
        ASTNode.State state = state();
        return ancestorMethods(signature);
    }

    public MethodDecl unknownMethod()
    {
        ASTNode.State state = state();
        MethodDecl unknownMethod_value = getParent().Define_MethodDecl_unknownMethod(this, null);
        return unknownMethod_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getSuperInterfaceIdListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return super.Define_NameType_nameType(caller, child);
        }
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        if(caller == getSuperInterfaceIdListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return hostType();
        } else
        {
            return super.Define_TypeDecl_hostType(caller, child);
        }
    }

    public boolean Define_boolean_withinSuppressWarnings(ASTNode caller, ASTNode child, String s)
    {
        if(caller == getSuperInterfaceIdListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return hasAnnotationSuppressWarnings(s) || withinSuppressWarnings(s);
        } else
        {
            return super.Define_boolean_withinSuppressWarnings(caller, child, s);
        }
    }

    public boolean Define_boolean_withinDeprecatedAnnotation(ASTNode caller, ASTNode child)
    {
        if(caller == getSuperInterfaceIdListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return isDeprecated() || withinDeprecatedAnnotation();
        } else
        {
            return super.Define_boolean_withinDeprecatedAnnotation(caller, child);
        }
    }

    public boolean Define_boolean_inExtendsOrImplements(ASTNode caller, ASTNode child)
    {
        if(caller == getSuperInterfaceIdListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return getParent().Define_boolean_inExtendsOrImplements(this, caller);
        }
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

    private TypeDecl methodHolder;
    protected boolean methodsSignatureMap_computed;
    protected HashMap methodsSignatureMap_value;
    protected Map ancestorMethods_String_values;
    protected Map memberTypes_String_values;
    protected boolean memberFieldsMap_computed;
    protected HashMap memberFieldsMap_value;
    protected Map memberFields_String_values;
    protected boolean isStatic_computed;
    protected boolean isStatic_value;
    protected Map castingConversionTo_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
    protected int isCircular_visited;
    protected boolean isCircular_computed;
    protected boolean isCircular_initialized;
    protected boolean isCircular_value;
    protected boolean implementedInterfaces_computed;
    protected HashSet implementedInterfaces_value;
    protected Map subtype_TypeDecl_values;
    protected boolean sootClass_computed;
    protected SootClass sootClass_value;
}
