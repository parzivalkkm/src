// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeToken.java

package com.google.common.reflect;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.lang.reflect.*;
import java.util.*;

// Referenced classes of package com.google.common.reflect:
//            TypeCapture, TypeResolver, TypeParameter, Types, 
//            Invokable, TypeVisitor

public abstract class TypeToken extends TypeCapture
    implements Serializable
{
    private static abstract class TypeCollector
    {
        private static class ForwardingTypeCollector extends TypeCollector
        {

            Class getRawType(Object type)
            {
                return _flddelegate.getRawType(type);
            }

            Iterable getInterfaces(Object type)
            {
                return _flddelegate.getInterfaces(type);
            }

            Object getSuperclass(Object type)
            {
                return _flddelegate.getSuperclass(type);
            }

            private final TypeCollector _flddelegate;

            ForwardingTypeCollector(TypeCollector delegate)
            {
                _flddelegate = delegate;
            }
        }


        final TypeCollector classesOnly()
        {
            return new ForwardingTypeCollector(this) {

                Iterable getInterfaces(Object type)
                {
                    return ImmutableSet.of();
                }

                ImmutableList collectTypes(Iterable types)
                {
                    com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator iterator = types.iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        Object type = iterator.next();
                        if(!getRawType(type).isInterface())
                            builder.add(type);
                    } while(true);
                    return super.collectTypes(builder.build());
                }

                final TypeCollector this$0;

                
                {
                    this.this$0 = TypeCollector.this;
                    super(delegate);
                }
            }
;
        }

        final ImmutableList collectTypes(Object type)
        {
            return collectTypes(((Iterable) (ImmutableList.of(type))));
        }

        ImmutableList collectTypes(Iterable types)
        {
            Map map = Maps.newHashMap();
            Object type;
            for(Iterator iterator = types.iterator(); iterator.hasNext(); collectTypes(type, map))
                type = iterator.next();

            return sortKeysByValue(map, Ordering.natural().reverse());
        }

        private int collectTypes(Object type, Map map)
        {
            Integer existing = (Integer)map.get(type);
            if(existing != null)
                return existing.intValue();
            int aboveMe = getRawType(type).isInterface() ? 1 : 0;
            for(Iterator iterator = getInterfaces(type).iterator(); iterator.hasNext();)
            {
                Object interfaceType = iterator.next();
                aboveMe = Math.max(aboveMe, collectTypes(interfaceType, map));
            }

            Object superclass = getSuperclass(type);
            if(superclass != null)
                aboveMe = Math.max(aboveMe, collectTypes(superclass, map));
            map.put(type, Integer.valueOf(aboveMe + 1));
            return aboveMe + 1;
        }

        private static ImmutableList sortKeysByValue(Map map, Comparator valueComparator)
        {
            Ordering keyOrdering = new Ordering(valueComparator, map) {

                public int compare(Object left, Object right)
                {
                    return valueComparator.compare(map.get(left), map.get(right));
                }

                final Comparator val$valueComparator;
                final Map val$map;

                
                {
                    valueComparator = comparator;
                    map = map1;
                    super();
                }
            }
;
            return keyOrdering.immutableSortedCopy(map.keySet());
        }

        abstract Class getRawType(Object obj);

        abstract Iterable getInterfaces(Object obj);

        abstract Object getSuperclass(Object obj);

        static final TypeCollector FOR_GENERIC_TYPE = new TypeCollector() {

            Class getRawType(TypeToken type)
            {
                return type.getRawType();
            }

            Iterable getInterfaces(TypeToken type)
            {
                return type.getGenericInterfaces();
            }

            TypeToken getSuperclass(TypeToken type)
            {
                return type.getGenericSuperclass();
            }

            volatile Object getSuperclass(Object obj)
            {
                return getSuperclass((TypeToken)obj);
            }

            volatile Iterable getInterfaces(Object obj)
            {
                return getInterfaces((TypeToken)obj);
            }

            volatile Class getRawType(Object obj)
            {
                return getRawType((TypeToken)obj);
            }

        }
;
        static final TypeCollector FOR_RAW_TYPE = new TypeCollector() {

            Class getRawType(Class type)
            {
                return type;
            }

            Iterable getInterfaces(Class type)
            {
                return Arrays.asList(type.getInterfaces());
            }

            Class getSuperclass(Class type)
            {
                return type.getSuperclass();
            }

            volatile Object getSuperclass(Object obj)
            {
                return getSuperclass((Class)obj);
            }

            volatile Iterable getInterfaces(Object obj)
            {
                return getInterfaces((Class)obj);
            }

            volatile Class getRawType(Object obj)
            {
                return getRawType((Class)obj);
            }

        }
;


        private TypeCollector()
        {
        }

    }

    private static final class SimpleTypeToken extends TypeToken
    {

        private static final long serialVersionUID = 0L;

        SimpleTypeToken(Type type)
        {
            super(type, null);
        }
    }

    private static class Bounds
    {

        boolean isSubtypeOf(Type supertype)
        {
            Type atype[] = bounds;
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type bound = atype[j];
                if(TypeToken.of(bound).isSubtypeOf(supertype) == target)
                    return target;
            }

            return !target;
        }

        boolean isSupertypeOf(Type subtype)
        {
            TypeToken type = TypeToken.of(subtype);
            Type atype[] = bounds;
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type bound = atype[j];
                if(type.isSubtypeOf(bound) == target)
                    return target;
            }

            return !target;
        }

        private final Type bounds[];
        private final boolean target;

        Bounds(Type bounds[], boolean target)
        {
            this.bounds = bounds;
            this.target = target;
        }
    }

    private static abstract class TypeFilter extends Enum
        implements Predicate
    {

        public static TypeFilter[] values()
        {
            return (TypeFilter[])$VALUES.clone();
        }

        public static TypeFilter valueOf(String name)
        {
            return (TypeFilter)Enum.valueOf(com/google/common/reflect/TypeToken$TypeFilter, name);
        }

        public static final TypeFilter IGNORE_TYPE_VARIABLE_OR_WILDCARD;
        public static final TypeFilter INTERFACE_ONLY;
        private static final TypeFilter $VALUES[];

        static 
        {
            IGNORE_TYPE_VARIABLE_OR_WILDCARD = new TypeFilter("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0) {

                public boolean apply(TypeToken type)
                {
                    return !(type.runtimeType instanceof TypeVariable) && !(type.runtimeType instanceof WildcardType);
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((TypeToken)obj);
                }

            }
;
            INTERFACE_ONLY = new TypeFilter("INTERFACE_ONLY", 1) {

                public boolean apply(TypeToken type)
                {
                    return type.getRawType().isInterface();
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((TypeToken)obj);
                }

            }
;
            $VALUES = (new TypeFilter[] {
                IGNORE_TYPE_VARIABLE_OR_WILDCARD, INTERFACE_ONLY
            });
        }

        private TypeFilter(String s, int i)
        {
            super(s, i);
        }

    }

    private final class ClassSet extends TypeSet
    {

        protected Set _mthdelegate()
        {
            ImmutableSet result = classes;
            if(result == null)
            {
                ImmutableList collectedTypes = TypeCollector.FOR_GENERIC_TYPE.classesOnly().collectTypes(TypeToken.this);
                return classes = FluentIterable.from(collectedTypes).filter(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).toSet();
            } else
            {
                return result;
            }
        }

        public TypeSet classes()
        {
            return this;
        }

        public Set rawTypes()
        {
            ImmutableList collectedTypes = TypeCollector.FOR_RAW_TYPE.classesOnly().collectTypes(getRawTypes());
            return ImmutableSet.copyOf(collectedTypes);
        }

        public TypeSet interfaces()
        {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        private Object readResolve()
        {
            return getTypes().classes();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private transient ImmutableSet classes;
        private static final long serialVersionUID = 0L;
        final TypeToken this$0;

        private ClassSet()
        {
            this$0 = TypeToken.this;
            super();
        }

    }

    private final class InterfaceSet extends TypeSet
    {

        protected Set _mthdelegate()
        {
            ImmutableSet result = interfaces;
            if(result == null)
                return interfaces = FluentIterable.from(allTypes).filter(TypeFilter.INTERFACE_ONLY).toSet();
            else
                return result;
        }

        public TypeSet interfaces()
        {
            return this;
        }

        public Set rawTypes()
        {
            ImmutableList collectedTypes = TypeCollector.FOR_RAW_TYPE.collectTypes(getRawTypes());
            return FluentIterable.from(collectedTypes).filter(new Predicate() {

                public boolean apply(Class type)
                {
                    return type.isInterface();
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((Class)obj);
                }

                final InterfaceSet this$1;

                
                {
                    this.this$1 = InterfaceSet.this;
                    super();
                }
            }
).toSet();
        }

        public TypeSet classes()
        {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        private Object readResolve()
        {
            return getTypes().interfaces();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final transient TypeSet allTypes;
        private transient ImmutableSet interfaces;
        private static final long serialVersionUID = 0L;
        final TypeToken this$0;

        InterfaceSet(TypeSet allTypes)
        {
            this$0 = TypeToken.this;
            super();
            this.allTypes = allTypes;
        }
    }

    public class TypeSet extends ForwardingSet
        implements Serializable
    {

        public TypeSet interfaces()
        {
            return new InterfaceSet(this);
        }

        public TypeSet classes()
        {
            return new ClassSet();
        }

        protected Set _mthdelegate()
        {
            ImmutableSet filteredTypes = types;
            if(filteredTypes == null)
            {
                ImmutableList collectedTypes = TypeCollector.FOR_GENERIC_TYPE.collectTypes(TypeToken.this);
                return types = FluentIterable.from(collectedTypes).filter(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).toSet();
            } else
            {
                return filteredTypes;
            }
        }

        public Set rawTypes()
        {
            ImmutableList collectedTypes = TypeCollector.FOR_RAW_TYPE.collectTypes(getRawTypes());
            return ImmutableSet.copyOf(collectedTypes);
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private transient ImmutableSet types;
        private static final long serialVersionUID = 0L;
        final TypeToken this$0;

        TypeSet()
        {
            this.this$0 = TypeToken.this;
            super();
        }
    }


    protected TypeToken()
    {
        runtimeType = capture();
        Preconditions.checkState(!(runtimeType instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", runtimeType);
    }

    protected TypeToken(Class declaringClass)
    {
        Type captured = super.capture();
        if(captured instanceof Class)
            runtimeType = captured;
        else
            runtimeType = TypeResolver.covariantly(declaringClass).resolveType(captured);
    }

    private TypeToken(Type type)
    {
        runtimeType = (Type)Preconditions.checkNotNull(type);
    }

    public static TypeToken of(Class type)
    {
        return new SimpleTypeToken(type);
    }

    public static TypeToken of(Type type)
    {
        return new SimpleTypeToken(type);
    }

    public final Class getRawType()
    {
        Class rawType = (Class)getRawTypes().iterator().next();
        Class result = rawType;
        return result;
    }

    public final Type getType()
    {
        return runtimeType;
    }

    public final TypeToken where(TypeParameter typeParam, TypeToken typeArg)
    {
        TypeResolver resolver = (new TypeResolver()).where(ImmutableMap.of(new TypeResolver.TypeVariableKey(typeParam.typeVariable), typeArg.runtimeType));
        return new SimpleTypeToken(resolver.resolveType(runtimeType));
    }

    public final TypeToken where(TypeParameter typeParam, Class typeArg)
    {
        return where(typeParam, of(typeArg));
    }

    public final TypeToken resolveType(Type type)
    {
        Preconditions.checkNotNull(type);
        return of(getInvariantTypeResolver().resolveType(type));
    }

    private TypeToken resolveSupertype(Type type)
    {
        TypeToken supertype = of(getCovariantTypeResolver().resolveType(type));
        supertype.covariantTypeResolver = covariantTypeResolver;
        supertype.invariantTypeResolver = invariantTypeResolver;
        return supertype;
    }

    final TypeToken getGenericSuperclass()
    {
        if(runtimeType instanceof TypeVariable)
            return boundAsSuperclass(((TypeVariable)runtimeType).getBounds()[0]);
        if(runtimeType instanceof WildcardType)
            return boundAsSuperclass(((WildcardType)runtimeType).getUpperBounds()[0]);
        Type superclass = getRawType().getGenericSuperclass();
        if(superclass == null)
        {
            return null;
        } else
        {
            TypeToken superToken = resolveSupertype(superclass);
            return superToken;
        }
    }

    private TypeToken boundAsSuperclass(Type bound)
    {
        TypeToken token = of(bound);
        if(token.getRawType().isInterface())
        {
            return null;
        } else
        {
            TypeToken superclass = token;
            return superclass;
        }
    }

    final ImmutableList getGenericInterfaces()
    {
        if(runtimeType instanceof TypeVariable)
            return boundsAsInterfaces(((TypeVariable)runtimeType).getBounds());
        if(runtimeType instanceof WildcardType)
            return boundsAsInterfaces(((WildcardType)runtimeType).getUpperBounds());
        com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
        Type atype[] = getRawType().getGenericInterfaces();
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type interfaceType = atype[j];
            TypeToken resolvedInterface = resolveSupertype(interfaceType);
            builder.add(resolvedInterface);
        }

        return builder.build();
    }

    private ImmutableList boundsAsInterfaces(Type bounds[])
    {
        com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
        Type atype[] = bounds;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type bound = atype[j];
            TypeToken boundType = of(bound);
            if(boundType.getRawType().isInterface())
                builder.add(boundType);
        }

        return builder.build();
    }

    public final TypeSet getTypes()
    {
        return new TypeSet();
    }

    public final TypeToken getSupertype(Class superclass)
    {
        Preconditions.checkArgument(someRawTypeIsSubclassOf(superclass), "%s is not a super class of %s", superclass, this);
        if(runtimeType instanceof TypeVariable)
            return getSupertypeFromUpperBounds(superclass, ((TypeVariable)runtimeType).getBounds());
        if(runtimeType instanceof WildcardType)
            return getSupertypeFromUpperBounds(superclass, ((WildcardType)runtimeType).getUpperBounds());
        if(superclass.isArray())
        {
            return getArraySupertype(superclass);
        } else
        {
            TypeToken supertype = resolveSupertype(toGenericType(superclass).runtimeType);
            return supertype;
        }
    }

    public final TypeToken getSubtype(Class subclass)
    {
        Preconditions.checkArgument(!(runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        if(runtimeType instanceof WildcardType)
            return getSubtypeFromLowerBounds(subclass, ((WildcardType)runtimeType).getLowerBounds());
        if(isArray())
        {
            return getArraySubtype(subclass);
        } else
        {
            Preconditions.checkArgument(getRawType().isAssignableFrom(subclass), "%s isn't a subclass of %s", subclass, this);
            Type resolvedTypeArgs = resolveTypeArgsForSubclass(subclass);
            TypeToken subtype = of(resolvedTypeArgs);
            Preconditions.checkArgument(subtype.isSubtypeOf(this), "%s does not appear to be a subtype of %s", subtype, this);
            return subtype;
        }
    }

    public final boolean isSupertypeOf(TypeToken type)
    {
        return type.isSubtypeOf(getType());
    }

    public final boolean isSupertypeOf(Type type)
    {
        return of(type).isSubtypeOf(getType());
    }

    public final boolean isSubtypeOf(TypeToken type)
    {
        return isSubtypeOf(type.getType());
    }

    public final boolean isSubtypeOf(Type supertype)
    {
        Preconditions.checkNotNull(supertype);
        if(supertype instanceof WildcardType)
            return any(((WildcardType)supertype).getLowerBounds()).isSupertypeOf(runtimeType);
        if(runtimeType instanceof WildcardType)
            return any(((WildcardType)runtimeType).getUpperBounds()).isSubtypeOf(supertype);
        if(runtimeType instanceof TypeVariable)
            return runtimeType.equals(supertype) || any(((TypeVariable)runtimeType).getBounds()).isSubtypeOf(supertype);
        if(runtimeType instanceof GenericArrayType)
            return of(supertype).isSupertypeOfArray((GenericArrayType)runtimeType);
        if(supertype instanceof Class)
            return someRawTypeIsSubclassOf((Class)supertype);
        if(supertype instanceof ParameterizedType)
            return isSubtypeOfParameterizedType((ParameterizedType)supertype);
        if(supertype instanceof GenericArrayType)
            return isSubtypeOfArrayType((GenericArrayType)supertype);
        else
            return false;
    }

    public final boolean isArray()
    {
        return getComponentType() != null;
    }

    public final boolean isPrimitive()
    {
        return (runtimeType instanceof Class) && ((Class)runtimeType).isPrimitive();
    }

    public final TypeToken wrap()
    {
        if(isPrimitive())
        {
            Class type = (Class)runtimeType;
            return of(Primitives.wrap(type));
        } else
        {
            return this;
        }
    }

    private boolean isWrapper()
    {
        return Primitives.allWrapperTypes().contains(runtimeType);
    }

    public final TypeToken unwrap()
    {
        if(isWrapper())
        {
            Class type = (Class)runtimeType;
            return of(Primitives.unwrap(type));
        } else
        {
            return this;
        }
    }

    public final TypeToken getComponentType()
    {
        Type componentType = Types.getComponentType(runtimeType);
        if(componentType == null)
            return null;
        else
            return of(componentType);
    }

    public final Invokable method(Method method)
    {
        Preconditions.checkArgument(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new Invokable.MethodInvokable(method) {

            Type getGenericReturnType()
            {
                return getCovariantTypeResolver().resolveType(super.getGenericReturnType());
            }

            Type[] getGenericParameterTypes()
            {
                return getInvariantTypeResolver().resolveTypesInPlace(super.getGenericParameterTypes());
            }

            Type[] getGenericExceptionTypes()
            {
                return getCovariantTypeResolver().resolveTypesInPlace(super.getGenericExceptionTypes());
            }

            public TypeToken getOwnerType()
            {
                return TypeToken.this;
            }

            public String toString()
            {
                return (new StringBuilder()).append(getOwnerType()).append(".").append(super.toString()).toString();
            }

            final TypeToken this$0;

            
            {
                this.this$0 = TypeToken.this;
                super(method);
            }
        }
;
    }

    public final Invokable constructor(Constructor constructor)
    {
        Preconditions.checkArgument(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new Invokable.ConstructorInvokable(constructor) {

            Type getGenericReturnType()
            {
                return getCovariantTypeResolver().resolveType(super.getGenericReturnType());
            }

            Type[] getGenericParameterTypes()
            {
                return getInvariantTypeResolver().resolveTypesInPlace(super.getGenericParameterTypes());
            }

            Type[] getGenericExceptionTypes()
            {
                return getCovariantTypeResolver().resolveTypesInPlace(super.getGenericExceptionTypes());
            }

            public TypeToken getOwnerType()
            {
                return TypeToken.this;
            }

            public String toString()
            {
                return (new StringBuilder()).append(getOwnerType()).append("(").append(Joiner.on(", ").join(getGenericParameterTypes())).append(")").toString();
            }

            final TypeToken this$0;

            
            {
                this.this$0 = TypeToken.this;
                super(constructor);
            }
        }
;
    }

    public boolean equals(Object o)
    {
        if(o instanceof TypeToken)
        {
            TypeToken that = (TypeToken)o;
            return runtimeType.equals(that.runtimeType);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return runtimeType.hashCode();
    }

    public String toString()
    {
        return Types.toString(runtimeType);
    }

    protected Object writeReplace()
    {
        return of((new TypeResolver()).resolveType(runtimeType));
    }

    final TypeToken rejectTypeVariables()
    {
        (new TypeVisitor() {

            void visitTypeVariable(TypeVariable type)
            {
                throw new IllegalArgumentException((new StringBuilder()).append(runtimeType).append("contains a type variable and is not safe for the operation").toString());
            }

            void visitWildcardType(WildcardType type)
            {
                visit(type.getLowerBounds());
                visit(type.getUpperBounds());
            }

            void visitParameterizedType(ParameterizedType type)
            {
                visit(type.getActualTypeArguments());
                visit(new Type[] {
                    type.getOwnerType()
                });
            }

            void visitGenericArrayType(GenericArrayType type)
            {
                visit(new Type[] {
                    type.getGenericComponentType()
                });
            }

            final TypeToken this$0;

            
            {
                this.this$0 = TypeToken.this;
                super();
            }
        }
).visit(new Type[] {
            runtimeType
        });
        return this;
    }

    private boolean someRawTypeIsSubclassOf(Class superclass)
    {
        for(UnmodifiableIterator unmodifiableiterator = getRawTypes().iterator(); unmodifiableiterator.hasNext();)
        {
            Class rawType = (Class)unmodifiableiterator.next();
            if(superclass.isAssignableFrom(rawType))
                return true;
        }

        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType supertype)
    {
        Class matchedClass = of(supertype).getRawType();
        if(!someRawTypeIsSubclassOf(matchedClass))
            return false;
        TypeVariable typeVars[] = matchedClass.getTypeParameters();
        Type supertypeArgs[] = supertype.getActualTypeArguments();
        for(int i = 0; i < typeVars.length; i++)
        {
            Type subtypeParam = getCovariantTypeResolver().resolveType(typeVars[i]);
            if(!of(subtypeParam).is(supertypeArgs[i], typeVars[i]))
                return false;
        }

        return Modifier.isStatic(((Class)supertype.getRawType()).getModifiers()) || supertype.getOwnerType() == null || isOwnedBySubtypeOf(supertype.getOwnerType());
    }

    private boolean isSubtypeOfArrayType(GenericArrayType supertype)
    {
        if(runtimeType instanceof Class)
        {
            Class fromClass = (Class)runtimeType;
            if(!fromClass.isArray())
                return false;
            else
                return of(fromClass.getComponentType()).isSubtypeOf(supertype.getGenericComponentType());
        }
        if(runtimeType instanceof GenericArrayType)
        {
            GenericArrayType fromArrayType = (GenericArrayType)runtimeType;
            return of(fromArrayType.getGenericComponentType()).isSubtypeOf(supertype.getGenericComponentType());
        } else
        {
            return false;
        }
    }

    private boolean isSupertypeOfArray(GenericArrayType subtype)
    {
        if(runtimeType instanceof Class)
        {
            Class thisClass = (Class)runtimeType;
            if(!thisClass.isArray())
                return thisClass.isAssignableFrom([Ljava/lang/Object;);
            else
                return of(subtype.getGenericComponentType()).isSubtypeOf(thisClass.getComponentType());
        }
        if(runtimeType instanceof GenericArrayType)
            return of(subtype.getGenericComponentType()).isSubtypeOf(((GenericArrayType)runtimeType).getGenericComponentType());
        else
            return false;
    }

    private boolean is(Type formalType, TypeVariable declaration)
    {
        if(runtimeType.equals(formalType))
            return true;
        if(formalType instanceof WildcardType)
        {
            WildcardType your = canonicalizeWildcardType(declaration, (WildcardType)formalType);
            return every(your.getUpperBounds()).isSupertypeOf(runtimeType) && every(your.getLowerBounds()).isSubtypeOf(runtimeType);
        } else
        {
            return canonicalizeWildcardsInType(runtimeType).equals(canonicalizeWildcardsInType(formalType));
        }
    }

    private static Type canonicalizeTypeArg(TypeVariable declaration, Type typeArg)
    {
        return ((Type) ((typeArg instanceof WildcardType) ? canonicalizeWildcardType(declaration, (WildcardType)typeArg) : canonicalizeWildcardsInType(typeArg)));
    }

    private static Type canonicalizeWildcardsInType(Type type)
    {
        if(type instanceof ParameterizedType)
            return canonicalizeWildcardsInParameterizedType((ParameterizedType)type);
        if(type instanceof GenericArrayType)
            return Types.newArrayType(canonicalizeWildcardsInType(((GenericArrayType)type).getGenericComponentType()));
        else
            return type;
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable declaration, WildcardType type)
    {
        Type declared[] = declaration.getBounds();
        List upperBounds = new ArrayList();
        Type atype[] = type.getUpperBounds();
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type bound = atype[j];
            if(!any(declared).isSubtypeOf(bound))
                upperBounds.add(canonicalizeWildcardsInType(bound));
        }

        return new Types.WildcardTypeImpl(type.getLowerBounds(), (Type[])upperBounds.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType type)
    {
        Class rawType = (Class)type.getRawType();
        TypeVariable typeVars[] = rawType.getTypeParameters();
        Type typeArgs[] = type.getActualTypeArguments();
        for(int i = 0; i < typeArgs.length; i++)
            typeArgs[i] = canonicalizeTypeArg(typeVars[i], typeArgs[i]);

        return Types.newParameterizedTypeWithOwner(type.getOwnerType(), rawType, typeArgs);
    }

    private static Bounds every(Type bounds[])
    {
        return new Bounds(bounds, false);
    }

    private static Bounds any(Type bounds[])
    {
        return new Bounds(bounds, true);
    }

    private ImmutableSet getRawTypes()
    {
        final com.google.common.collect.ImmutableSet.Builder builder = ImmutableSet.builder();
        (new TypeVisitor() {

            void visitTypeVariable(TypeVariable t)
            {
                visit(t.getBounds());
            }

            void visitWildcardType(WildcardType t)
            {
                visit(t.getUpperBounds());
            }

            void visitParameterizedType(ParameterizedType t)
            {
                builder.add((Class)t.getRawType());
            }

            void visitClass(Class t)
            {
                builder.add(t);
            }

            void visitGenericArrayType(GenericArrayType t)
            {
                builder.add(Types.getArrayClass(TypeToken.of(t.getGenericComponentType()).getRawType()));
            }

            final com.google.common.collect.ImmutableSet.Builder val$builder;
            final TypeToken this$0;

            
            {
                this.this$0 = TypeToken.this;
                builder = builder1;
                super();
            }
        }
).visit(new Type[] {
            runtimeType
        });
        ImmutableSet result = builder.build();
        return result;
    }

    private boolean isOwnedBySubtypeOf(Type supertype)
    {
        for(Iterator iterator = getTypes().iterator(); iterator.hasNext();)
        {
            TypeToken type = (TypeToken)iterator.next();
            Type ownerType = type.getOwnerTypeIfPresent();
            if(ownerType != null && of(ownerType).isSubtypeOf(supertype))
                return true;
        }

        return false;
    }

    private Type getOwnerTypeIfPresent()
    {
        if(runtimeType instanceof ParameterizedType)
            return ((ParameterizedType)runtimeType).getOwnerType();
        if(runtimeType instanceof Class)
            return ((Class)runtimeType).getEnclosingClass();
        else
            return null;
    }

    static TypeToken toGenericType(Class cls)
    {
        if(cls.isArray())
        {
            Type arrayOfGenericType = Types.newArrayType(toGenericType(cls.getComponentType()).runtimeType);
            TypeToken result = of(arrayOfGenericType);
            return result;
        }
        TypeVariable typeParams[] = cls.getTypeParameters();
        Type ownerType = !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers()) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        if(typeParams.length > 0 || ownerType != null && ownerType != cls.getEnclosingClass())
        {
            TypeToken type = of(Types.newParameterizedTypeWithOwner(ownerType, cls, typeParams));
            return type;
        } else
        {
            return of(cls);
        }
    }

    private TypeResolver getCovariantTypeResolver()
    {
        TypeResolver resolver = covariantTypeResolver;
        if(resolver == null)
            resolver = covariantTypeResolver = TypeResolver.covariantly(runtimeType);
        return resolver;
    }

    private TypeResolver getInvariantTypeResolver()
    {
        TypeResolver resolver = invariantTypeResolver;
        if(resolver == null)
            resolver = invariantTypeResolver = TypeResolver.invariantly(runtimeType);
        return resolver;
    }

    private TypeToken getSupertypeFromUpperBounds(Class supertype, Type upperBounds[])
    {
        Type atype[] = upperBounds;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type upperBound = atype[j];
            TypeToken bound = of(upperBound);
            if(bound.isSubtypeOf(supertype))
            {
                TypeToken result = bound.getSupertype(supertype);
                return result;
            }
        }

        throw new IllegalArgumentException((new StringBuilder()).append(supertype).append(" isn't a super type of ").append(this).toString());
    }

    private TypeToken getSubtypeFromLowerBounds(Class subclass, Type lowerBounds[])
    {
        Type atype[] = lowerBounds;
        int i = atype.length;
        int j = 0;
        if(j < i)
        {
            Type lowerBound = atype[j];
            TypeToken bound = of(lowerBound);
            return bound.getSubtype(subclass);
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append(subclass).append(" isn't a subclass of ").append(this).toString());
        }
    }

    private TypeToken getArraySupertype(Class supertype)
    {
        TypeToken componentType = (TypeToken)Preconditions.checkNotNull(getComponentType(), "%s isn't a super type of %s", supertype, this);
        TypeToken componentSupertype = componentType.getSupertype(supertype.getComponentType());
        TypeToken result = of(newArrayClassOrGenericArrayType(componentSupertype.runtimeType));
        return result;
    }

    private TypeToken getArraySubtype(Class subclass)
    {
        TypeToken componentSubtype = getComponentType().getSubtype(subclass.getComponentType());
        TypeToken result = of(newArrayClassOrGenericArrayType(componentSubtype.runtimeType));
        return result;
    }

    private Type resolveTypeArgsForSubclass(Class subclass)
    {
        if((runtimeType instanceof Class) && (subclass.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0))
        {
            return subclass;
        } else
        {
            TypeToken genericSubtype = toGenericType(subclass);
            Type supertypeWithArgsFromSubtype = genericSubtype.getSupertype(getRawType()).runtimeType;
            return (new TypeResolver()).where(supertypeWithArgsFromSubtype, runtimeType).resolveType(genericSubtype.runtimeType);
        }
    }

    private static Type newArrayClassOrGenericArrayType(Type componentType)
    {
        return Types.JavaVersion.JAVA7.newArrayType(componentType);
    }


    private final Type runtimeType;
    private transient TypeResolver invariantTypeResolver;
    private transient TypeResolver covariantTypeResolver;
    private static final long serialVersionUID = 0x327b23b1befe387cL;




}
