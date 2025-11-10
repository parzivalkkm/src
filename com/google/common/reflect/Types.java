// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Types.java

package com.google.common.reflect;

import com.google.common.base.*;
import com.google.common.collect.*;
import java.io.Serializable;
import java.lang.reflect.*;
import java.security.AccessControlException;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

// Referenced classes of package com.google.common.reflect:
//            Reflection, TypeCapture, TypeVisitor

final class Types
{
    static final class NativeTypeVariableEquals
    {

        static final boolean NATIVE_TYPE_VARIABLE_ONLY = !com/google/common/reflect/Types$NativeTypeVariableEquals.getTypeParameters()[0].equals(Types.newArtificialTypeVariable(com/google/common/reflect/Types$NativeTypeVariableEquals, "X", new Type[0]));


        NativeTypeVariableEquals()
        {
        }
    }

    static abstract class JavaVersion extends Enum
    {

        public static JavaVersion[] values()
        {
            return (JavaVersion[])$VALUES.clone();
        }

        public static JavaVersion valueOf(String name)
        {
            return (JavaVersion)Enum.valueOf(com/google/common/reflect/Types$JavaVersion, name);
        }

        abstract Type newArrayType(Type type);

        abstract Type usedInGenericType(Type type);

        final ImmutableList usedInGenericType(Type types[])
        {
            com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
            Type atype[] = types;
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type type = atype[j];
                builder.add(usedInGenericType(type));
            }

            return builder.build();
        }

        String typeName(Type type)
        {
            return Types.toString(type);
        }

        boolean jdkTypeDuplicatesOwnerName()
        {
            return true;
        }

        public static final JavaVersion JAVA6;
        public static final JavaVersion JAVA7;
        public static final JavaVersion JAVA8;
        public static final JavaVersion JAVA9;
        static final JavaVersion CURRENT;
        private static final JavaVersion $VALUES[];

        static 
        {
            JAVA6 = new JavaVersion("JAVA6", 0) {

                GenericArrayType newArrayType(Type componentType)
                {
                    return new GenericArrayTypeImpl(componentType);
                }

                Type usedInGenericType(Type type)
                {
                    Preconditions.checkNotNull(type);
                    if(type instanceof Class)
                    {
                        Class cls = (Class)type;
                        if(cls.isArray())
                            return new GenericArrayTypeImpl(cls.getComponentType());
                    }
                    return type;
                }

                volatile Type newArrayType(Type type)
                {
                    return newArrayType(type);
                }

            }
;
            JAVA7 = new JavaVersion("JAVA7", 1) {

                Type newArrayType(Type componentType)
                {
                    if(componentType instanceof Class)
                        return Types.getArrayClass((Class)componentType);
                    else
                        return new GenericArrayTypeImpl(componentType);
                }

                Type usedInGenericType(Type type)
                {
                    return (Type)Preconditions.checkNotNull(type);
                }

            }
;
            JAVA8 = new JavaVersion("JAVA8", 2) {

                Type newArrayType(Type componentType)
                {
                    return JAVA7.newArrayType(componentType);
                }

                Type usedInGenericType(Type type)
                {
                    return JAVA7.usedInGenericType(type);
                }

                String typeName(Type type)
                {
                    try
                    {
                        Method getTypeName = java/lang/reflect/Type.getMethod("getTypeName", new Class[0]);
                        return (String)getTypeName.invoke(type, new Object[0]);
                    }
                    catch(NoSuchMethodException e)
                    {
                        throw new AssertionError("Type.getTypeName should be available in Java 8");
                    }
                    catch(ReflectiveOperationException e)
                    {
                        throw new RuntimeException(e);
                    }
                }

            }
;
            JAVA9 = new JavaVersion("JAVA9", 3) {

                Type newArrayType(Type componentType)
                {
                    return JAVA8.newArrayType(componentType);
                }

                Type usedInGenericType(Type type)
                {
                    return JAVA8.usedInGenericType(type);
                }

                String typeName(Type type)
                {
                    return JAVA8.typeName(type);
                }

                boolean jdkTypeDuplicatesOwnerName()
                {
                    return false;
                }

            }
;
            $VALUES = (new JavaVersion[] {
                JAVA6, JAVA7, JAVA8, JAVA9
            });
            if(java/lang/reflect/AnnotatedElement.isAssignableFrom(java/lang/reflect/TypeVariable))
            {
                if((new TypeCapture() {

    }
).capture().toString().contains("java.util.Map.java.util.Map"))
                    CURRENT = JAVA8;
                else
                    CURRENT = JAVA9;
            } else
            if((new TypeCapture() {

    }
).capture() instanceof Class)
                CURRENT = JAVA7;
            else
                CURRENT = JAVA6;
        }

