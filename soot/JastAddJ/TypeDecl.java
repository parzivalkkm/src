// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import soot.Modifier;
import soot.RefType;
import soot.Scene;
import soot.SootClass;
import soot.SootField;
import soot.SootMethod;
import soot.SootResolver;
import soot.Type;
import soot.Value;
import soot.VoidType;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.tagkit.InnerClassAttribute;
import soot.tagkit.InnerClassTag;
import soot.tagkit.Tag;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, MethodDecl, ConstructorDecl, MemberClassDecl, 
//            FieldDeclaration, BoundTypeAccess, TypeAccess, ParTypeDecl, 
//            Variable, Modifiers, Modifier, Opt, 
//            List, PrimitiveTypeAccess, LogNotExpr, ClassAccess, 
//            MethodAccess, ParameterDeclaration, Block, TryStmt, 
//            ReturnStmt, VarAccess, BasicCatch, ThrowStmt, 
//            ClassInstanceExpr, FloatingPointType, Body, StaticInitializer, 
//            BodyDecl, InterfaceDecl, ParInterfaceDecl, LUBType, 
//            GLBType, AbstractWildcardType, MethodDeclSubstituted, ArrayTypeAccess, 
//            ArrayDecl, SimpleSet, PrimitiveType, ParTypeAccess, 
//            AbstractWildcard, WildcardType, WildcardExtendsType, WildcardSuperType, 
//            TypeVariable, ClassDecl, IfStmt, EQExpr, 
//            NullLiteral, ArrayCreationExpr, ArrayTypeWithSizeAccess, ArrayAccess, 
//            IntegerLiteral, MemberTypeDecl, InstanceInitializer, VariableScope, 
//            Access, EnumConstant, Expr, CompilationUnit, 
//            Options, ElementValue, ClassDeclSubstituted, InterfaceDeclSubstituted, 
//            GenericClassDeclSubstituted, GenericInterfaceDeclSubstituted, Dot, AssignExpr, 
//            NameType, Signatures, Parameterization, Constant, 
//            NullType, VoidType, Annotation, GenericClassDecl, 
//            GenericInterfaceDecl, RawClassDecl, RawInterfaceDecl, ParClassDecl

public abstract class TypeDecl extends ASTNode
    implements Cloneable, SimpleSet, Iterator, VariableScope
{

    public void flushCache()
    {
        super.flushCache();
        accessibleFromPackage_String_values = null;
        accessibleFromExtend_TypeDecl_values = null;
        accessibleFrom_TypeDecl_values = null;
        dimension_computed = false;
        elementType_computed = false;
        elementType_value = null;
        arrayType_computed = false;
        arrayType_value = null;
        isException_computed = false;
        isCheckedException_computed = false;
        isUncheckedException_computed = false;
        mayCatch_TypeDecl_values = null;
        constructors_computed = false;
        constructors_value = null;
        unqualifiedLookupMethod_String_values = null;
        methodsNameMap_computed = false;
        methodsNameMap_value = null;
        localMethodsSignatureMap_computed = false;
        localMethodsSignatureMap_value = null;
        methodsSignatureMap_computed = false;
        methodsSignatureMap_value = null;
        ancestorMethods_String_values = null;
        localTypeDecls_String_values = null;
        memberTypes_String_values = null;
        localFields_String_values = null;
        localFieldsMap_computed = false;
        localFieldsMap_value = null;
        memberFieldsMap_computed = false;
        memberFieldsMap_value = null;
        memberFields_String_values = null;
        hasAbstract_computed = false;
        unimplementedMethods_computed = false;
        unimplementedMethods_value = null;
        isPublic_computed = false;
        isStatic_computed = false;
        fullName_computed = false;
        fullName_value = null;
        typeName_computed = false;
        typeName_value = null;
        narrowingConversionTo_TypeDecl_values = null;
        methodInvocationConversionTo_TypeDecl_values = null;
        castingConversionTo_TypeDecl_values = null;
        isString_computed = false;
        isObject_computed = false;
        instanceOf_TypeDecl_values = null;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        boxed_computed = false;
        boxed_value = null;
        unboxed_computed = false;
        unboxed_value = null;
        isIterable_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        erasure_value = null;
        implementedInterfaces_computed = false;
        implementedInterfaces_value = null;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        sourceTypeDecl_value = null;
        containedIn_TypeDecl_values = null;
        sameStructure_TypeDecl_values = null;
        subtype_TypeDecl_values = null;
        enclosingVariables_computed = false;
        enclosingVariables_value = null;
        uniqueIndex_computed = false;
        jvmName_computed = false;
        jvmName_value = null;
        getSootClassDecl_computed = false;
        getSootClassDecl_value = null;
        getSootType_computed = false;
        getSootType_value = null;
        sootClass_computed = false;
        sootClass_value = null;
        needsClinit_computed = false;
        innerClassesAttributeEntries_computed = false;
        innerClassesAttributeEntries_value = null;
        getSootField_String_TypeDecl_values = null;
        createEnumMethod_TypeDecl_values = null;
        createEnumIndex_EnumConstant_values = null;
        createEnumArray_TypeDecl_values = null;
        componentType_computed = false;
        componentType_value = null;
        isDAbefore_Variable_values = null;
        isDUbefore_Variable_values = null;
        typeException_computed = false;
        typeException_value = null;
        typeRuntimeException_computed = false;
        typeRuntimeException_value = null;
        typeError_computed = false;
        typeError_value = null;
        lookupMethod_String_values = null;
        typeObject_computed = false;
        typeObject_value = null;
        lookupType_String_values = null;
        lookupVariable_String_values = null;
        packageName_computed = false;
        packageName_value = null;
        isAnonymous_computed = false;
        unknownType_computed = false;
        unknownType_value = null;
        inExplicitConstructorInvocation_computed = false;
        inStaticContext_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public TypeDecl clone()
        throws CloneNotSupportedException
    {
        TypeDecl node = (TypeDecl)super.clone();
        node.accessibleFromPackage_String_values = null;
        node.accessibleFromExtend_TypeDecl_values = null;
        node.accessibleFrom_TypeDecl_values = null;
        node.dimension_computed = false;
        node.elementType_computed = false;
        node.elementType_value = null;
        node.arrayType_computed = false;
        node.arrayType_value = null;
        node.isException_computed = false;
        node.isCheckedException_computed = false;
        node.isUncheckedException_computed = false;
        node.mayCatch_TypeDecl_values = null;
        node.constructors_computed = false;
        node.constructors_value = null;
        node.unqualifiedLookupMethod_String_values = null;
        node.methodsNameMap_computed = false;
        node.methodsNameMap_value = null;
        node.localMethodsSignatureMap_computed = false;
        node.localMethodsSignatureMap_value = null;
        node.methodsSignatureMap_computed = false;
        node.methodsSignatureMap_value = null;
        node.ancestorMethods_String_values = null;
        node.localTypeDecls_String_values = null;
        node.memberTypes_String_values = null;
        node.localFields_String_values = null;
        node.localFieldsMap_computed = false;
        node.localFieldsMap_value = null;
        node.memberFieldsMap_computed = false;
        node.memberFieldsMap_value = null;
        node.memberFields_String_values = null;
        node.hasAbstract_computed = false;
        node.unimplementedMethods_computed = false;
        node.unimplementedMethods_value = null;
        node.isPublic_computed = false;
        node.isStatic_computed = false;
        node.fullName_computed = false;
        node.fullName_value = null;
        node.typeName_computed = false;
        node.typeName_value = null;
        node.narrowingConversionTo_TypeDecl_values = null;
        node.methodInvocationConversionTo_TypeDecl_values = null;
        node.castingConversionTo_TypeDecl_values = null;
        node.isString_computed = false;
        node.isObject_computed = false;
        node.instanceOf_TypeDecl_values = null;
        node.isCircular_visited = -1;
        node.isCircular_computed = false;
        node.isCircular_initialized = false;
        node.boxed_computed = false;
        node.boxed_value = null;
        node.unboxed_computed = false;
        node.unboxed_value = null;
        node.isIterable_computed = false;
        node.involvesTypeParameters_visited = -1;
        node.involvesTypeParameters_computed = false;
        node.involvesTypeParameters_initialized = false;
        node.erasure_computed = false;
        node.erasure_value = null;
        node.implementedInterfaces_computed = false;
        node.implementedInterfaces_value = null;
        node.usesTypeVariable_visited = -1;
        node.usesTypeVariable_computed = false;
        node.usesTypeVariable_initialized = false;
        node.sourceTypeDecl_computed = false;
        node.sourceTypeDecl_value = null;
        node.containedIn_TypeDecl_values = null;
        node.sameStructure_TypeDecl_values = null;
        node.subtype_TypeDecl_values = null;
        node.enclosingVariables_computed = false;
        node.enclosingVariables_value = null;
        node.uniqueIndex_computed = false;
        node.jvmName_computed = false;
        node.jvmName_value = null;
        node.getSootClassDecl_computed = false;
        node.getSootClassDecl_value = null;
        node.getSootType_computed = false;
        node.getSootType_value = null;
        node.sootClass_computed = false;
        node.sootClass_value = null;
        node.needsClinit_computed = false;
        node.innerClassesAttributeEntries_computed = false;
        node.innerClassesAttributeEntries_value = null;
        node.getSootField_String_TypeDecl_values = null;
        node.createEnumMethod_TypeDecl_values = null;
        node.createEnumIndex_EnumConstant_values = null;
        node.createEnumArray_TypeDecl_values = null;
        node.componentType_computed = false;
        node.componentType_value = null;
        node.isDAbefore_Variable_values = null;
        node.isDUbefore_Variable_values = null;
        node.typeException_computed = false;
        node.typeException_value = null;
        node.typeRuntimeException_computed = false;
        node.typeRuntimeException_value = null;
        node.typeError_computed = false;
        node.typeError_value = null;
        node.lookupMethod_String_values = null;
        node.typeObject_computed = false;
        node.typeObject_value = null;
        node.lookupType_String_values = null;
        node.lookupVariable_String_values = null;
        node.packageName_computed = false;
        node.packageName_value = null;
        node.isAnonymous_computed = false;
        node.unknownType_computed = false;
        node.unknownType_value = null;
        node.inExplicitConstructorInvocation_computed = false;
        node.inStaticContext_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public int nextAnonymousIndex()
    {
        if(isNestedType())
            return enclosingType().nextAnonymousIndex();
        else
            return anonymousIndex++;
    }

    public MethodDecl addMemberMethod(MethodDecl m)
    {
        addBodyDecl(m);
        return (MethodDecl)getBodyDecl(getNumBodyDecl() - 1);
    }

    public ConstructorDecl addConstructor(ConstructorDecl c)
    {
        addBodyDecl(c);
        return (ConstructorDecl)getBodyDecl(getNumBodyDecl() - 1);
    }

    public ClassDecl addMemberClass(ClassDecl c)
    {
        addBodyDecl(new MemberClassDecl(c));
        return ((MemberClassDecl)getBodyDecl(getNumBodyDecl() - 1)).getClassDecl();
    }

    public FieldDeclaration addMemberField(FieldDeclaration f)
    {
        addBodyDecl(f);
        return (FieldDeclaration)getBodyDecl(getNumBodyDecl() - 1);
    }

    public TypeAccess createBoundAccess()
    {
        return new BoundTypeAccess("", name(), this);
    }

    public SimpleSet add(Object o)
    {
        return (new SimpleSet.SimpleSetImpl()).add(this).add(o);
    }

    public boolean isSingleton()
    {
        return true;
    }

    public boolean isSingleton(Object o)
    {
        return contains(o);
    }

    public Iterator iterator()
    {
        iterElem = this;
        return this;
    }

    public boolean hasNext()
    {
        return iterElem != null;
    }

    public Object next()
    {
        Object o = iterElem;
        iterElem = null;
        return o;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public boolean declaredBeforeUse(Variable decl, ASTNode use)
    {
        int indexDecl = ((ASTNode)decl).varChildIndex(this);
        int indexUse = use.varChildIndex(this);
        return indexDecl < indexUse;
    }

    public boolean declaredBeforeUse(Variable decl, int indexUse)
    {
        int indexDecl = ((ASTNode)decl).varChildIndex(this);
        return indexDecl < indexUse;
    }

    public ConstructorDecl lookupConstructor(ConstructorDecl signature)
    {
        for(Iterator iter = constructors().iterator(); iter.hasNext();)
        {
            ConstructorDecl decl = (ConstructorDecl)iter.next();
            if(decl.sameSignature(signature))
                return decl;
        }

        return null;
    }

    public boolean mayAccess(MethodAccess access, MethodDecl method)
    {
        if(instanceOf(method.hostType()) && access.qualifier().type().instanceOf(this))
            return true;
        if(isNestedType())
            return enclosingType().mayAccess(access, method);
        else
            return false;
    }

    public Iterator localMethodsIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if((inner == null || !inner.hasNext()) && outer.hasNext())
                    inner = ((SimpleSet)outer.next()).iterator();
                return inner != null ? inner.hasNext() : false;
            }

            public Object next()
            {
                return inner.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private Iterator outer;
            private Iterator inner;
            final TypeDecl this$0;

            
            {
                this.this$0 = TypeDecl.this;
                super();
                outer = localMethodsSignatureMap().values().iterator();
                inner = null;
            }
        }
;
    }

    public Iterator methodsIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if((inner == null || !inner.hasNext()) && outer.hasNext())
                    inner = ((SimpleSet)outer.next()).iterator();
                return inner == null ? false : inner.hasNext();
            }

            public Object next()
            {
                return inner.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private Iterator outer;
            private Iterator inner;
            final TypeDecl this$0;

            
            {
                this.this$0 = TypeDecl.this;
                super();
                outer = methodsSignatureMap().values().iterator();
                inner = null;
            }
        }
;
    }

    protected boolean allMethodsAbstract(SimpleSet set)
    {
        if(set == null)
            return true;
        for(Iterator iter = set.iterator(); iter.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter.next();
            if(!m.isAbstract())
                return false;
        }

        return true;
    }

    public boolean mayAccess(Expr expr, FieldDeclaration field)
    {
        if(instanceOf(field.hostType()) && (!field.isInstanceVariable() || expr.isSuperAccess() || expr.type().instanceOf(this)))
            return true;
        if(isNestedType())
            return enclosingType().mayAccess(expr, field);
        else
            return false;
    }

    public Iterator fieldsIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if((inner == null || !inner.hasNext()) && outer.hasNext())
                    inner = ((SimpleSet)outer.next()).iterator();
                return inner == null ? false : inner.hasNext();
            }

            public Object next()
            {
                return inner.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private Iterator outer;
            private Iterator inner;
            final TypeDecl this$0;

            
            {
                this.this$0 = TypeDecl.this;
                super();
                outer = memberFieldsMap().values().iterator();
                inner = null;
            }
        }
;
    }

    public void checkModifiers()
    {
        super.checkModifiers();
        if(isPublic() && !isTopLevelType() && !isMemberType())
            error("public pertains only to top level types and member types");
        if((isProtected() || isPrivate()) && (!isMemberType() || !enclosingType().isClassDecl()))
            error("protected and private may only be used on member types within a directly enclosing class declaration");
        if(isStatic() && !isMemberType())
            error("static pertains only to member types");
        if(!isAbstract() && hasAbstract())
        {
            StringBuffer s = new StringBuffer();
            s.append((new StringBuilder()).append("").append(name()).append(" is not declared abstract but contains abstract members: \n").toString());
            MethodDecl m;
            for(Iterator iter = unimplementedMethods().iterator(); iter.hasNext(); s.append((new StringBuilder()).append("  ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append("\n").toString()))
                m = (MethodDecl)iter.next();

            error(s.toString());
        }
    }

    public void nameCheck()
    {
        if(isTopLevelType() && lookupType(packageName(), name()) != this)
            error((new StringBuilder()).append("duplicate type ").append(name()).append(" in package ").append(packageName()).toString());
        if(!isTopLevelType() && !isAnonymous() && !isLocalClass() && extractSingleType(enclosingType().memberTypes(name())) != this)
            error((new StringBuilder()).append("duplicate member type ").append(name()).append(" in type ").append(enclosingType().typeName()).toString());
        if(isLocalClass())
        {
            TypeDecl typeDecl = extractSingleType(lookupType(name()));
            if(typeDecl != null && typeDecl != this && typeDecl.isLocalClass() && enclosingBlock() == typeDecl.enclosingBlock())
                error((new StringBuilder()).append("local class named ").append(name()).append(" may not be redeclared as a local class in the same block").toString());
        }
        if(!packageName().equals("") && hasPackage(fullName()))
            error((new StringBuilder()).append("type name conflicts with a package using the same name: ").append(name()).toString());
        if(hasEnclosingTypeDecl(name()))
            error("type may not have the same simple name as an enclosing type declaration");
    }

    protected void ppBodyDecls(StringBuffer s)
    {
        s.append(" {");
        for(int i = 0; i < getNumBodyDecl(); i++)
            getBodyDecl(i).toString(s);

        s.append((new StringBuilder()).append(indent()).append("}").toString());
    }

    public Access createQualifiedAccess()
    {
        if(isLocalClass() || isAnonymous())
            return new TypeAccess(name());
        if(!isTopLevelType())
            return enclosingType().createQualifiedAccess().qualifiesAccess(new TypeAccess(name()));
        else
            return new TypeAccess(packageName(), name());
    }

    public FieldDeclaration findSingleVariable(String name)
    {
        return (FieldDeclaration)memberFields(name).iterator().next();
    }

    public void refined_TypeHierarchyCheck_TypeDecl_typeCheck()
    {
        for(Iterator iter1 = localMethodsIterator(); iter1.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter1.next();
            ASTNode target = ((ASTNode) (m.hostType() != this ? ((ASTNode) (this)) : ((ASTNode) (m))));
            Iterator i2 = ancestorMethods(m.signature()).iterator();
            while(i2.hasNext()) 
            {
                MethodDecl decl = (MethodDecl)i2.next();
                if(m.overrides(decl))
                {
                    if(!m.isStatic() && decl.isStatic())
                        target.error("an instance method may not override a static method");
                    if(!m.mayOverrideReturn(decl))
                        target.error((new StringBuilder()).append("the return type of method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append(" does not match the return type of method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).append(" and may thus not be overriden").toString());
                    for(int i = 0; i < m.getNumException(); i++)
                    {
                        Access e = m.getException(i);
                        boolean found = false;
                        for(int j = 0; !found && j < decl.getNumException(); j++)
                            if(e.type().instanceOf(decl.getException(j).type()))
                                found = true;

                        if(!found && e.type().isUncheckedException())
                            target.error((new StringBuilder()).append(m.signature()).append(" in ").append(m.hostType().typeName()).append(" may not throw more checked exceptions than overridden method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).toString());
                    }

                    if(decl.isPublic() && !m.isPublic())
                        target.error("overriding access modifier error");
                    if(decl.isProtected() && !m.isPublic() && !m.isProtected())
                        target.error("overriding access modifier error");
                    if(!decl.isPrivate() && !decl.isProtected() && !decl.isPublic() && m.isPrivate())
                        target.error("overriding access modifier error");
                    if(decl.isFinal())
                        target.error((new StringBuilder()).append("method ").append(m.signature()).append(" in ").append(hostType().typeName()).append(" can not override final method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).toString());
                }
                if(m.hides(decl))
                {
                    if(m.isStatic() && !decl.isStatic())
                        target.error("a static method may not hide an instance method");
                    if(!m.mayOverrideReturn(decl))
                        target.error("can not hide a method with a different return type");
                    for(int i = 0; i < m.getNumException(); i++)
                    {
                        Access e = m.getException(i);
                        boolean found = false;
                        for(int j = 0; !found && j < decl.getNumException(); j++)
                            if(e.type().instanceOf(decl.getException(j).type()))
                                found = true;

                        if(!found)
                            target.error("may not throw more checked exceptions than hidden method");
                    }

                    if(decl.isPublic() && !m.isPublic())
                        target.error((new StringBuilder()).append("hiding access modifier error: public method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).append(" is hidden by non public method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).toString());
                    if(decl.isProtected() && !m.isPublic() && !m.isProtected())
                        target.error((new StringBuilder()).append("hiding access modifier error: protected method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).append(" is hidden by non (public|protected) method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).toString());
                    if(!decl.isPrivate() && !decl.isProtected() && !decl.isPublic() && m.isPrivate())
                        target.error((new StringBuilder()).append("hiding access modifier error: default method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).append(" is hidden by private method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).toString());
                    if(decl.isFinal())
                        target.error((new StringBuilder()).append("method ").append(m.signature()).append(" in ").append(hostType().typeName()).append(" can not hide final method ").append(decl.signature()).append(" in ").append(decl.hostType().typeName()).toString());
                }
            }
        }

    }

    public TypeDecl makeGeneric(Signatures.ClassSignature s)
    {
        return this;
    }

    public TypeDecl substitute(TypeVariable typeVariable)
    {
        if(isTopLevelType())
            return typeVariable;
        else
            return enclosingType().substitute(typeVariable);
    }

    public Access substitute(Parameterization parTypeDecl)
    {
        if((parTypeDecl instanceof ParTypeDecl) && ((ParTypeDecl)parTypeDecl).genericDecl() == this)
            return ((TypeDecl)parTypeDecl).createBoundAccess();
        if(isTopLevelType())
            return createBoundAccess();
        else
            return enclosingType().substitute(parTypeDecl).qualifiesAccess(new TypeAccess(name()));
    }

    public Access substituteReturnType(Parameterization parTypeDecl)
    {
        return substitute(parTypeDecl);
    }

    public Access substituteParameterType(Parameterization parTypeDecl)
    {
        return substitute(parTypeDecl);
    }

    public boolean hasField(String name)
    {
        if(!memberFields(name).isEmpty())
            return true;
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(!(getBodyDecl(i) instanceof FieldDeclaration))
                continue;
            FieldDeclaration decl = (FieldDeclaration)getBodyDecl(i);
            if(decl.name().equals(name))
                return true;
        }

        return false;
    }

    public boolean hasMethod(String id)
    {
        if(!memberMethods(id).isEmpty())
            return true;
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(!(getBodyDecl(i) instanceof MethodDecl))
                continue;
            MethodDecl decl = (MethodDecl)getBodyDecl(i);
            if(decl.name().equals(id))
                return true;
        }

        return false;
    }

    public Collection nestedTypes()
    {
        return ((Collection) (nestedTypes == null ? new HashSet() : nestedTypes));
    }

    public void addNestedType(TypeDecl typeDecl)
    {
        if(nestedTypes == null)
            nestedTypes = new HashSet();
        if(typeDecl != this)
            nestedTypes.add(typeDecl);
    }

    public Collection usedNestedTypes()
    {
        return ((Collection) (usedNestedTypes == null ? new HashSet() : usedNestedTypes));
    }

    public void addUsedNestedType(TypeDecl typeDecl)
    {
        if(usedNestedTypes == null)
            usedNestedTypes = new HashSet();
        usedNestedTypes.add(typeDecl);
    }

    public ASTNode getAccessor(ASTNode source, String name)
    {
        ArrayList key = new ArrayList(2);
        key.add(source);
        key.add(name);
        if(accessorMap == null || !accessorMap.containsKey(key))
            return null;
        else
            return (ASTNode)accessorMap.get(key);
    }

    public void addAccessor(ASTNode source, String name, ASTNode accessor)
    {
        ArrayList key = new ArrayList(2);
        key.add(source);
        key.add(name);
        if(accessorMap == null)
            accessorMap = new HashMap();
        accessorMap.put(key, accessor);
    }

    public ASTNode getAccessorSource(ASTNode accessor)
    {
        for(Iterator i = accessorMap.entrySet().iterator(); i.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
            if(entry.getValue() == accessor)
                return (ASTNode)((ArrayList)entry.getKey()).get(0);
        }

        return null;
    }

    public void addEnclosingVariables()
    {
        if(!addEnclosingVariables)
            return;
        addEnclosingVariables = false;
        Variable v;
        Modifiers m;
        for(Iterator iter = enclosingVariables().iterator(); iter.hasNext(); addMemberField(new FieldDeclaration(m, v.type().createQualifiedAccess(), (new StringBuilder()).append("val$").append(v.name()).toString(), new Opt())))
        {
            v = (Variable)iter.next();
            m = new Modifiers();
            m.addModifier(new soot.JastAddJ.Modifier("public"));
            m.addModifier(new soot.JastAddJ.Modifier("synthetic"));
            m.addModifier(new soot.JastAddJ.Modifier("final"));
        }

    }

    public FieldDeclaration createAssertionsDisabled()
    {
        if(createAssertionsDisabled != null)
        {
            return createAssertionsDisabled;
        } else
        {
            createAssertionsDisabled = new FieldDeclaration(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("public")).add(new soot.JastAddJ.Modifier("static")).add(new soot.JastAddJ.Modifier("final"))), new PrimitiveTypeAccess("boolean"), "$assertionsDisabled", new Opt(new LogNotExpr(topLevelType().createQualifiedAccess().qualifiesAccess((new ClassAccess()).qualifiesAccess(new MethodAccess("desiredAssertionStatus", new soot.JastAddJ.List()))))));
            getBodyDeclList().insertChild(createAssertionsDisabled, 0);
            createAssertionsDisabled = (FieldDeclaration)getBodyDeclList().getChild(0);
            createAssertionsDisabled.transformation();
            return createAssertionsDisabled;
        }
    }

    public FieldDeclaration createStaticClassField(String name)
    {
        if(createStaticClassField == null)
            createStaticClassField = new HashMap();
        if(createStaticClassField.containsKey(name))
        {
            return (FieldDeclaration)createStaticClassField.get(name);
        } else
        {
            FieldDeclaration f = new FieldDeclaration(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("public")).add(new soot.JastAddJ.Modifier("static"))), lookupType("java.lang", "Class").createQualifiedAccess(), name, new Opt()) {

                public boolean isConstant()
                {
                    return true;
                }

                final TypeDecl this$0;

            
            {
                this.this$0 = TypeDecl.this;
                super(p0, p1, p2, p3);
            }
            }
;
            createStaticClassField.put(name, f);
            return addMemberField(f);
        }
    }

    public MethodDecl createStaticClassMethod()
    {
        if(createStaticClassMethod != null)
        {
            return createStaticClassMethod;
        } else
        {
            createStaticClassMethod = new MethodDecl(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("public")).add(new soot.JastAddJ.Modifier("static"))), lookupType("java.lang", "Class").createQualifiedAccess(), "class$", (new soot.JastAddJ.List()).add(new ParameterDeclaration(new Modifiers(new soot.JastAddJ.List()), lookupType("java.lang", "String").createQualifiedAccess(), "name")), new soot.JastAddJ.List(), new Opt(new Block((new soot.JastAddJ.List()).add(new TryStmt(new Block((new soot.JastAddJ.List()).add(new ReturnStmt(new Opt(lookupType("java.lang", "Class").createQualifiedAccess().qualifiesAccess(new MethodAccess("forName", (new soot.JastAddJ.List()).add(new VarAccess("name")))))))), (new soot.JastAddJ.List()).add(new BasicCatch(new ParameterDeclaration(new Modifiers(new soot.JastAddJ.List()), lookupType("java.lang", "ClassNotFoundException").createQualifiedAccess(), "e"), new Block((new soot.JastAddJ.List()).add(new ThrowStmt(new ClassInstanceExpr(lookupType("java.lang", "NoClassDefFoundError").createQualifiedAccess(), (new soot.JastAddJ.List()).add((new VarAccess("e")).qualifiesAccess(new MethodAccess("getMessage", new soot.JastAddJ.List()))), new Opt())))))), new Opt()))))) {

                public boolean isConstant()
                {
                    return true;
                }

                final TypeDecl this$0;

            
            {
                this.this$0 = TypeDecl.this;
                super(p0, p1, p2, p3, p4, p5);
            }
            }
;
            return addMemberMethod(createStaticClassMethod);
        }
    }

    public void transformation()
    {
        addEnclosingVariables();
        super.transformation();
        if(isNestedType())
            enclosingType().addNestedType(this);
    }

    public void jimplify1phase2()
    {
        if(needsClinit() && !getSootClassDecl().declaresMethod("<clinit>", new ArrayList()))
        {
            clinit = Scene.v().makeSootMethod("<clinit>", new ArrayList(), VoidType.v(), 8, new ArrayList());
            getSootClassDecl().addMethod(clinit);
        }
        TypeDecl typeDecl;
        for(Iterator iter = nestedTypes().iterator(); iter.hasNext(); typeDecl.jimplify1phase2())
            typeDecl = (TypeDecl)iter.next();

        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i).generate())
                getBodyDecl(i).jimplify1phase2();

        addAttributes();
    }

    public Value emitCastTo(Body b, Value v, TypeDecl type, ASTNode location)
    {
        if(this == type)
            return v;
        if(isReferenceType() && type.isReferenceType() && instanceOf(type))
            return v;
        if((isLong() || (this instanceof FloatingPointType)) && type.isIntegralType())
        {
            v = b.newCastExpr(asImmediate(b, v), typeInt().getSootType(), location);
            return typeInt().emitCastTo(b, v, type, location);
        } else
        {
            return b.newCastExpr(asImmediate(b, v), type.getSootType(), location);
        }
    }

    public void jimplify2clinit()
    {
        SootMethod m = clinit;
        JimpleBody body = Jimple.v().newBody(m);
        m.setActiveBody(body);
        Body b = new Body(this, body, this);
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            BodyDecl bodyDecl = getBodyDecl(i);
            if((bodyDecl instanceof FieldDeclaration) && bodyDecl.generate())
            {
                FieldDeclaration f = (FieldDeclaration)bodyDecl;
                if(f.isStatic() && f.hasInit())
                {
                    soot.Local l = asLocal(b, f.getInit().type().emitCastTo(b, f.getInit(), f.type()), f.type().getSootType());
                    b.setLine(f);
                    b.add(b.newAssignStmt(b.newStaticFieldRef(f.sootRef(), f), l, f));
                }
                continue;
            }
            if((bodyDecl instanceof StaticInitializer) && bodyDecl.generate())
                bodyDecl.jimplify2(b);
        }

        b.add(b.newReturnVoidStmt(null));
    }

    public void jimplify2()
    {
        super.jimplify2();
        if(clinit != null)
            jimplify2clinit();
        TypeDecl typeDecl;
        for(Iterator iter = nestedTypes().iterator(); iter.hasNext(); typeDecl.jimplify2())
            typeDecl = (TypeDecl)iter.next();

        ArrayList tags = new ArrayList();
        TypeDecl type;
        for(Iterator iter = innerClassesAttributeEntries().iterator(); iter.hasNext(); tags.add(new InnerClassTag(type.jvmName().replace('.', '/'), type.isMemberType() ? type.enclosingType().jvmName().replace('.', '/') : null, type.isAnonymous() ? null : type.name(), type.sootTypeModifiers())))
            type = (TypeDecl)iter.next();

        if(!tags.isEmpty())
            getSootClassDecl().addTag(new InnerClassAttribute(tags));
        addAttributes();
        getSootClassDecl().setResolvingLevel(3);
    }

    public void addAttributes()
    {
        super.addAttributes();
        ArrayList c = new ArrayList();
        getModifiers().addRuntimeVisibleAnnotationsAttribute(c);
        getModifiers().addRuntimeInvisibleAnnotationsAttribute(c);
        getModifiers().addSourceOnlyAnnotations(c);
        Tag tag;
        for(Iterator iter = c.iterator(); iter.hasNext(); getSootClassDecl().addTag(tag))
            tag = (Tag)iter.next();

    }

    protected Value emitBoxingOperation(Body b, Value v, ASTNode location)
    {
        ArrayList parameters = new ArrayList();
        parameters.add(unboxed().getSootType());
        soot.SootMethodRef ref = Scene.v().makeMethodRef(getSootClassDecl(), "valueOf", parameters, getSootType(), true);
        ArrayList args = new ArrayList();
        args.add(asLocal(b, v));
        return b.newStaticInvokeExpr(ref, args, location);
    }

    protected Value emitUnboxingOperation(Body b, Value v, ASTNode location)
    {
        soot.SootMethodRef ref = Scene.v().makeMethodRef(getSootClassDecl(), (new StringBuilder()).append(unboxed().name()).append("Value").toString(), new ArrayList(), unboxed().getSootType(), false);
        return b.newVirtualInvokeExpr(asLocal(b, v), ref, new ArrayList(), location);
    }

    public TypeDecl()
    {
        anonymousIndex = 0;
        accessorCounter = 0;
        accessorMap = null;
        addEnclosingVariables = true;
        uniqueIndexCounter = 1;
        createAssertionsDisabled = null;
        createStaticClassField = null;
        createStaticClassMethod = null;
        clinit = null;
        createEnumIndexMap = null;
        dimension_computed = false;
        elementType_computed = false;
        arrayType_computed = false;
        isException_computed = false;
        isCheckedException_computed = false;
        isUncheckedException_computed = false;
        constructors_computed = false;
        methodsNameMap_computed = false;
        localMethodsSignatureMap_computed = false;
        methodsSignatureMap_computed = false;
        localFieldsMap_computed = false;
        memberFieldsMap_computed = false;
        hasAbstract_computed = false;
        unimplementedMethods_computed = false;
        isPublic_computed = false;
        isStatic_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        isString_computed = false;
        isObject_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        boxed_computed = false;
        unboxed_computed = false;
        isIterable_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        implementedInterfaces_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        enclosingVariables_computed = false;
        uniqueIndex_computed = false;
        jvmName_computed = false;
        getSootClassDecl_computed = false;
        getSootType_computed = false;
        sootClass_computed = false;
        needsClinit_computed = false;
        innerClassesAttributeEntries_computed = false;
        componentType_computed = false;
        typeException_computed = false;
        typeRuntimeException_computed = false;
        typeError_computed = false;
        typeObject_computed = false;
        packageName_computed = false;
        isAnonymous_computed = false;
        unknownType_computed = false;
        inExplicitConstructorInvocation_computed = false;
        inStaticContext_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new soot.JastAddJ.List(), 1);
    }

    public TypeDecl(Modifiers p0, String p1, soot.JastAddJ.List p2)
    {
        anonymousIndex = 0;
        accessorCounter = 0;
        accessorMap = null;
        addEnclosingVariables = true;
        uniqueIndexCounter = 1;
        createAssertionsDisabled = null;
        createStaticClassField = null;
        createStaticClassMethod = null;
        clinit = null;
        createEnumIndexMap = null;
        dimension_computed = false;
        elementType_computed = false;
        arrayType_computed = false;
        isException_computed = false;
        isCheckedException_computed = false;
        isUncheckedException_computed = false;
        constructors_computed = false;
        methodsNameMap_computed = false;
        localMethodsSignatureMap_computed = false;
        methodsSignatureMap_computed = false;
        localFieldsMap_computed = false;
        memberFieldsMap_computed = false;
        hasAbstract_computed = false;
        unimplementedMethods_computed = false;
        isPublic_computed = false;
        isStatic_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        isString_computed = false;
        isObject_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        boxed_computed = false;
        unboxed_computed = false;
        isIterable_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        implementedInterfaces_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        enclosingVariables_computed = false;
        uniqueIndex_computed = false;
        jvmName_computed = false;
        getSootClassDecl_computed = false;
        getSootType_computed = false;
        sootClass_computed = false;
        needsClinit_computed = false;
        innerClassesAttributeEntries_computed = false;
        componentType_computed = false;
        typeException_computed = false;
        typeRuntimeException_computed = false;
        typeError_computed = false;
        typeObject_computed = false;
        packageName_computed = false;
        isAnonymous_computed = false;
        unknownType_computed = false;
        inExplicitConstructorInvocation_computed = false;
        inStaticContext_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
    }

    public TypeDecl(Modifiers p0, Symbol p1, soot.JastAddJ.List p2)
    {
        anonymousIndex = 0;
        accessorCounter = 0;
        accessorMap = null;
        addEnclosingVariables = true;
        uniqueIndexCounter = 1;
        createAssertionsDisabled = null;
        createStaticClassField = null;
        createStaticClassMethod = null;
        clinit = null;
        createEnumIndexMap = null;
        dimension_computed = false;
        elementType_computed = false;
        arrayType_computed = false;
        isException_computed = false;
        isCheckedException_computed = false;
        isUncheckedException_computed = false;
        constructors_computed = false;
        methodsNameMap_computed = false;
        localMethodsSignatureMap_computed = false;
        methodsSignatureMap_computed = false;
        localFieldsMap_computed = false;
        memberFieldsMap_computed = false;
        hasAbstract_computed = false;
        unimplementedMethods_computed = false;
        isPublic_computed = false;
        isStatic_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        isString_computed = false;
        isObject_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        boxed_computed = false;
        unboxed_computed = false;
        isIterable_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        implementedInterfaces_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        enclosingVariables_computed = false;
        uniqueIndex_computed = false;
        jvmName_computed = false;
        getSootClassDecl_computed = false;
        getSootType_computed = false;
        sootClass_computed = false;
        needsClinit_computed = false;
        innerClassesAttributeEntries_computed = false;
        componentType_computed = false;
        typeException_computed = false;
        typeRuntimeException_computed = false;
        typeError_computed = false;
        typeObject_computed = false;
        packageName_computed = false;
        isAnonymous_computed = false;
        unknownType_computed = false;
        inExplicitConstructorInvocation_computed = false;
        inStaticContext_computed = false;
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

    public void setBodyDeclList(soot.JastAddJ.List list)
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
        soot.JastAddJ.List list = parent != null && state != null ? getBodyDeclList() : getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void addBodyDeclNoTransform(BodyDecl node)
    {
        soot.JastAddJ.List list = getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void setBodyDecl(BodyDecl node, int i)
    {
        soot.JastAddJ.List list = getBodyDeclList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getBodyDecls()
    {
        return getBodyDeclList();
    }

    public soot.JastAddJ.List getBodyDeclsNoTransform()
    {
        return getBodyDeclListNoTransform();
    }

    public soot.JastAddJ.List getBodyDeclList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(1);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getBodyDeclListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(1);
    }

    public void typeCheck()
    {
        refined_TypeHierarchyCheck_TypeDecl_typeCheck();
        ArrayList list = new ArrayList();
        list.addAll(implementedInterfaces());
label0:
        for(int i = 0; i < list.size(); i++)
        {
            InterfaceDecl decl = (InterfaceDecl)list.get(i);
            if(!(decl instanceof ParInterfaceDecl))
                continue;
            ParInterfaceDecl p = (ParInterfaceDecl)decl;
            Iterator i2 = list.listIterator(i);
            do
            {
                ParInterfaceDecl q;
                do
                {
                    InterfaceDecl decl2;
                    do
                    {
                        if(!i2.hasNext())
                            continue label0;
                        decl2 = (InterfaceDecl)i2.next();
                    } while(!(decl2 instanceof ParInterfaceDecl));
                    q = (ParInterfaceDecl)decl2;
                } while(p == q || p.genericDecl() != q.genericDecl() || p.sameArgument(q));
                error((new StringBuilder()).append(p.genericDecl().name()).append(" cannot be inherited with different arguments: ").append(p.typeName()).append(" and ").append(q.typeName()).toString());
            } while(true);
        }

    }

    public Value emitCastTo(Body b, Expr expr, TypeDecl type)
    {
        if((type instanceof LUBType) || (type instanceof GLBType) || (type instanceof AbstractWildcardType))
        {
            type = typeObject();
        } else
        {
            if(expr.isConstant() && isPrimitive() && type.isReferenceType())
                return boxed().emitBoxingOperation(b, emitConstant(cast(expr.constant())), expr);
            if(expr.isConstant() && !expr.type().isEnumDecl())
                if(type.isPrimitive())
                    return emitConstant(type.cast(expr.constant()));
                else
                    return emitConstant(expr.constant());
        }
        return emitCastTo(b, expr.eval(b), type, ((ASTNode) (expr)));
    }

    private boolean refined_TypeConversion_TypeDecl_assignConversionTo_TypeDecl_Expr(TypeDecl type, Expr expr)
    {
        boolean sourceIsConstant = expr == null ? false : expr.isConstant();
        if(identityConversionTo(type) || wideningConversionTo(type))
            return true;
        return sourceIsConstant && (isInt() || isChar() || isShort() || isByte()) && (type.isByte() || type.isShort() || type.isChar()) && narrowingConversionTo(type) && expr.representableIn(type);
    }

    private boolean refined_TypeConversion_TypeDecl_methodInvocationConversionTo_TypeDecl(TypeDecl type)
    {
        return identityConversionTo(type) || wideningConversionTo(type);
    }

    private boolean refined_TypeConversion_TypeDecl_castingConversionTo_TypeDecl(TypeDecl type)
    {
        return identityConversionTo(type) || wideningConversionTo(type) || narrowingConversionTo(type);
    }

    private SootClass refined_EmitJimple_TypeDecl_getSootClassDecl()
    {
        if(compilationUnit().fromSource())
            return sootClass();
        if(options().verbose())
            System.out.println((new StringBuilder()).append("Loading .class file ").append(jvmName()).toString());
        SootClass sc = Scene.v().loadClass(jvmName(), 2);
        sc.setLibraryClass();
        return sc;
    }

    private Type refined_EmitJimple_TypeDecl_getSootType()
    {
        return getSootClassDecl().getType();
    }

    private SootClass refined_EmitJimple_TypeDecl_sootClass()
    {
        return null;
    }

    public Constant cast(Constant c)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation cast not supported for type ").append(getClass().getName()).toString());
    }

    public Constant plus(Constant c)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation plus not supported for type ").append(getClass().getName()).toString());
    }

    public Constant minus(Constant c)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation minus not supported for type ").append(getClass().getName()).toString());
    }

    public Constant bitNot(Constant c)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation bitNot not supported for type ").append(getClass().getName()).toString());
    }

    public Constant mul(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation mul not supported for type ").append(getClass().getName()).toString());
    }

    public Constant div(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation div not supported for type ").append(getClass().getName()).toString());
    }

    public Constant mod(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation mod not supported for type ").append(getClass().getName()).toString());
    }

    public Constant add(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation add not supported for type ").append(getClass().getName()).toString());
    }

    public Constant sub(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation sub not supported for type ").append(getClass().getName()).toString());
    }

    public Constant lshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation lshift not supported for type ").append(getClass().getName()).toString());
    }

    public Constant rshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation rshift not supported for type ").append(getClass().getName()).toString());
    }

    public Constant urshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation urshift not supported for type ").append(getClass().getName()).toString());
    }

    public Constant andBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation andBitwise not supported for type ").append(getClass().getName()).toString());
    }

    public Constant xorBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation xorBitwise not supported for type ").append(getClass().getName()).toString());
    }

    public Constant orBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation orBitwise not supported for type ").append(getClass().getName()).toString());
    }

    public Constant questionColon(Constant cond, Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation questionColon not supported for type ").append(getClass().getName()).toString());
    }

    public boolean eqIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        System.err.println((new StringBuilder()).append("Evaluation eqIsTrue for unknown type: ").append(getClass().getName()).toString());
        return false;
    }

    public boolean ltIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean leIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean accessibleFromPackage(String packageName)
    {
        Object _parameters = packageName;
        if(accessibleFromPackage_String_values == null)
            accessibleFromPackage_String_values = new HashMap(4);
        if(accessibleFromPackage_String_values.containsKey(_parameters))
            return ((Boolean)accessibleFromPackage_String_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean accessibleFromPackage_String_value = accessibleFromPackage_compute(packageName);
        if(isFinal && num == state().boundariesCrossed)
            accessibleFromPackage_String_values.put(_parameters, Boolean.valueOf(accessibleFromPackage_String_value));
        return accessibleFromPackage_String_value;
    }

    private boolean accessibleFromPackage_compute(String packageName)
    {
        return !isPrivate() && (isPublic() || hostPackage().equals(packageName));
    }

    public boolean accessibleFromExtend(TypeDecl type)
    {
        Object _parameters = type;
        if(accessibleFromExtend_TypeDecl_values == null)
            accessibleFromExtend_TypeDecl_values = new HashMap(4);
        if(accessibleFromExtend_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)accessibleFromExtend_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean accessibleFromExtend_TypeDecl_value = accessibleFromExtend_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            accessibleFromExtend_TypeDecl_values.put(_parameters, Boolean.valueOf(accessibleFromExtend_TypeDecl_value));
        return accessibleFromExtend_TypeDecl_value;
    }

    private boolean accessibleFromExtend_compute(TypeDecl type)
    {
        if(type == this)
            return true;
        if(isInnerType() && !enclosingType().accessibleFrom(type))
            return false;
        if(isPublic())
            return true;
        if(isProtected())
        {
            if(hostPackage().equals(type.hostPackage()))
                return true;
            return type.isNestedType() && type.enclosingType().withinBodyThatSubclasses(enclosingType()) != null;
        }
        if(isPrivate())
            return topLevelType() == type.topLevelType();
        else
            return hostPackage().equals(type.hostPackage());
    }

    public boolean accessibleFrom(TypeDecl type)
    {
        Object _parameters = type;
        if(accessibleFrom_TypeDecl_values == null)
            accessibleFrom_TypeDecl_values = new HashMap(4);
        if(accessibleFrom_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)accessibleFrom_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean accessibleFrom_TypeDecl_value = accessibleFrom_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            accessibleFrom_TypeDecl_values.put(_parameters, Boolean.valueOf(accessibleFrom_TypeDecl_value));
        return accessibleFrom_TypeDecl_value;
    }

    private boolean accessibleFrom_compute(TypeDecl type)
    {
        if(type == this)
            return true;
        if(isInnerType() && !enclosingType().accessibleFrom(type))
            return false;
        if(isPublic())
            return true;
        if(isProtected())
        {
            if(hostPackage().equals(type.hostPackage()))
                return true;
            if(isMemberType())
            {
                TypeDecl typeDecl;
                for(typeDecl = type; typeDecl != null && !typeDecl.instanceOf(enclosingType()); typeDecl = typeDecl.enclosingType());
                if(typeDecl != null)
                    return true;
            }
            return false;
        }
        if(isPrivate())
            return topLevelType() == type.topLevelType();
        else
            return hostPackage().equals(type.hostPackage());
    }

    public int dimension()
    {
        if(dimension_computed)
            return dimension_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        dimension_value = dimension_compute();
        if(isFinal && num == state().boundariesCrossed)
            dimension_computed = true;
        return dimension_value;
    }

    private int dimension_compute()
    {
        return 0;
    }

    public TypeDecl elementType()
    {
        if(elementType_computed)
            return elementType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        elementType_value = elementType_compute();
        if(isFinal && num == state().boundariesCrossed)
            elementType_computed = true;
        return elementType_value;
    }

    private TypeDecl elementType_compute()
    {
        return this;
    }

    public TypeDecl arrayType()
    {
        if(arrayType_computed)
        {
            return arrayType_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            arrayType_value = arrayType_compute();
            arrayType_value.setParent(this);
            arrayType_value.is$Final = true;
            arrayType_computed = true;
            return arrayType_value;
        }
    }

    private TypeDecl arrayType_compute()
    {
        String name = (new StringBuilder()).append(name()).append("[]").toString();
        soot.JastAddJ.List body = new soot.JastAddJ.List();
        body.add(new FieldDeclaration(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("public")).add(new soot.JastAddJ.Modifier("final"))), new PrimitiveTypeAccess("int"), "length", new Opt()));
        MethodDecl clone = null;
        TypeDecl typeObject = typeObject();
        for(int i = 0; clone == null && i < typeObject.getNumBodyDecl(); i++)
        {
            if(!(typeObject.getBodyDecl(i) instanceof MethodDecl))
                continue;
            MethodDecl m = (MethodDecl)typeObject.getBodyDecl(i);
            if(m.name().equals("clone"))
                clone = m;
        }

        if(clone != null)
            body.add(new MethodDeclSubstituted(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("public"))), new ArrayTypeAccess(createQualifiedAccess()), "clone", new soot.JastAddJ.List(), new soot.JastAddJ.List(), new Opt(new Block()), (MethodDecl)typeObject().memberMethods("clone").iterator().next()));
        TypeDecl typeDecl = new ArrayDecl(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("public"))), name, new Opt(typeObject().createQualifiedAccess()), (new soot.JastAddJ.List()).add(typeCloneable().createQualifiedAccess()).add(typeSerializable().createQualifiedAccess()), body);
        return typeDecl;
    }

    public int size()
    {
        ASTNode.State state = state();
        return 1;
    }

    public boolean isEmpty()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean contains(Object o)
    {
        ASTNode.State state = state();
        return this == o;
    }

    public boolean isException()
    {
        if(isException_computed)
            return isException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isException_value = isException_compute();
        if(isFinal && num == state().boundariesCrossed)
            isException_computed = true;
        return isException_value;
    }

    private boolean isException_compute()
    {
        return instanceOf(typeException());
    }

    public boolean isCheckedException()
    {
        if(isCheckedException_computed)
            return isCheckedException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isCheckedException_value = isCheckedException_compute();
        if(isFinal && num == state().boundariesCrossed)
            isCheckedException_computed = true;
        return isCheckedException_value;
    }

    private boolean isCheckedException_compute()
    {
        return isException() && (instanceOf(typeRuntimeException()) || instanceOf(typeError()));
    }

    public boolean isUncheckedException()
    {
        if(isUncheckedException_computed)
            return isUncheckedException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isUncheckedException_value = isUncheckedException_compute();
        if(isFinal && num == state().boundariesCrossed)
            isUncheckedException_computed = true;
        return isUncheckedException_value;
    }

    private boolean isUncheckedException_compute()
    {
        return isException() && !isCheckedException();
    }

    public boolean mayCatch(TypeDecl thrownType)
    {
        Object _parameters = thrownType;
        if(mayCatch_TypeDecl_values == null)
            mayCatch_TypeDecl_values = new HashMap(4);
        if(mayCatch_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)mayCatch_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean mayCatch_TypeDecl_value = mayCatch_compute(thrownType);
        if(isFinal && num == state().boundariesCrossed)
            mayCatch_TypeDecl_values.put(_parameters, Boolean.valueOf(mayCatch_TypeDecl_value));
        return mayCatch_TypeDecl_value;
    }

    private boolean mayCatch_compute(TypeDecl thrownType)
    {
        return thrownType.instanceOf(this) || instanceOf(thrownType);
    }

    public Collection lookupSuperConstructor()
    {
        ASTNode.State state = state();
        return Collections.EMPTY_LIST;
    }

    public Collection constructors()
    {
        if(constructors_computed)
            return constructors_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        constructors_value = constructors_compute();
        if(isFinal && num == state().boundariesCrossed)
            constructors_computed = true;
        return constructors_value;
    }

    private Collection constructors_compute()
    {
        Collection c = new ArrayList();
        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i) instanceof ConstructorDecl)
                c.add(getBodyDecl(i));

        return c;
    }

    public Collection unqualifiedLookupMethod(String name)
    {
        Object _parameters = name;
        if(unqualifiedLookupMethod_String_values == null)
            unqualifiedLookupMethod_String_values = new HashMap(4);
        if(unqualifiedLookupMethod_String_values.containsKey(_parameters))
            return (Collection)unqualifiedLookupMethod_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Collection unqualifiedLookupMethod_String_value = unqualifiedLookupMethod_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            unqualifiedLookupMethod_String_values.put(_parameters, unqualifiedLookupMethod_String_value);
        return unqualifiedLookupMethod_String_value;
    }

    private Collection unqualifiedLookupMethod_compute(String name)
    {
        Collection c = memberMethods(name);
        if(!c.isEmpty())
            return c;
        if(isInnerType())
            return lookupMethod(name);
        else
            return removeInstanceMethods(lookupMethod(name));
    }

    public Collection memberMethods(String name)
    {
        ASTNode.State state = state();
        Collection c = (Collection)methodsNameMap().get(name);
        if(c != null)
            return c;
        else
            return Collections.EMPTY_LIST;
    }

    public HashMap methodsNameMap()
    {
        if(methodsNameMap_computed)
            return methodsNameMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        methodsNameMap_value = methodsNameMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            methodsNameMap_computed = true;
        return methodsNameMap_value;
    }

    private HashMap methodsNameMap_compute()
    {
        HashMap map = new HashMap();
        MethodDecl m;
        ArrayList list;
        for(Iterator iter = methodsIterator(); iter.hasNext(); list.add(m))
        {
            m = (MethodDecl)iter.next();
            list = (ArrayList)map.get(m.name());
            if(list == null)
            {
                list = new ArrayList(4);
                map.put(m.name(), list);
            }
        }

        return map;
    }

    public SimpleSet localMethodsSignature(String signature)
    {
        ASTNode.State state = state();
        SimpleSet set = (SimpleSet)localMethodsSignatureMap().get(signature);
        if(set != null)
            return set;
        else
            return SimpleSet.emptySet;
    }

    public HashMap localMethodsSignatureMap()
    {
        if(localMethodsSignatureMap_computed)
            return localMethodsSignatureMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        localMethodsSignatureMap_value = localMethodsSignatureMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            localMethodsSignatureMap_computed = true;
        return localMethodsSignatureMap_value;
    }

    private HashMap localMethodsSignatureMap_compute()
    {
        HashMap map = new HashMap(getNumBodyDecl());
        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i) instanceof MethodDecl)
            {
                MethodDecl decl = (MethodDecl)getBodyDecl(i);
                map.put(decl.signature(), decl);
            }

        return map;
    }

    public SimpleSet methodsSignature(String signature)
    {
        ASTNode.State state = state();
        SimpleSet set = (SimpleSet)methodsSignatureMap().get(signature);
        if(set != null)
            return set;
        else
            return SimpleSet.emptySet;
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
        return localMethodsSignatureMap();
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
        return SimpleSet.emptySet;
    }

    public boolean hasType(String name)
    {
        ASTNode.State state = state();
        return !memberTypes(name).isEmpty();
    }

    public SimpleSet localTypeDecls(String name)
    {
        Object _parameters = name;
        if(localTypeDecls_String_values == null)
            localTypeDecls_String_values = new HashMap(4);
        if(localTypeDecls_String_values.containsKey(_parameters))
            return (SimpleSet)localTypeDecls_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet localTypeDecls_String_value = localTypeDecls_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localTypeDecls_String_values.put(_parameters, localTypeDecls_String_value);
        return localTypeDecls_String_value;
    }

    private SimpleSet localTypeDecls_compute(String name)
    {
        SimpleSet set = SimpleSet.emptySet;
        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i).declaresType(name))
                set = set.add(getBodyDecl(i).type(name));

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
        return SimpleSet.emptySet;
    }

    public SimpleSet localFields(String name)
    {
        Object _parameters = name;
        if(localFields_String_values == null)
            localFields_String_values = new HashMap(4);
        if(localFields_String_values.containsKey(_parameters))
            return (SimpleSet)localFields_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet localFields_String_value = localFields_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localFields_String_values.put(_parameters, localFields_String_value);
        return localFields_String_value;
    }

    private SimpleSet localFields_compute(String name)
    {
        return localFieldsMap().containsKey(name) ? (SimpleSet)localFieldsMap().get(name) : SimpleSet.emptySet;
    }

    public HashMap localFieldsMap()
    {
        if(localFieldsMap_computed)
            return localFieldsMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        localFieldsMap_value = localFieldsMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            localFieldsMap_computed = true;
        return localFieldsMap_value;
    }

    private HashMap localFieldsMap_compute()
    {
        HashMap map = new HashMap();
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(!(getBodyDecl(i) instanceof FieldDeclaration))
                continue;
            FieldDeclaration decl = (FieldDeclaration)getBodyDecl(i);
            SimpleSet fields = (SimpleSet)map.get(decl.name());
            if(fields == null)
                fields = SimpleSet.emptySet;
            fields = fields.add(decl);
            map.put(decl.name(), fields);
        }

        return map;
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
        return localFieldsMap();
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
        return localFields(name);
    }

    public boolean hasAbstract()
    {
        if(hasAbstract_computed)
            return hasAbstract_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        hasAbstract_value = hasAbstract_compute();
        if(isFinal && num == state().boundariesCrossed)
            hasAbstract_computed = true;
        return hasAbstract_value;
    }

    private boolean hasAbstract_compute()
    {
        return false;
    }

    public Collection unimplementedMethods()
    {
        if(unimplementedMethods_computed)
            return unimplementedMethods_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unimplementedMethods_value = unimplementedMethods_compute();
        if(isFinal && num == state().boundariesCrossed)
            unimplementedMethods_computed = true;
        return unimplementedMethods_value;
    }

    private Collection unimplementedMethods_compute()
    {
        return Collections.EMPTY_LIST;
    }

    public boolean isPublic()
    {
        if(isPublic_computed)
            return isPublic_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isPublic_value = isPublic_compute();
        if(isFinal && num == state().boundariesCrossed)
            isPublic_computed = true;
        return isPublic_value;
    }

    private boolean isPublic_compute()
    {
        return getModifiers().isPublic() || isMemberType() && enclosingType().isInterfaceDecl();
    }

    public boolean isPrivate()
    {
        ASTNode.State state = state();
        return getModifiers().isPrivate();
    }

    public boolean isProtected()
    {
        ASTNode.State state = state();
        return getModifiers().isProtected();
    }

    public boolean isAbstract()
    {
        ASTNode.State state = state();
        return getModifiers().isAbstract();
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
        return getModifiers().isStatic() || isMemberType() && enclosingType().isInterfaceDecl();
    }

    public boolean isFinal()
    {
        ASTNode.State state = state();
        return getModifiers().isFinal();
    }

    public boolean isStrictfp()
    {
        ASTNode.State state = state();
        return getModifiers().isStrictfp();
    }

    public boolean isSynthetic()
    {
        ASTNode.State state = state();
        return getModifiers().isSynthetic();
    }

    public boolean hasEnclosingTypeDecl(String name)
    {
        ASTNode.State state = state();
        TypeDecl enclosingType = enclosingType();
        if(enclosingType != null)
            return enclosingType.name().equals(name) || enclosingType.hasEnclosingTypeDecl(name);
        else
            return false;
    }

    public boolean assignableToInt()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean addsIndentationLevel()
    {
        ASTNode.State state = state();
        return true;
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public String fullName()
    {
        if(fullName_computed)
            return fullName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        fullName_value = fullName_compute();
        if(isFinal && num == state().boundariesCrossed)
            fullName_computed = true;
        return fullName_value;
    }

    private String fullName_compute()
    {
        if(isNestedType())
            return (new StringBuilder()).append(enclosingType().fullName()).append(".").append(name()).toString();
        String packageName = packageName();
        if(packageName.equals(""))
            return name();
        else
            return (new StringBuilder()).append(packageName).append(".").append(name()).toString();
    }

    public String typeName()
    {
        if(typeName_computed)
            return typeName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeName_value = typeName_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeName_computed = true;
        return typeName_value;
    }

    private String typeName_compute()
    {
        if(isNestedType())
            return (new StringBuilder()).append(enclosingType().typeName()).append(".").append(name()).toString();
        String packageName = packageName();
        if(packageName.equals("") || packageName.equals("@primitive"))
            return name();
        else
            return (new StringBuilder()).append(packageName).append(".").append(name()).toString();
    }

    public boolean identityConversionTo(TypeDecl type)
    {
        ASTNode.State state = state();
        return this == type;
    }

    public boolean wideningConversionTo(TypeDecl type)
    {
        ASTNode.State state = state();
        return instanceOf(type);
    }

    public boolean narrowingConversionTo(TypeDecl type)
    {
        Object _parameters = type;
        if(narrowingConversionTo_TypeDecl_values == null)
            narrowingConversionTo_TypeDecl_values = new HashMap(4);
        if(narrowingConversionTo_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)narrowingConversionTo_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean narrowingConversionTo_TypeDecl_value = narrowingConversionTo_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            narrowingConversionTo_TypeDecl_values.put(_parameters, Boolean.valueOf(narrowingConversionTo_TypeDecl_value));
        return narrowingConversionTo_TypeDecl_value;
    }

    private boolean narrowingConversionTo_compute(TypeDecl type)
    {
        return instanceOf(type);
    }

    public boolean stringConversion()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean assignConversionTo(TypeDecl type, Expr expr)
    {
        ASTNode.State state = state();
        if(refined_TypeConversion_TypeDecl_assignConversionTo_TypeDecl_Expr(type, expr))
            return true;
        boolean canBoxThis = this instanceof PrimitiveType;
        boolean canBoxType = type instanceof PrimitiveType;
        boolean canUnboxThis = !unboxed().isUnknown();
        boolean canUnboxType = !type.unboxed().isUnknown();
        TypeDecl t = canUnboxThis || !canUnboxType ? type : type.unboxed();
        boolean sourceIsConstant = expr == null ? false : expr.isConstant();
        if(sourceIsConstant && (isInt() || isChar() || isShort() || isByte()) && (t.isByte() || t.isShort() || t.isChar()) && narrowingConversionTo(t) && expr.representableIn(t))
            return true;
        if(canBoxThis && !canBoxType && boxed().wideningConversionTo(type))
            return true;
        return canUnboxThis && !canUnboxType && unboxed().wideningConversionTo(type);
    }

    public boolean methodInvocationConversionTo(TypeDecl type)
    {
        Object _parameters = type;
        if(methodInvocationConversionTo_TypeDecl_values == null)
            methodInvocationConversionTo_TypeDecl_values = new HashMap(4);
        if(methodInvocationConversionTo_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)methodInvocationConversionTo_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean methodInvocationConversionTo_TypeDecl_value = methodInvocationConversionTo_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            methodInvocationConversionTo_TypeDecl_values.put(_parameters, Boolean.valueOf(methodInvocationConversionTo_TypeDecl_value));
        return methodInvocationConversionTo_TypeDecl_value;
    }

    private boolean methodInvocationConversionTo_compute(TypeDecl type)
    {
        if(refined_TypeConversion_TypeDecl_methodInvocationConversionTo_TypeDecl(type))
            return true;
        boolean canBoxThis = this instanceof PrimitiveType;
        boolean canBoxType = type instanceof PrimitiveType;
        boolean canUnboxThis = !unboxed().isUnknown();
        boolean canUnboxType = !type.unboxed().isUnknown();
        if(canBoxThis && !canBoxType)
            return boxed().wideningConversionTo(type);
        if(canUnboxThis && !canUnboxType)
            return unboxed().wideningConversionTo(type);
        else
            return false;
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
        if(refined_TypeConversion_TypeDecl_castingConversionTo_TypeDecl(type))
            return true;
        boolean canBoxThis = this instanceof PrimitiveType;
        boolean canBoxType = type instanceof PrimitiveType;
        boolean canUnboxThis = !unboxed().isUnknown();
        boolean canUnboxType = !type.unboxed().isUnknown();
        if(canBoxThis && !canBoxType)
            return boxed().wideningConversionTo(type);
        if(canUnboxThis && !canUnboxType)
            return unboxed().wideningConversionTo(type);
        else
            return false;
    }

    public TypeDecl unaryNumericPromotion()
    {
        ASTNode.State state = state();
        return this;
    }

    public TypeDecl binaryNumericPromotion(TypeDecl type)
    {
        ASTNode.State state = state();
        return unknownType();
    }

    public boolean isReferenceType()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isPrimitiveType()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isNumericType()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isIntegralType()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isBoolean()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isByte()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isChar()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isShort()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isInt()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isFloat()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isLong()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isDouble()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isVoid()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isNull()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isClassDecl()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isInterfaceDecl()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isArrayDecl()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isPrimitive()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isString()
    {
        if(isString_computed)
            return isString_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isString_value = isString_compute();
        if(isFinal && num == state().boundariesCrossed)
            isString_computed = true;
        return isString_value;
    }

    private boolean isString_compute()
    {
        return false;
    }

    public boolean isObject()
    {
        if(isObject_computed)
            return isObject_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isObject_value = isObject_compute();
        if(isFinal && num == state().boundariesCrossed)
            isObject_computed = true;
        return isObject_value;
    }

    private boolean isObject_compute()
    {
        return false;
    }

    public boolean isUnknown()
    {
        ASTNode.State state = state();
        return false;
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
        return type == this;
    }

    public boolean isSupertypeOfInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return type == this;
    }

    public boolean isSupertypeOfArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        return this == type;
    }

    public boolean isSupertypeOfPrimitiveType(PrimitiveType type)
    {
        ASTNode.State state = state();
        return type == this;
    }

    public boolean isSupertypeOfNullType(NullType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isSupertypeOfVoidType(soot.JastAddJ.VoidType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl topLevelType()
    {
        ASTNode.State state = state();
        if(isTopLevelType())
            return this;
        else
            return enclosingType().topLevelType();
    }

    public boolean isTopLevelType()
    {
        ASTNode.State state = state();
        return !isNestedType();
    }

    public boolean isInnerClass()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isInnerType()
    {
        ASTNode.State state = state();
        return (isLocalClass() || isAnonymous() || isMemberType() && !isStatic()) && !inStaticContext();
    }

    public boolean isInnerTypeOf(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        return typeDecl == this || isInnerType() && enclosingType().isInnerTypeOf(typeDecl);
    }

    public TypeDecl withinBodyThatSubclasses(TypeDecl type)
    {
        ASTNode.State state = state();
        if(instanceOf(type))
            return this;
        if(!isTopLevelType())
            return enclosingType().withinBodyThatSubclasses(type);
        else
            return null;
    }

    public boolean encloses(TypeDecl type)
    {
        ASTNode.State state = state();
        return type.enclosedBy(this);
    }

    public boolean enclosedBy(TypeDecl type)
    {
        ASTNode.State state = state();
        if(this == type)
            return true;
        if(isTopLevelType())
            return false;
        else
            return enclosingType().enclosedBy(type);
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        return this;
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
        return false;
    }

    public boolean isValidAnnotationMethodReturnType()
    {
        ASTNode.State state = state();
        return false;
    }

    public Annotation annotation(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        return getModifiers().annotation(typeDecl);
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSuppressWarnings(s);
    }

    public boolean isDeprecated()
    {
        ASTNode.State state = state();
        return getModifiers().hasDeprecatedAnnotation();
    }

    public boolean commensurateWith(ElementValue value)
    {
        ASTNode.State state = state();
        return value.commensurateWithTypeDecl(this);
    }

    public boolean isAnnotationDecl()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean boxingConversionTo(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl boxed()
    {
        if(boxed_computed)
            return boxed_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boxed_value = boxed_compute();
        if(isFinal && num == state().boundariesCrossed)
            boxed_computed = true;
        return boxed_value;
    }

    private TypeDecl boxed_compute()
    {
        return unknownType();
    }

    public boolean unboxingConversionTo(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl unboxed()
    {
        if(unboxed_computed)
            return unboxed_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unboxed_value = unboxed_compute();
        if(isFinal && num == state().boundariesCrossed)
            unboxed_computed = true;
        return unboxed_value;
    }

    private TypeDecl unboxed_compute()
    {
        return unknownType();
    }

    public boolean isIterable()
    {
        if(isIterable_computed)
            return isIterable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isIterable_value = isIterable_compute();
        if(isFinal && num == state().boundariesCrossed)
            isIterable_computed = true;
        return isIterable_value;
    }

    private boolean isIterable_compute()
    {
        return instanceOf(lookupType("java.lang", "Iterable"));
    }

    public boolean isEnumDecl()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isUnboxedPrimitive()
    {
        ASTNode.State state = state();
        return (this instanceof PrimitiveType) && isPrimitive();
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
        return false;
    }

    public boolean isGenericType()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isParameterizedType()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isRawType()
    {
        ASTNode.State state = state();
        return isNestedType() && enclosingType().isRawType();
    }

    public TypeDecl erasure()
    {
        if(erasure_computed)
            return erasure_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        erasure_value = erasure_compute();
        if(isFinal && num == state().boundariesCrossed)
            erasure_computed = true;
        return erasure_value;
    }

    private TypeDecl erasure_compute()
    {
        if(isAnonymous() || isLocalClass())
            return this;
        if(!isNestedType())
            return this;
        else
            return extractSingleType(enclosingType().erasure().memberTypes(name()));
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
        return new HashSet();
    }

    public boolean sameSignature(Access a)
    {
        ASTNode.State state = state();
        if(a instanceof ParTypeAccess)
            return false;
        if(a instanceof AbstractWildcard)
            return false;
        else
            return this == a.type();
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
        return isNestedType() && enclosingType().usesTypeVariable();
    }

    public TypeDecl original()
    {
        ASTNode.State state = state();
        return this;
    }

    public TypeDecl asWildcardExtends()
    {
        ASTNode.State state = state();
        return lookupWildcardExtends(this);
    }

    public TypeDecl asWildcardSuper()
    {
        ASTNode.State state = state();
        return lookupWildcardSuper(this);
    }

    public TypeDecl sourceTypeDecl()
    {
        if(sourceTypeDecl_computed)
            return sourceTypeDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceTypeDecl_value = sourceTypeDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceTypeDecl_computed = true;
        return sourceTypeDecl_value;
    }

    private TypeDecl sourceTypeDecl_compute()
    {
        return this;
    }

    public boolean isTypeVariable()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean supertypeGenericClassDecl(GenericClassDecl type)
    {
        ASTNode.State state = state();
        return supertypeClassDecl(type);
    }

    public boolean supertypeGenericInterfaceDecl(GenericInterfaceDecl type)
    {
        ASTNode.State state = state();
        return this == type || supertypeInterfaceDecl(type);
    }

    public boolean supertypeRawClassDecl(RawClassDecl type)
    {
        ASTNode.State state = state();
        return supertypeParClassDecl(type);
    }

    public boolean supertypeRawInterfaceDecl(RawInterfaceDecl type)
    {
        ASTNode.State state = state();
        return supertypeParInterfaceDecl(type);
    }

    public boolean supertypeWildcard(WildcardType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean supertypeWildcardExtends(WildcardExtendsType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean supertypeWildcardSuper(WildcardSuperType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isWildcard()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean supertypeParClassDecl(ParClassDecl type)
    {
        ASTNode.State state = state();
        return supertypeClassDecl(type);
    }

    public boolean supertypeParInterfaceDecl(ParInterfaceDecl type)
    {
        ASTNode.State state = state();
        return supertypeInterfaceDecl(type);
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
            return subtype(((WildcardExtendsType)type).extendsType());
        if(type instanceof WildcardSuperType)
            return ((WildcardSuperType)type).superType().subtype(this);
        if(type instanceof TypeVariable)
            return subtype(type);
        else
            return sameStructure(type);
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
        return t == this;
    }

    public boolean supertypeTypeVariable(TypeVariable type)
    {
        ASTNode.State state = state();
        if(type == this)
            return true;
        for(int i = 0; i < type.getNumTypeBound(); i++)
            if(type.getTypeBound(i).type().subtype(this))
                return true;

        return false;
    }

    public boolean supertypeLUBType(LUBType type)
    {
        ASTNode.State state = state();
        for(int i = 0; i < type.getNumTypeBound(); i++)
            if(!type.getTypeBound(i).type().subtype(this))
                return false;

        return true;
    }

    public boolean supertypeGLBType(GLBType type)
    {
        ASTNode.State state = state();
        for(int i = 0; i < type.getNumTypeBound(); i++)
            if(type.getTypeBound(i).type().subtype(this))
                return true;

        return false;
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
        return type == this;
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return type == this;
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return type == this;
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        return this == type;
    }

    public boolean supertypePrimitiveType(PrimitiveType type)
    {
        ASTNode.State state = state();
        return type == this;
    }

    public boolean supertypeNullType(NullType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean supertypeVoidType(soot.JastAddJ.VoidType type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean supertypeClassDeclSubstituted(ClassDeclSubstituted type)
    {
        ASTNode.State state = state();
        return type.original() == this || supertypeClassDecl(type);
    }

    public boolean supertypeInterfaceDeclSubstituted(InterfaceDeclSubstituted type)
    {
        ASTNode.State state = state();
        return type.original() == this || supertypeInterfaceDecl(type);
    }

    public boolean supertypeGenericClassDeclSubstituted(GenericClassDeclSubstituted type)
    {
        ASTNode.State state = state();
        return type.original() == this || supertypeGenericClassDecl(type);
    }

    public boolean supertypeGenericInterfaceDeclSubstituted(GenericInterfaceDeclSubstituted type)
    {
        ASTNode.State state = state();
        return type.original() == this || supertypeGenericInterfaceDecl(type);
    }

    public TypeDecl stringPromotion()
    {
        ASTNode.State state = state();
        return this;
    }

    public MethodDecl methodWithArgs(String name, TypeDecl args[])
    {
        ASTNode.State state = state();
        Iterator iter = memberMethods(name).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(m.getNumParameter() == args.length)
            {
                int i = 0;
                while(i < args.length) 
                {
                    if(m.getParameter(i).type() == args[i])
                        return m;
                    i++;
                }
            }
        } while(true);
        return null;
    }

    public Collection enclosingVariables()
    {
        if(enclosingVariables_computed)
            return enclosingVariables_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        enclosingVariables_value = enclosingVariables_compute();
        if(isFinal && num == state().boundariesCrossed)
            enclosingVariables_computed = true;
        return enclosingVariables_value;
    }

    private Collection enclosingVariables_compute()
    {
        HashSet set = new HashSet();
        for(TypeDecl e = this; e != null; e = e.enclosingType())
            if(e.isLocalClass() || e.isAnonymous())
                collectEnclosingVariables(set, e.enclosingType());

        if(isClassDecl())
        {
            ClassDecl classDecl = (ClassDecl)this;
            if(classDecl.isNestedType() && classDecl.hasSuperclass())
                set.addAll(classDecl.superclass().enclosingVariables());
        }
        return set;
    }

    public boolean isAnonymousInNonStaticContext()
    {
        ASTNode.State state = state();
        return isAnonymous() && !((ClassInstanceExpr)getParent().getParent()).unqualifiedScope().inStaticContext() && (!inExplicitConstructorInvocation() || enclosingBodyDecl().hostType().isInnerType());
    }

    public boolean needsEnclosing()
    {
        ASTNode.State state = state();
        if(isAnonymous())
            return isAnonymousInNonStaticContext();
        if(isLocalClass())
            return !inStaticContext();
        return isInnerType();
    }

    public boolean needsSuperEnclosing()
    {
        ASTNode.State state = state();
        if(!isAnonymous())
            return false;
        TypeDecl superClass = ((ClassDecl)this).superclass();
        if(superClass.isLocalClass())
            return !superClass.inStaticContext();
        if(superClass.isInnerType())
            return true;
        return !needsEnclosing() || enclosing() != superEnclosing() ? false : false;
    }

    public TypeDecl enclosing()
    {
        ASTNode.State state = state();
        if(!needsEnclosing())
            return null;
        TypeDecl typeDecl = enclosingType();
        if(isAnonymous() && inExplicitConstructorInvocation())
            typeDecl = typeDecl.enclosingType();
        return typeDecl;
    }

    public TypeDecl superEnclosing()
    {
        ASTNode.State state = state();
        return null;
    }

    public int uniqueIndex()
    {
        if(uniqueIndex_computed)
            return uniqueIndex_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        uniqueIndex_value = uniqueIndex_compute();
        if(isFinal && num == state().boundariesCrossed)
            uniqueIndex_computed = true;
        return uniqueIndex_value;
    }

    private int uniqueIndex_compute()
    {
        return topLevelType().uniqueIndexCounter++;
    }

    public String jvmName()
    {
        if(jvmName_computed)
            return jvmName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        jvmName_value = jvmName_compute();
        if(isFinal && num == state().boundariesCrossed)
            jvmName_computed = true;
        return jvmName_value;
    }

    private String jvmName_compute()
    {
        throw new Error((new StringBuilder()).append("Jvm name only supported for reference types and not ").append(getClass().getName()).toString());
    }

    public String primitiveClassName()
    {
        ASTNode.State state = state();
        throw new Error((new StringBuilder()).append("primitiveClassName not supported for ").append(name()).append(" of type ").append(getClass().getName()).toString());
    }

    public String referenceClassFieldName()
    {
        ASTNode.State state = state();
        throw new Error((new StringBuilder()).append("referenceClassFieldName not supported for ").append(name()).append(" of type ").append(getClass().getName()).toString());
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
        if(erasure() != this)
            return erasure().getSootClassDecl();
        if(compilationUnit().fromSource())
            return sootClass();
        if(options().verbose())
            System.out.println((new StringBuilder()).append("Loading .class file ").append(jvmName()).toString());
        return SootResolver.v().makeClassRef(jvmName());
    }

    public Type getSootType()
    {
        if(getSootType_computed)
            return getSootType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSootType_value = getSootType_compute();
        if(isFinal && num == state().boundariesCrossed)
            getSootType_computed = true;
        return getSootType_value;
    }

    private Type getSootType_compute()
    {
        return RefType.v(erasure().jvmName());
    }

    public RefType sootRef()
    {
        ASTNode.State state = state();
        return (RefType)getSootType();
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
        return erasure() == this ? refined_EmitJimple_TypeDecl_sootClass() : erasure().sootClass();
    }

    public String sourceNameWithoutPath()
    {
        ASTNode.State state = state();
        String s = sourceFile();
        return s == null ? "Unknown" : s.substring(s.lastIndexOf(File.separatorChar) + 1);
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        int result = 0;
        if(isNestedType())
        {
            result |= 1;
        } else
        {
            if(isPublic())
                result |= 1;
            if(isProtected())
                result |= 4;
            if(isPrivate())
                result |= 2;
        }
        if(isFinal())
            result |= 0x10;
        if(isStatic())
            result |= 8;
        if(isAbstract())
            result |= 0x400;
        return result;
    }

    public boolean needsClinit()
    {
        if(needsClinit_computed)
            return needsClinit_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        needsClinit_value = needsClinit_compute();
        if(isFinal && num == state().boundariesCrossed)
            needsClinit_computed = true;
        return needsClinit_value;
    }

    private boolean needsClinit_compute()
    {
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            BodyDecl b = getBodyDecl(i);
            if(b instanceof FieldDeclaration)
            {
                FieldDeclaration f = (FieldDeclaration)b;
                if(f.isStatic() && f.hasInit() && f.generate())
                    return true;
                continue;
            }
            if((b instanceof StaticInitializer) && b.generate())
                return true;
        }

        return false;
    }

    public Collection innerClassesAttributeEntries()
    {
        if(innerClassesAttributeEntries_computed)
            return innerClassesAttributeEntries_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        innerClassesAttributeEntries_value = innerClassesAttributeEntries_compute();
        if(isFinal && num == state().boundariesCrossed)
            innerClassesAttributeEntries_computed = true;
        return innerClassesAttributeEntries_value;
    }

    private Collection innerClassesAttributeEntries_compute()
    {
        HashSet list = new HashSet();
        if(isNestedType())
            list.add(this);
        for(Iterator iter = nestedTypes().iterator(); iter.hasNext(); list.add(iter.next()));
        for(Iterator iter = usedNestedTypes().iterator(); iter.hasNext(); list.add(iter.next()));
        return list;
    }

    public SootField getSootField(String name, TypeDecl type)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(name);
        _parameters.add(type);
        if(getSootField_String_TypeDecl_values == null)
            getSootField_String_TypeDecl_values = new HashMap(4);
        if(getSootField_String_TypeDecl_values.containsKey(_parameters))
            return (SootField)getSootField_String_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SootField getSootField_String_TypeDecl_value = getSootField_compute(name, type);
        if(isFinal && num == state().boundariesCrossed)
            getSootField_String_TypeDecl_values.put(_parameters, getSootField_String_TypeDecl_value);
        return getSootField_String_TypeDecl_value;
    }

    private SootField getSootField_compute(String name, TypeDecl type)
    {
        SootField f = Scene.v().makeSootField(name, type.getSootType(), 0);
        getSootClassDecl().addField(f);
        return f;
    }

    public int variableSize()
    {
        ASTNode.State state = state();
        return 1;
    }

    public String typeDescriptor()
    {
        ASTNode.State state = state();
        return jvmName();
    }

    public MethodDecl createEnumMethod(TypeDecl enumDecl)
    {
        Object _parameters = enumDecl;
        if(createEnumMethod_TypeDecl_values == null)
            createEnumMethod_TypeDecl_values = new HashMap(4);
        if(createEnumMethod_TypeDecl_values.containsKey(_parameters))
            return (MethodDecl)createEnumMethod_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        MethodDecl createEnumMethod_TypeDecl_value = createEnumMethod_compute(enumDecl);
        if(isFinal && num == state().boundariesCrossed)
            createEnumMethod_TypeDecl_values.put(_parameters, createEnumMethod_TypeDecl_value);
        return createEnumMethod_TypeDecl_value;
    }

    private MethodDecl createEnumMethod_compute(TypeDecl enumDecl)
    {
        MethodDecl m = new MethodDecl(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("static")).add(new soot.JastAddJ.Modifier("final")).add(new soot.JastAddJ.Modifier("private"))), typeInt().arrayType().createQualifiedAccess(), (new StringBuilder()).append("$SwitchMap$").append(enumDecl.fullName().replace('.', '$')).toString(), new soot.JastAddJ.List(), new soot.JastAddJ.List(), new Opt(new Block((new soot.JastAddJ.List()).add(new IfStmt(new EQExpr(createEnumArray(enumDecl).createBoundFieldAccess(), new NullLiteral("null")), AssignExpr.asStmt(createEnumArray(enumDecl).createBoundFieldAccess(), new ArrayCreationExpr(new ArrayTypeWithSizeAccess(typeInt().createQualifiedAccess(), enumDecl.createQualifiedAccess().qualifiesAccess(new MethodAccess("values", new soot.JastAddJ.List())).qualifiesAccess(new VarAccess("length"))), new Opt())), new Opt())).add(new ReturnStmt(createEnumArray(enumDecl).createBoundFieldAccess())))));
        getBodyDeclList().insertChild(m, 1);
        return (MethodDecl)getBodyDeclList().getChild(1);
    }

    public int createEnumIndex(EnumConstant e)
    {
        Object _parameters = e;
        if(createEnumIndex_EnumConstant_values == null)
            createEnumIndex_EnumConstant_values = new HashMap(4);
        if(createEnumIndex_EnumConstant_values.containsKey(_parameters))
            return ((Integer)createEnumIndex_EnumConstant_values.get(_parameters)).intValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        int createEnumIndex_EnumConstant_value = createEnumIndex_compute(e);
        if(isFinal && num == state().boundariesCrossed)
            createEnumIndex_EnumConstant_values.put(_parameters, Integer.valueOf(createEnumIndex_EnumConstant_value));
        return createEnumIndex_EnumConstant_value;
    }

    private int createEnumIndex_compute(EnumConstant e)
    {
        if(createEnumIndexMap == null)
            createEnumIndexMap = new HashMap();
        if(!createEnumIndexMap.containsKey(e.hostType()))
            createEnumIndexMap.put(e.hostType(), new Integer(0));
        Integer i = (Integer)createEnumIndexMap.get(e.hostType());
        i = new Integer(i.intValue() + 1);
        createEnumIndexMap.put(e.hostType(), i);
        MethodDecl m = createEnumMethod(e.hostType());
        soot.JastAddJ.List list = m.getBlock().getStmtList();
        list.insertChild(new TryStmt(new Block((new soot.JastAddJ.List()).add(AssignExpr.asStmt(createEnumArray(e.hostType()).createBoundFieldAccess().qualifiesAccess(new ArrayAccess(e.createBoundFieldAccess().qualifiesAccess(new MethodAccess("ordinal", new soot.JastAddJ.List())))), new IntegerLiteral(i.toString())))), (new soot.JastAddJ.List()).add(new BasicCatch(new ParameterDeclaration(lookupType("java.lang", "NoSuchFieldError").createQualifiedAccess(), "e"), new Block(new soot.JastAddJ.List()))), new Opt()), list.getNumChild() - 1);
        return i.intValue();
    }

    public FieldDeclaration createEnumArray(TypeDecl enumDecl)
    {
        Object _parameters = enumDecl;
        if(createEnumArray_TypeDecl_values == null)
            createEnumArray_TypeDecl_values = new HashMap(4);
        if(createEnumArray_TypeDecl_values.containsKey(_parameters))
            return (FieldDeclaration)createEnumArray_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        FieldDeclaration createEnumArray_TypeDecl_value = createEnumArray_compute(enumDecl);
        if(isFinal && num == state().boundariesCrossed)
            createEnumArray_TypeDecl_values.put(_parameters, createEnumArray_TypeDecl_value);
        return createEnumArray_TypeDecl_value;
    }

    private FieldDeclaration createEnumArray_compute(TypeDecl enumDecl)
    {
        FieldDeclaration f = new FieldDeclaration(new Modifiers((new soot.JastAddJ.List()).add(new soot.JastAddJ.Modifier("static")).add(new soot.JastAddJ.Modifier("final")).add(new soot.JastAddJ.Modifier("private"))), typeInt().arrayType().createQualifiedAccess(), (new StringBuilder()).append("$SwitchMap$").append(enumDecl.fullName().replace('.', '$')).toString(), new Opt());
        getBodyDeclList().insertChild(f, 0);
        return (FieldDeclaration)getBodyDeclList().getChild(0);
    }

    public SimpleSet bridgeCandidates(String signature)
    {
        ASTNode.State state = state();
        return SimpleSet.emptySet;
    }

    public boolean hasAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSafeVarargs();
    }

    public boolean isReifiable()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isUncheckedConversionTo(TypeDecl dest)
    {
        ASTNode.State state = state();
        return !dest.isRawType() && isRawType();
    }

    public TypeDecl componentType()
    {
        if(componentType_computed)
            return componentType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        componentType_value = getParent().Define_TypeDecl_componentType(this, null);
        if(isFinal && num == state().boundariesCrossed)
            componentType_computed = true;
        return componentType_value;
    }

    public TypeDecl typeCloneable()
    {
        ASTNode.State state = state();
        TypeDecl typeCloneable_value = getParent().Define_TypeDecl_typeCloneable(this, null);
        return typeCloneable_value;
    }

    public TypeDecl typeSerializable()
    {
        ASTNode.State state = state();
        TypeDecl typeSerializable_value = getParent().Define_TypeDecl_typeSerializable(this, null);
        return typeSerializable_value;
    }

    public CompilationUnit compilationUnit()
    {
        ASTNode.State state = state();
        CompilationUnit compilationUnit_value = getParent().Define_CompilationUnit_compilationUnit(this, null);
        return compilationUnit_value;
    }

    public boolean isDAbefore(Variable v)
    {
        Object _parameters = v;
        if(isDAbefore_Variable_values == null)
            isDAbefore_Variable_values = new HashMap(4);
        if(isDAbefore_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAbefore_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAbefore_Variable_value = getParent().Define_boolean_isDAbefore(this, null, v);
        if(isFinal && num == state().boundariesCrossed)
            isDAbefore_Variable_values.put(_parameters, Boolean.valueOf(isDAbefore_Variable_value));
        return isDAbefore_Variable_value;
    }

    public boolean isDUbefore(Variable v)
    {
        Object _parameters = v;
        if(isDUbefore_Variable_values == null)
            isDUbefore_Variable_values = new HashMap(4);
        if(isDUbefore_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUbefore_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUbefore_Variable_value = getParent().Define_boolean_isDUbefore(this, null, v);
        if(isFinal && num == state().boundariesCrossed)
            isDUbefore_Variable_values.put(_parameters, Boolean.valueOf(isDUbefore_Variable_value));
        return isDUbefore_Variable_value;
    }

    public TypeDecl typeException()
    {
        if(typeException_computed)
            return typeException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeException_value = getParent().Define_TypeDecl_typeException(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeException_computed = true;
        return typeException_value;
    }

    public TypeDecl typeRuntimeException()
    {
        if(typeRuntimeException_computed)
            return typeRuntimeException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeRuntimeException_value = getParent().Define_TypeDecl_typeRuntimeException(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeRuntimeException_computed = true;
        return typeRuntimeException_value;
    }

    public TypeDecl typeError()
    {
        if(typeError_computed)
            return typeError_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeError_value = getParent().Define_TypeDecl_typeError(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeError_computed = true;
        return typeError_value;
    }

    public Collection lookupMethod(String name)
    {
        Object _parameters = name;
        if(lookupMethod_String_values == null)
            lookupMethod_String_values = new HashMap(4);
        if(lookupMethod_String_values.containsKey(_parameters))
            return (Collection)lookupMethod_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Collection lookupMethod_String_value = getParent().Define_Collection_lookupMethod(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupMethod_String_values.put(_parameters, lookupMethod_String_value);
        return lookupMethod_String_value;
    }

    public TypeDecl typeInt()
    {
        ASTNode.State state = state();
        TypeDecl typeInt_value = getParent().Define_TypeDecl_typeInt(this, null);
        return typeInt_value;
    }

    public TypeDecl typeObject()
    {
        if(typeObject_computed)
            return typeObject_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeObject_value = getParent().Define_TypeDecl_typeObject(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeObject_computed = true;
        return typeObject_value;
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public SimpleSet lookupType(String name)
    {
        Object _parameters = name;
        if(lookupType_String_values == null)
            lookupType_String_values = new HashMap(4);
        if(lookupType_String_values.containsKey(_parameters))
            return (SimpleSet)lookupType_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupType_String_values.put(_parameters, lookupType_String_value);
        return lookupType_String_value;
    }

    public SimpleSet lookupVariable(String name)
    {
        Object _parameters = name;
        if(lookupVariable_String_values == null)
            lookupVariable_String_values = new HashMap(4);
        if(lookupVariable_String_values.containsKey(_parameters))
            return (SimpleSet)lookupVariable_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupVariable_String_values.put(_parameters, lookupVariable_String_value);
        return lookupVariable_String_value;
    }

    public boolean hasPackage(String packageName)
    {
        ASTNode.State state = state();
        boolean hasPackage_String_value = getParent().Define_boolean_hasPackage(this, null, packageName);
        return hasPackage_String_value;
    }

    public ASTNode enclosingBlock()
    {
        ASTNode.State state = state();
        ASTNode enclosingBlock_value = getParent().Define_ASTNode_enclosingBlock(this, null);
        return enclosingBlock_value;
    }

    public String packageName()
    {
        if(packageName_computed)
            return packageName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        packageName_value = getParent().Define_String_packageName(this, null);
        if(isFinal && num == state().boundariesCrossed)
            packageName_computed = true;
        return packageName_value;
    }

    public boolean isAnonymous()
    {
        if(isAnonymous_computed)
            return isAnonymous_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isAnonymous_value = getParent().Define_boolean_isAnonymous(this, null);
        if(isFinal && num == state().boundariesCrossed)
            isAnonymous_computed = true;
        return isAnonymous_value;
    }

    public TypeDecl enclosingType()
    {
        ASTNode.State state = state();
        TypeDecl enclosingType_value = getParent().Define_TypeDecl_enclosingType(this, null);
        return enclosingType_value;
    }

    public BodyDecl enclosingBodyDecl()
    {
        ASTNode.State state = state();
        BodyDecl enclosingBodyDecl_value = getParent().Define_BodyDecl_enclosingBodyDecl(this, null);
        return enclosingBodyDecl_value;
    }

    public boolean isNestedType()
    {
        ASTNode.State state = state();
        boolean isNestedType_value = getParent().Define_boolean_isNestedType(this, null);
        return isNestedType_value;
    }

    public boolean isMemberType()
    {
        ASTNode.State state = state();
        boolean isMemberType_value = getParent().Define_boolean_isMemberType(this, null);
        return isMemberType_value;
    }

    public boolean isLocalClass()
    {
        ASTNode.State state = state();
        boolean isLocalClass_value = getParent().Define_boolean_isLocalClass(this, null);
        return isLocalClass_value;
    }

    public String hostPackage()
    {
        ASTNode.State state = state();
        String hostPackage_value = getParent().Define_String_hostPackage(this, null);
        return hostPackage_value;
    }

    public TypeDecl unknownType()
    {
        if(unknownType_computed)
            return unknownType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        if(isFinal && num == state().boundariesCrossed)
            unknownType_computed = true;
        return unknownType_value;
    }

    public TypeDecl typeVoid()
    {
        ASTNode.State state = state();
        TypeDecl typeVoid_value = getParent().Define_TypeDecl_typeVoid(this, null);
        return typeVoid_value;
    }

    public TypeDecl enclosingInstance()
    {
        ASTNode.State state = state();
        TypeDecl enclosingInstance_value = getParent().Define_TypeDecl_enclosingInstance(this, null);
        return enclosingInstance_value;
    }

    public boolean inExplicitConstructorInvocation()
    {
        if(inExplicitConstructorInvocation_computed)
            return inExplicitConstructorInvocation_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        inExplicitConstructorInvocation_value = getParent().Define_boolean_inExplicitConstructorInvocation(this, null);
        if(isFinal && num == state().boundariesCrossed)
            inExplicitConstructorInvocation_computed = true;
        return inExplicitConstructorInvocation_value;
    }

    public boolean inStaticContext()
    {
        if(inStaticContext_computed)
            return inStaticContext_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        inStaticContext_value = getParent().Define_boolean_inStaticContext(this, null);
        if(isFinal && num == state().boundariesCrossed)
            inStaticContext_computed = true;
        return inStaticContext_value;
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean withinDeprecatedAnnotation()
    {
        ASTNode.State state = state();
        boolean withinDeprecatedAnnotation_value = getParent().Define_boolean_withinDeprecatedAnnotation(this, null);
        return withinDeprecatedAnnotation_value;
    }

    public TypeDecl typeWildcard()
    {
        ASTNode.State state = state();
        TypeDecl typeWildcard_value = getParent().Define_TypeDecl_typeWildcard(this, null);
        return typeWildcard_value;
    }

    public TypeDecl lookupWildcardExtends(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        TypeDecl lookupWildcardExtends_TypeDecl_value = getParent().Define_TypeDecl_lookupWildcardExtends(this, null, typeDecl);
        return lookupWildcardExtends_TypeDecl_value;
    }

    public TypeDecl lookupWildcardSuper(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        TypeDecl lookupWildcardSuper_TypeDecl_value = getParent().Define_TypeDecl_lookupWildcardSuper(this, null, typeDecl);
        return lookupWildcardSuper_TypeDecl_value;
    }

    public LUBType lookupLUBType(Collection bounds)
    {
        ASTNode.State state = state();
        LUBType lookupLUBType_Collection_value = getParent().Define_LUBType_lookupLUBType(this, null, bounds);
        return lookupLUBType_Collection_value;
    }

    public GLBType lookupGLBType(ArrayList bounds)
    {
        ASTNode.State state = state();
        GLBType lookupGLBType_ArrayList_value = getParent().Define_GLBType_lookupGLBType(this, null, bounds);
        return lookupGLBType_ArrayList_value;
    }

    public TypeDecl Define_TypeDecl_componentType(ASTNode caller, ASTNode child)
    {
        if(caller == arrayType_value)
            return this;
        else
            return getParent().Define_TypeDecl_componentType(this, caller);
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isDest(this, caller);
        }
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return getParent().Define_boolean_isSource(this, caller);
        }
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            BodyDecl b = getBodyDecl(childIndex);
            if(!v.isInstanceVariable() && !v.isClassVariable())
                if(v.hostType() != this)
                    return isDAbefore(v);
                else
                    return false;
            if((b instanceof FieldDeclaration) && !((FieldDeclaration)b).isStatic() && v.isClassVariable())
                return true;
            if(b instanceof MethodDecl)
                return true;
            if((b instanceof MemberTypeDecl) && v.isBlank() && v.isFinal() && v.hostType() == this)
                return true;
            if(v.isClassVariable() || v.isInstanceVariable())
            {
                if(v.isFinal() && v.hostType() != this && instanceOf(v.hostType()))
                    return true;
                int index = childIndex - 1;
                if(b instanceof ConstructorDecl)
                    index = getNumBodyDecl() - 1;
                for(int i = index; i >= 0; i--)
                {
                    b = getBodyDecl(i);
                    if(b instanceof FieldDeclaration)
                    {
                        FieldDeclaration f = (FieldDeclaration)b;
                        if(v.isClassVariable() && f.isStatic() || v.isInstanceVariable() && !f.isStatic())
                        {
                            boolean c = f.isDAafter(v);
                            return c;
                        }
                        continue;
                    }
                    if((b instanceof StaticInitializer) && v.isClassVariable())
                    {
                        StaticInitializer si = (StaticInitializer)b;
                        return si.isDAafter(v);
                    }
                    if((b instanceof InstanceInitializer) && v.isInstanceVariable())
                    {
                        InstanceInitializer ii = (InstanceInitializer)b;
                        return ii.isDAafter(v);
                    }
                }

            }
            return isDAbefore(v);
        } else
        {
            return getParent().Define_boolean_isDAbefore(this, caller, v);
        }
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            BodyDecl b = getBodyDecl(childIndex);
            if((b instanceof MethodDecl) || (b instanceof MemberTypeDecl))
                return false;
            if(v.isClassVariable() || v.isInstanceVariable())
            {
                int index = childIndex - 1;
                if(b instanceof ConstructorDecl)
                    index = getNumBodyDecl() - 1;
                for(int i = index; i >= 0; i--)
                {
                    b = getBodyDecl(i);
                    if(b instanceof FieldDeclaration)
                    {
                        FieldDeclaration f = (FieldDeclaration)b;
                        if(f == v)
                            return !f.hasInit();
                        if(v.isClassVariable() && f.isStatic() || v.isInstanceVariable() && !f.isStatic())
                            return f.isDUafter(v);
                        continue;
                    }
                    if((b instanceof StaticInitializer) && v.isClassVariable())
                    {
                        StaticInitializer si = (StaticInitializer)b;
                        return si.isDUafter(v);
                    }
                    if((b instanceof InstanceInitializer) && v.isInstanceVariable())
                    {
                        InstanceInitializer ii = (InstanceInitializer)b;
                        return ii.isDUafter(v);
                    }
                }

            }
            return isDUbefore(v);
        } else
        {
            return getParent().Define_boolean_isDUbefore(this, caller, v);
        }
    }

    public Collection Define_Collection_lookupConstructor(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return constructors();
        } else
        {
            return getParent().Define_Collection_lookupConstructor(this, caller);
        }
    }

    public Collection Define_Collection_lookupSuperConstructor(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return lookupSuperConstructor();
        } else
        {
            return getParent().Define_Collection_lookupSuperConstructor(this, caller);
        }
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return unqualifiedLookupMethod(name);
        } else
        {
            return getParent().Define_Collection_lookupMethod(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            SimpleSet c = memberTypes(name);
            if(!c.isEmpty())
                return c;
            if(name().equals(name))
                return SimpleSet.emptySet.add(this);
            c = lookupType(name);
            if(isClassDecl() && isStatic() && !isTopLevelType())
            {
                SimpleSet newSet = SimpleSet.emptySet;
                for(Iterator iter = c.iterator(); iter.hasNext();)
                {
                    TypeDecl d = (TypeDecl)iter.next();
                    newSet = newSet.add(d);
                }

                c = newSet;
            }
            return c;
        } else
        {
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            SimpleSet list = memberFields(name);
            if(!list.isEmpty())
                return list;
            list = lookupVariable(name);
            if(inStaticContext() || isStatic())
                list = removeInstanceVariables(list);
            return list;
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public boolean Define_boolean_mayBePublic(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        }
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBePublic(this, caller);
    }

    public boolean Define_boolean_mayBeProtected(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        }
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeProtected(this, caller);
    }

    public boolean Define_boolean_mayBePrivate(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        }
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBePrivate(this, caller);
    }

    public boolean Define_boolean_mayBeAbstract(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        }
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeAbstract(this, caller);
    }

    public boolean Define_boolean_mayBeStatic(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        }
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeStatic(this, caller);
    }

    public boolean Define_boolean_mayBeStrictfp(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        }
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeStrictfp(this, caller);
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_mayBeFinal(this, caller);
        }
    }

    public boolean Define_boolean_mayBeVolatile(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_mayBeVolatile(this, caller);
        }
    }

    public boolean Define_boolean_mayBeTransient(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_mayBeTransient(this, caller);
        }
    }

    public boolean Define_boolean_mayBeSynchronized(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_mayBeSynchronized(this, caller);
        }
    }

    public boolean Define_boolean_mayBeNative(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_mayBeNative(this, caller);
        }
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return this;
        } else
        {
            return getParent().Define_VariableScope_outerScope(this, caller);
        }
    }

    public boolean Define_boolean_insideLoop(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_insideLoop(this, caller);
        }
    }

    public boolean Define_boolean_insideSwitch(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_insideSwitch(this, caller);
        }
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.EXPRESSION_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public boolean Define_boolean_isAnonymous(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isAnonymous(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_enclosingType(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return this;
        } else
        {
            return getParent().Define_TypeDecl_enclosingType(this, caller);
        }
    }

    public boolean Define_boolean_isNestedType(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return getParent().Define_boolean_isNestedType(this, caller);
        }
    }

    public boolean Define_boolean_isLocalClass(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isLocalClass(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return hostType();
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return hostType();
        } else
        {
            int childIndex = getIndexOfChild(caller);
            return hostType();
        }
    }

    public TypeDecl Define_TypeDecl_returnType(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return typeVoid();
        } else
        {
            return getParent().Define_TypeDecl_returnType(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_enclosingInstance(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            if((getBodyDecl(childIndex) instanceof MemberTypeDecl) && !((MemberTypeDecl)getBodyDecl(childIndex)).typeDecl().isInnerType())
                return null;
            if(getBodyDecl(childIndex) instanceof ConstructorDecl)
                return enclosingInstance();
            else
                return this;
        } else
        {
            return getParent().Define_TypeDecl_enclosingInstance(this, caller);
        }
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return typeName();
        } else
        {
            return getParent().Define_String_methodHost(this, caller);
        }
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return isStatic() || inStaticContext();
        } else
        {
            return getParent().Define_boolean_inStaticContext(this, caller);
        }
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return true;
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("TYPE");
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public boolean Define_boolean_withinSuppressWarnings(ASTNode caller, ASTNode child, String s)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return getBodyDecl(i).hasAnnotationSuppressWarnings(s) || hasAnnotationSuppressWarnings(s) || withinSuppressWarnings(s);
        } else
        {
            return getParent().Define_boolean_withinSuppressWarnings(this, caller, s);
        }
    }

    public boolean Define_boolean_withinDeprecatedAnnotation(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return getBodyDecl(i).isDeprecated() || isDeprecated() || withinDeprecatedAnnotation();
        } else
        {
            return getParent().Define_boolean_withinDeprecatedAnnotation(this, caller);
        }
    }

    public boolean Define_boolean_enclosedByExceptionHandler(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_enclosedByExceptionHandler(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    public int anonymousIndex;
    private TypeDecl iterElem;
    private Collection nestedTypes;
    private Collection usedNestedTypes;
    public int accessorCounter;
    private HashMap accessorMap;
    private boolean addEnclosingVariables;
    int uniqueIndexCounter;
    private FieldDeclaration createAssertionsDisabled;
    private HashMap createStaticClassField;
    private MethodDecl createStaticClassMethod;
    public SootMethod clinit;
    private HashMap createEnumIndexMap;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected Map accessibleFromPackage_String_values;
    protected Map accessibleFromExtend_TypeDecl_values;
    protected Map accessibleFrom_TypeDecl_values;
    protected boolean dimension_computed;
    protected int dimension_value;
    protected boolean elementType_computed;
    protected TypeDecl elementType_value;
    protected boolean arrayType_computed;
    protected TypeDecl arrayType_value;
    protected boolean isException_computed;
    protected boolean isException_value;
    protected boolean isCheckedException_computed;
    protected boolean isCheckedException_value;
    protected boolean isUncheckedException_computed;
    protected boolean isUncheckedException_value;
    protected Map mayCatch_TypeDecl_values;
    protected boolean constructors_computed;
    protected Collection constructors_value;
    protected Map unqualifiedLookupMethod_String_values;
    protected boolean methodsNameMap_computed;
    protected HashMap methodsNameMap_value;
    protected boolean localMethodsSignatureMap_computed;
    protected HashMap localMethodsSignatureMap_value;
    protected boolean methodsSignatureMap_computed;
    protected HashMap methodsSignatureMap_value;
    protected Map ancestorMethods_String_values;
    protected Map localTypeDecls_String_values;
    protected Map memberTypes_String_values;
    protected Map localFields_String_values;
    protected boolean localFieldsMap_computed;
    protected HashMap localFieldsMap_value;
    protected boolean memberFieldsMap_computed;
    protected HashMap memberFieldsMap_value;
    protected Map memberFields_String_values;
    protected boolean hasAbstract_computed;
    protected boolean hasAbstract_value;
    protected boolean unimplementedMethods_computed;
    protected Collection unimplementedMethods_value;
    protected boolean isPublic_computed;
    protected boolean isPublic_value;
    protected boolean isStatic_computed;
    protected boolean isStatic_value;
    protected boolean fullName_computed;
    protected String fullName_value;
    protected boolean typeName_computed;
    protected String typeName_value;
    protected Map narrowingConversionTo_TypeDecl_values;
    protected Map methodInvocationConversionTo_TypeDecl_values;
    protected Map castingConversionTo_TypeDecl_values;
    protected boolean isString_computed;
    protected boolean isString_value;
    protected boolean isObject_computed;
    protected boolean isObject_value;
    protected Map instanceOf_TypeDecl_values;
    protected int isCircular_visited;
    protected boolean isCircular_computed;
    protected boolean isCircular_initialized;
    protected boolean isCircular_value;
    protected boolean boxed_computed;
    protected TypeDecl boxed_value;
    protected boolean unboxed_computed;
    protected TypeDecl unboxed_value;
    protected boolean isIterable_computed;
    protected boolean isIterable_value;
    protected int involvesTypeParameters_visited;
    protected boolean involvesTypeParameters_computed;
    protected boolean involvesTypeParameters_initialized;
    protected boolean involvesTypeParameters_value;
    protected boolean erasure_computed;
    protected TypeDecl erasure_value;
    protected boolean implementedInterfaces_computed;
    protected HashSet implementedInterfaces_value;
    protected int usesTypeVariable_visited;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_initialized;
    protected boolean usesTypeVariable_value;
    protected boolean sourceTypeDecl_computed;
    protected TypeDecl sourceTypeDecl_value;
    protected Map containedIn_TypeDecl_values;
    protected Map sameStructure_TypeDecl_values;
    protected Map subtype_TypeDecl_values;
    protected boolean enclosingVariables_computed;
    protected Collection enclosingVariables_value;
    protected boolean uniqueIndex_computed;
    protected int uniqueIndex_value;
    protected boolean jvmName_computed;
    protected String jvmName_value;
    protected boolean getSootClassDecl_computed;
    protected SootClass getSootClassDecl_value;
    protected boolean getSootType_computed;
    protected Type getSootType_value;
    protected boolean sootClass_computed;
    protected SootClass sootClass_value;
    protected boolean needsClinit_computed;
    protected boolean needsClinit_value;
    protected boolean innerClassesAttributeEntries_computed;
    protected Collection innerClassesAttributeEntries_value;
    protected Map getSootField_String_TypeDecl_values;
    protected Map createEnumMethod_TypeDecl_values;
    protected Map createEnumIndex_EnumConstant_values;
    protected Map createEnumArray_TypeDecl_values;
    protected boolean componentType_computed;
    protected TypeDecl componentType_value;
    protected Map isDAbefore_Variable_values;
    protected Map isDUbefore_Variable_values;
    protected boolean typeException_computed;
    protected TypeDecl typeException_value;
    protected boolean typeRuntimeException_computed;
    protected TypeDecl typeRuntimeException_value;
    protected boolean typeError_computed;
    protected TypeDecl typeError_value;
    protected Map lookupMethod_String_values;
    protected boolean typeObject_computed;
    protected TypeDecl typeObject_value;
    protected Map lookupType_String_values;
    protected Map lookupVariable_String_values;
    protected boolean packageName_computed;
    protected String packageName_value;
    protected boolean isAnonymous_computed;
    protected boolean isAnonymous_value;
    protected boolean unknownType_computed;
    protected TypeDecl unknownType_value;
    protected boolean inExplicitConstructorInvocation_computed;
    protected boolean inExplicitConstructorInvocation_value;
    protected boolean inStaticContext_computed;
    protected boolean inStaticContext_value;
}