        private JavaVersion(String s, int i)
        {
            super(s, i);
        }

    }

    static final class WildcardTypeImpl
        implements WildcardType, Serializable
    {

        public Type[] getLowerBounds()
        {
            return Types.toArray(lowerBounds);
        }

        public Type[] getUpperBounds()
        {
            return Types.toArray(upperBounds);
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof WildcardType)
            {
                WildcardType that = (WildcardType)obj;
                return lowerBounds.equals(Arrays.asList(that.getLowerBounds())) && upperBounds.equals(Arrays.asList(that.getUpperBounds()));
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return lowerBounds.hashCode() ^ upperBounds.hashCode();
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder("?");
            Type lowerBound;
            for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = lowerBounds.iterator(); unmodifiableiterator.hasNext(); builder.append(" super ").append(JavaVersion.CURRENT.typeName(lowerBound)))
                lowerBound = (Type)unmodifiableiterator.next();

            Type upperBound;
            for(Iterator iterator = Types.filterUpperBounds(upperBounds).iterator(); iterator.hasNext(); builder.append(" extends ").append(JavaVersion.CURRENT.typeName(upperBound)))
                upperBound = (Type)iterator.next();

            return builder.toString();
        }

        private final ImmutableList lowerBounds;
        private final ImmutableList upperBounds;
        private static final long serialVersionUID = 0L;

        WildcardTypeImpl(Type lowerBounds[], Type upperBounds[])
        {
            Types.disallowPrimitiveType(lowerBounds, "lower bound for wildcard");
            Types.disallowPrimitiveType(upperBounds, "upper bound for wildcard");
            this.lowerBounds = JavaVersion.CURRENT.usedInGenericType(lowerBounds);
            this.upperBounds = JavaVersion.CURRENT.usedInGenericType(upperBounds);
        }
    }

    private static final class TypeVariableImpl
    {

        public Type[] getBounds()
        {
            return Types.toArray(bounds);
        }

        public GenericDeclaration getGenericDeclaration()
        {
            return genericDeclaration;
        }

        public String getName()
        {
            return name;
        }

        public String getTypeName()
        {
            return name;
        }

        public String toString()
        {
            return name;
        }

        public int hashCode()
        {
            return genericDeclaration.hashCode() ^ name.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(NativeTypeVariableEquals.NATIVE_TYPE_VARIABLE_ONLY)
                if(obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof TypeVariableInvocationHandler))
                {
                    TypeVariableInvocationHandler typeVariableInvocationHandler = (TypeVariableInvocationHandler)Proxy.getInvocationHandler(obj);
                    TypeVariableImpl that = typeVariableInvocationHandler.typeVariableImpl;
                    return name.equals(that.getName()) && genericDeclaration.equals(that.getGenericDeclaration()) && bounds.equals(that.bounds);
                } else
                {
                    return false;
                }
            if(obj instanceof TypeVariable)
            {
                TypeVariable that = (TypeVariable)obj;
                return name.equals(that.getName()) && genericDeclaration.equals(that.getGenericDeclaration());
            } else
            {
                return false;
            }
        }

        private final GenericDeclaration genericDeclaration;
        private final String name;
        private final ImmutableList bounds;

        TypeVariableImpl(GenericDeclaration genericDeclaration, String name, Type bounds[])
        {
            Types.disallowPrimitiveType(bounds, "bound for type variable");
            this.genericDeclaration = (GenericDeclaration)Preconditions.checkNotNull(genericDeclaration);
            this.name = (String)Preconditions.checkNotNull(name);
            this.bounds = ImmutableList.copyOf(bounds);
        }
    }

    private static final class TypeVariableInvocationHandler
        implements InvocationHandler
    {

        public Object invoke(Object proxy, Method method, Object args[])
            throws Throwable
        {
            String methodName = method.getName();
            Method typeVariableMethod = (Method)typeVariableMethods.get(methodName);
            if(typeVariableMethod == null)
                throw new UnsupportedOperationException(methodName);
            try
            {
                return typeVariableMethod.invoke(typeVariableImpl, args);
            }
            catch(InvocationTargetException e)
            {
                throw e.getCause();
            }
        }

        private static final ImmutableMap typeVariableMethods;
        private final TypeVariableImpl typeVariableImpl;

        static 
        {
            com.google.common.collect.ImmutableMap.Builder builder = ImmutableMap.builder();
            Method amethod[] = com/google/common/reflect/Types$TypeVariableImpl.getMethods();
            int i = amethod.length;
            for(int j = 0; j < i; j++)
            {
                Method method = amethod[j];
                if(!method.getDeclaringClass().equals(com/google/common/reflect/Types$TypeVariableImpl))
                    continue;
                try
                {
                    method.setAccessible(true);
                }
                catch(AccessControlException accesscontrolexception) { }
                builder.put(method.getName(), method);
            }

            typeVariableMethods = builder.build();
        }


        TypeVariableInvocationHandler(TypeVariableImpl typeVariableImpl)
        {
            this.typeVariableImpl = typeVariableImpl;
        }
    }

    private static final class ParameterizedTypeImpl
        implements ParameterizedType, Serializable
    {

        public Type[] getActualTypeArguments()
        {
            return Types.toArray(argumentsList);
        }

        public Type getRawType()
        {
            return rawType;
        }

        public Type getOwnerType()
        {
            return ownerType;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder();
            if(ownerType != null && JavaVersion.CURRENT.jdkTypeDuplicatesOwnerName())
                builder.append(JavaVersion.CURRENT.typeName(ownerType)).append('.');
            return builder.append(rawType.getName()).append('<').append(Types.COMMA_JOINER.join(Iterables.transform(argumentsList, Types.TYPE_NAME))).append('>').toString();
        }

        public int hashCode()
        {
            return (ownerType != null ? ownerType.hashCode() : 0) ^ argumentsList.hashCode() ^ rawType.hashCode();
        }

        public boolean equals(Object other)
        {
            if(!(other instanceof ParameterizedType))
            {
                return false;
            } else
            {
                ParameterizedType that = (ParameterizedType)other;
                return getRawType().equals(that.getRawType()) && Objects.equal(getOwnerType(), that.getOwnerType()) && Arrays.equals(getActualTypeArguments(), that.getActualTypeArguments());
            }
        }

        private final Type ownerType;
        private final ImmutableList argumentsList;
        private final Class rawType;
        private static final long serialVersionUID = 0L;

        ParameterizedTypeImpl(Type ownerType, Class rawType, Type typeArguments[])
        {
            Preconditions.checkNotNull(rawType);
            Preconditions.checkArgument(typeArguments.length == rawType.getTypeParameters().length);
            Types.disallowPrimitiveType(typeArguments, "type parameter");
            this.ownerType = ownerType;
            this.rawType = rawType;
            argumentsList = JavaVersion.CURRENT.usedInGenericType(typeArguments);
        }
    }

    private static final class GenericArrayTypeImpl
        implements GenericArrayType, Serializable
    {

        public Type getGenericComponentType()
        {
            return componentType;
        }

        public String toString()
        {
            return (new StringBuilder()).append(Types.toString(componentType)).append("[]").toString();
        }

        public int hashCode()
        {
            return componentType.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof GenericArrayType)
            {
                GenericArrayType that = (GenericArrayType)obj;
                return Objects.equal(getGenericComponentType(), that.getGenericComponentType());
            } else
            {
                return false;
            }
        }

        private final Type componentType;
        private static final long serialVersionUID = 0L;

        GenericArrayTypeImpl(Type componentType)
        {
            this.componentType = JavaVersion.CURRENT.usedInGenericType(componentType);
        }
    }

    private static abstract class ClassOwnership extends Enum
    {

        public static ClassOwnership[] values()
        {
            return (ClassOwnership[])$VALUES.clone();
        }

        public static ClassOwnership valueOf(String name)
        {
            return (ClassOwnership)Enum.valueOf(com/google/common/reflect/Types$ClassOwnership, name);
        }

        abstract Class getOwnerType(Class class1);

        private static ClassOwnership detectJvmBehavior()
        {
            Class subclass = (new _cls1LocalClass() {

            }
).getClass();
            ParameterizedType parameterizedType = (ParameterizedType)subclass.getGenericSuperclass();
            ClassOwnership aclassownership[] = values();
            int i = aclassownership.length;
            for(int j = 0; j < i; j++)
            {
                ClassOwnership behavior = aclassownership[j];
                if(behavior.getOwnerType(com/google/common/reflect/Types$ClassOwnership$1LocalClass) == parameterizedType.getOwnerType())
                    return behavior;
            }

            throw new AssertionError();
        }

        public static final ClassOwnership OWNED_BY_ENCLOSING_CLASS;
        public static final ClassOwnership LOCAL_CLASS_HAS_NO_OWNER;
        static final ClassOwnership JVM_BEHAVIOR = detectJvmBehavior();
        private static final ClassOwnership $VALUES[];

        static 
        {
            OWNED_BY_ENCLOSING_CLASS = new ClassOwnership("OWNED_BY_ENCLOSING_CLASS", 0) {

                Class getOwnerType(Class rawType)
                {
                    return rawType.getEnclosingClass();
                }

            }
;
            LOCAL_CLASS_HAS_NO_OWNER = new ClassOwnership("LOCAL_CLASS_HAS_NO_OWNER", 1) {

                Class getOwnerType(Class rawType)
                {
                    if(rawType.isLocalClass())
                        return null;
                    else
                        return rawType.getEnclosingClass();
                }

            }
;
            $VALUES = (new ClassOwnership[] {
                OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER
            });
        }

        private ClassOwnership(String s, int i)
        {
            super(s, i);
        }


        // Unreferenced inner class com/google/common/reflect/Types$ClassOwnership$1LocalClass
        class _cls1LocalClass
        {

                _cls1LocalClass()
                {
                }
        }

    }


    static Type newArrayType(Type componentType)
    {
        if(componentType instanceof WildcardType)
        {
            WildcardType wildcard = (WildcardType)componentType;
            Type lowerBounds[] = wildcard.getLowerBounds();
            Preconditions.checkArgument(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
            if(lowerBounds.length == 1)
            {
                return supertypeOf(newArrayType(lowerBounds[0]));
            } else
            {
                Type upperBounds[] = wildcard.getUpperBounds();
                Preconditions.checkArgument(upperBounds.length == 1, "Wildcard should have only one upper bound.");
                return subtypeOf(newArrayType(upperBounds[0]));
            }
        } else
        {
            return JavaVersion.CURRENT.newArrayType(componentType);
        }
    }

    static transient ParameterizedType newParameterizedTypeWithOwner(Type ownerType, Class rawType, Type arguments[])
    {
        if(ownerType == null)
        {
            return newParameterizedType(rawType, arguments);
        } else
        {
            Preconditions.checkNotNull(arguments);
            Preconditions.checkArgument(rawType.getEnclosingClass() != null, "Owner type for unenclosed %s", rawType);
            return new ParameterizedTypeImpl(ownerType, rawType, arguments);
        }
    }

    static transient ParameterizedType newParameterizedType(Class rawType, Type arguments[])
    {
        return new ParameterizedTypeImpl(ClassOwnership.JVM_BEHAVIOR.getOwnerType(rawType), rawType, arguments);
    }

    static transient TypeVariable newArtificialTypeVariable(GenericDeclaration declaration, String name, Type bounds[])
    {
        return newTypeVariableImpl(declaration, name, bounds.length != 0 ? bounds : (new Type[] {
            java/lang/Object
        }));
    }

    static WildcardType subtypeOf(Type upperBound)
    {
        return new WildcardTypeImpl(new Type[0], new Type[] {
            upperBound
        });
    }

    static WildcardType supertypeOf(Type lowerBound)
    {
        return new WildcardTypeImpl(new Type[] {
            lowerBound
        }, new Type[] {
            java/lang/Object
        });
    }

    static String toString(Type type)
    {
        return (type instanceof Class) ? ((Class)type).getName() : type.toString();
    }

    static Type getComponentType(Type type)
    {
        Preconditions.checkNotNull(type);
        AtomicReference result = new AtomicReference();
        (new TypeVisitor(result) {

            void visitTypeVariable(TypeVariable t)
            {
                result.set(Types.subtypeOfComponentType(t.getBounds()));
            }

            void visitWildcardType(WildcardType t)
            {
                result.set(Types.subtypeOfComponentType(t.getUpperBounds()));
            }

            void visitGenericArrayType(GenericArrayType t)
            {
                result.set(t.getGenericComponentType());
            }

            void visitClass(Class t)
            {
                result.set(t.getComponentType());
            }

            final AtomicReference val$result;

            
            {
                result = atomicreference;
                super();
            }
        }
).visit(new Type[] {
            type
        });
        return (Type)result.get();
    }

    private static Type subtypeOfComponentType(Type bounds[])
    {
        Type atype[] = bounds;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type bound = atype[j];
            Type componentType = getComponentType(bound);
            if(componentType != null)
            {
                if(componentType instanceof Class)
                {
                    Class componentClass = (Class)componentType;
                    if(componentClass.isPrimitive())
                        return componentClass;
                }
                return subtypeOf(componentType);
            }
        }

        return null;
    }

    private static TypeVariable newTypeVariableImpl(GenericDeclaration genericDeclaration, String name, Type bounds[])
    {
        TypeVariableImpl typeVariableImpl = new TypeVariableImpl(genericDeclaration, name, bounds);
        TypeVariable typeVariable = (TypeVariable)Reflection.newProxy(java/lang/reflect/TypeVariable, new TypeVariableInvocationHandler(typeVariableImpl));
        return typeVariable;
    }

    private static Type[] toArray(Collection types)
    {
        return (Type[])types.toArray(new Type[types.size()]);
    }

    private static Iterable filterUpperBounds(Iterable bounds)
    {
        return Iterables.filter(bounds, Predicates.not(Predicates.equalTo(java/lang/Object)));
    }

    private static void disallowPrimitiveType(Type types[], String usedAs)
    {
        Type atype[] = types;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type type = atype[j];
            if(type instanceof Class)
            {
                Class cls = (Class)type;
                Preconditions.checkArgument(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, usedAs);
            }
        }

    }

    static Class getArrayClass(Class componentType)
    {
        return Array.newInstance(componentType, 0).getClass();
    }

    private Types()
    {
    }

    private static final Function TYPE_NAME = new Function() {

        public String apply(Type from)
        {
            return JavaVersion.CURRENT.typeName(from);
        }

        public volatile Object apply(Object obj)
        {
            return apply((Type)obj);
        }

    }
;
    private static final Joiner COMMA_JOINER = Joiner.on(", ").useForNull("null");







}
