// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeResolver.java

package com.google.common.reflect;

import com.google.common.base.*;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

// Referenced classes of package com.google.common.reflect:
//            Types, TypeVisitor

public final class TypeResolver
{
    static final class TypeVariableKey
    {

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                var.getGenericDeclaration(), var.getName()
            });
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof TypeVariableKey)
            {
                TypeVariableKey that = (TypeVariableKey)obj;
                return equalsTypeVariable(that.var);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return var.toString();
        }

        static TypeVariableKey forLookup(Type t)
        {
            if(t instanceof TypeVariable)
                return new TypeVariableKey((TypeVariable)t);
            else
                return null;
        }

        boolean equalsType(Type type)
        {
            if(type instanceof TypeVariable)
                return equalsTypeVariable((TypeVariable)type);
            else
                return false;
        }

        private boolean equalsTypeVariable(TypeVariable that)
        {
            return var.getGenericDeclaration().equals(that.getGenericDeclaration()) && var.getName().equals(that.getName());
        }

        private final TypeVariable var;

        TypeVariableKey(TypeVariable var)
        {
            this.var = (TypeVariable)Preconditions.checkNotNull(var);
        }
    }

    private static class WildcardCapturer
    {

        final Type capture(Type type)
        {
            Preconditions.checkNotNull(type);
            if(type instanceof Class)
                return type;
            if(type instanceof TypeVariable)
                return type;
            if(type instanceof GenericArrayType)
            {
                GenericArrayType arrayType = (GenericArrayType)type;
                return Types.newArrayType(notForTypeVariable().capture(arrayType.getGenericComponentType()));
            }
            if(type instanceof ParameterizedType)
            {
                ParameterizedType parameterizedType = (ParameterizedType)type;
                Class rawType = (Class)parameterizedType.getRawType();
                TypeVariable typeVars[] = rawType.getTypeParameters();
                Type typeArgs[] = parameterizedType.getActualTypeArguments();
                for(int i = 0; i < typeArgs.length; i++)
                    typeArgs[i] = forTypeVariable(typeVars[i]).capture(typeArgs[i]);

                return Types.newParameterizedTypeWithOwner(notForTypeVariable().captureNullable(parameterizedType.getOwnerType()), rawType, typeArgs);
            }
            if(type instanceof WildcardType)
            {
                WildcardType wildcardType = (WildcardType)type;
                Type lowerBounds[] = wildcardType.getLowerBounds();
                if(lowerBounds.length == 0)
                    return captureAsTypeVariable(wildcardType.getUpperBounds());
                else
                    return type;
            } else
            {
                throw new AssertionError("must have been one of the known types");
            }
        }

        TypeVariable captureAsTypeVariable(Type upperBounds[])
        {
            String name = (new StringBuilder()).append("capture#").append(id.incrementAndGet()).append("-of ? extends ").append(Joiner.on('&').join(upperBounds)).toString();
            return Types.newArtificialTypeVariable(com/google/common/reflect/TypeResolver$WildcardCapturer, name, upperBounds);
        }

        private WildcardCapturer forTypeVariable(TypeVariable typeParam)
        {
            return new WildcardCapturer(typeParam) {

                TypeVariable captureAsTypeVariable(Type upperBounds[])
                {
                    Set combined = new LinkedHashSet(Arrays.asList(upperBounds));
                    combined.addAll(Arrays.asList(typeParam.getBounds()));
                    if(combined.size() > 1)
                        combined.remove(java/lang/Object);
                    return captureAsTypeVariable((Type[])combined.toArray(new Type[0]));
                }

                final TypeVariable val$typeParam;
                final WildcardCapturer this$0;

                
                {
                    this.this$0 = WildcardCapturer.this;
                    typeParam = typevariable;
                    super(id, null);
                }
            }
;
        }

        private WildcardCapturer notForTypeVariable()
        {
            return new WildcardCapturer(id);
        }

        private Type captureNullable(Type type)
        {
            if(type == null)
                return null;
            else
                return capture(type);
        }

        static final WildcardCapturer INSTANCE = new WildcardCapturer();
        private final AtomicInteger id;


        private WildcardCapturer()
        {
            this(new AtomicInteger());
        }

        private WildcardCapturer(AtomicInteger id)
        {
            this.id = id;
        }

    }

    private static final class TypeMappingIntrospector extends TypeVisitor
    {

        static ImmutableMap getTypeMappings(Type contextType)
        {
            Preconditions.checkNotNull(contextType);
            TypeMappingIntrospector introspector = new TypeMappingIntrospector();
            introspector.visit(new Type[] {
                contextType
            });
            return ImmutableMap.copyOf(introspector.mappings);
        }

        void visitClass(Class clazz)
        {
            visit(new Type[] {
                clazz.getGenericSuperclass()
            });
            visit(clazz.getGenericInterfaces());
        }

        void visitParameterizedType(ParameterizedType parameterizedType)
        {
            Class rawClass = (Class)parameterizedType.getRawType();
            TypeVariable vars[] = rawClass.getTypeParameters();
            Type typeArgs[] = parameterizedType.getActualTypeArguments();
            Preconditions.checkState(vars.length == typeArgs.length);
            for(int i = 0; i < vars.length; i++)
                map(new TypeVariableKey(vars[i]), typeArgs[i]);

            visit(new Type[] {
                rawClass
            });
            visit(new Type[] {
                parameterizedType.getOwnerType()
            });
        }

        void visitTypeVariable(TypeVariable t)
        {
            visit(t.getBounds());
        }

        void visitWildcardType(WildcardType t)
        {
            visit(t.getUpperBounds());
        }

        private void map(TypeVariableKey var, Type arg)
        {
            if(mappings.containsKey(var))
                return;
            for(Type t = arg; t != null; t = (Type)mappings.get(TypeVariableKey.forLookup(t)))
                if(var.equalsType(t))
                {
                    for(Type x = arg; x != null; x = (Type)mappings.remove(TypeVariableKey.forLookup(x)));
                    return;
                }

            mappings.put(var, arg);
        }

        private final Map mappings = Maps.newHashMap();

        private TypeMappingIntrospector()
        {
        }
    }

    private static class TypeTable
    {

        final TypeTable where(Map mappings)
        {
            com.google.common.collect.ImmutableMap.Builder builder = ImmutableMap.builder();
            builder.putAll(map);
            TypeVariableKey variable;
            Type type;
            for(Iterator iterator = mappings.entrySet().iterator(); iterator.hasNext(); builder.put(variable, type))
            {
                java.util.Map.Entry mapping = (java.util.Map.Entry)iterator.next();
                variable = (TypeVariableKey)mapping.getKey();
                type = (Type)mapping.getValue();
                Preconditions.checkArgument(!variable.equalsType(type), "Type variable %s bound to itself", variable);
            }

            return new TypeTable(builder.build());
        }

        final Type resolve(final TypeVariable var)
        {
            final TypeTable unguarded = this;
            TypeTable guarded = new TypeTable() {

                public Type resolveInternal(TypeVariable intermediateVar, TypeTable forDependent)
                {
                    if(intermediateVar.getGenericDeclaration().equals(var.getGenericDeclaration()))
                        return intermediateVar;
                    else
                        return unguarded.resolveInternal(intermediateVar, forDependent);
                }

                final TypeVariable val$var;
                final TypeTable val$unguarded;
                final TypeTable this$0;

                
                {
                    this.this$0 = TypeTable.this;
                    var = typevariable;
                    unguarded = typetable;
                    super();
                }
            }
;
            return resolveInternal(var, guarded);
        }

        Type resolveInternal(TypeVariable var, TypeTable forDependants)
        {
            Type type = (Type)map.get(new TypeVariableKey(var));
            if(type == null)
            {
                Type bounds[] = var.getBounds();
                if(bounds.length == 0)
                    return var;
                Type resolvedBounds[] = (new TypeResolver(forDependants)).resolveTypes(bounds);
                if(Types.NativeTypeVariableEquals.NATIVE_TYPE_VARIABLE_ONLY && Arrays.equals(bounds, resolvedBounds))
                    return var;
                else
                    return Types.newArtificialTypeVariable(var.getGenericDeclaration(), var.getName(), resolvedBounds);
            } else
            {
                return (new TypeResolver(forDependants)).resolveType(type);
            }
        }

        private final ImmutableMap map;

        TypeTable()
        {
            map = ImmutableMap.of();
        }

        private TypeTable(ImmutableMap map)
        {
            this.map = map;
        }
    }


    public TypeResolver()
    {
        typeTable = new TypeTable();
    }

    private TypeResolver(TypeTable typeTable)
    {
        this.typeTable = typeTable;
    }

    static TypeResolver covariantly(Type contextType)
    {
        return (new TypeResolver()).where(TypeMappingIntrospector.getTypeMappings(contextType));
    }

    static TypeResolver invariantly(Type contextType)
    {
        Type invariantContext = WildcardCapturer.INSTANCE.capture(contextType);
        return (new TypeResolver()).where(TypeMappingIntrospector.getTypeMappings(invariantContext));
    }

    public TypeResolver where(Type formal, Type actual)
    {
        Map mappings = Maps.newHashMap();
        populateTypeMappings(mappings, (Type)Preconditions.checkNotNull(formal), (Type)Preconditions.checkNotNull(actual));
        return where(mappings);
    }

    TypeResolver where(Map mappings)
    {
        return new TypeResolver(typeTable.where(mappings));
    }

    private static void populateTypeMappings(Map mappings, Type from, Type to)
    {
        if(from.equals(to))
        {
            return;
        } else
        {
            (new TypeVisitor(mappings, to) {

                void visitTypeVariable(TypeVariable typeVariable)
                {
                    mappings.put(new TypeVariableKey(typeVariable), to);
                }

                void visitWildcardType(WildcardType fromWildcardType)
                {
                    if(!(to instanceof WildcardType))
                        return;
                    WildcardType toWildcardType = (WildcardType)to;
                    Type fromUpperBounds[] = fromWildcardType.getUpperBounds();
                    Type toUpperBounds[] = toWildcardType.getUpperBounds();
                    Type fromLowerBounds[] = fromWildcardType.getLowerBounds();
                    Type toLowerBounds[] = toWildcardType.getLowerBounds();
                    Preconditions.checkArgument(fromUpperBounds.length == toUpperBounds.length && fromLowerBounds.length == toLowerBounds.length, "Incompatible type: %s vs. %s", fromWildcardType, to);
                    for(int i = 0; i < fromUpperBounds.length; i++)
                        TypeResolver.populateTypeMappings(mappings, fromUpperBounds[i], toUpperBounds[i]);

                    for(int i = 0; i < fromLowerBounds.length; i++)
                        TypeResolver.populateTypeMappings(mappings, fromLowerBounds[i], toLowerBounds[i]);

                }

                void visitParameterizedType(ParameterizedType fromParameterizedType)
                {
                    if(to instanceof WildcardType)
                        return;
                    ParameterizedType toParameterizedType = (ParameterizedType)TypeResolver.expectArgument(java/lang/reflect/ParameterizedType, to);
                    if(fromParameterizedType.getOwnerType() != null && toParameterizedType.getOwnerType() != null)
                        TypeResolver.populateTypeMappings(mappings, fromParameterizedType.getOwnerType(), toParameterizedType.getOwnerType());
                    Preconditions.checkArgument(fromParameterizedType.getRawType().equals(toParameterizedType.getRawType()), "Inconsistent raw type: %s vs. %s", fromParameterizedType, to);
                    Type fromArgs[] = fromParameterizedType.getActualTypeArguments();
                    Type toArgs[] = toParameterizedType.getActualTypeArguments();
                    Preconditions.checkArgument(fromArgs.length == toArgs.length, "%s not compatible with %s", fromParameterizedType, toParameterizedType);
                    for(int i = 0; i < fromArgs.length; i++)
                        TypeResolver.populateTypeMappings(mappings, fromArgs[i], toArgs[i]);

                }

                void visitGenericArrayType(GenericArrayType fromArrayType)
                {
                    if(to instanceof WildcardType)
                    {
                        return;
                    } else
                    {
                        Type componentType = Types.getComponentType(to);
                        Preconditions.checkArgument(componentType != null, "%s is not an array type.", to);
                        TypeResolver.populateTypeMappings(mappings, fromArrayType.getGenericComponentType(), componentType);
                        return;
                    }
                }

                void visitClass(Class fromClass)
                {
                    if(to instanceof WildcardType)
                        return;
                    else
                        throw new IllegalArgumentException((new StringBuilder()).append("No type mapping from ").append(fromClass).append(" to ").append(to).toString());
                }

                final Map val$mappings;
                final Type val$to;

            
            {
                mappings = map;
                to = type;
                super();
            }
            }
).visit(new Type[] {
                from
            });
            return;
        }
    }

    public Type resolveType(Type type)
    {
        Preconditions.checkNotNull(type);
        if(type instanceof TypeVariable)
            return typeTable.resolve((TypeVariable)type);
        if(type instanceof ParameterizedType)
            return resolveParameterizedType((ParameterizedType)type);
        if(type instanceof GenericArrayType)
            return resolveGenericArrayType((GenericArrayType)type);
        if(type instanceof WildcardType)
            return resolveWildcardType((WildcardType)type);
        else
            return type;
    }

    Type[] resolveTypesInPlace(Type types[])
    {
        for(int i = 0; i < types.length; i++)
            types[i] = resolveType(types[i]);

        return types;
    }

    private Type[] resolveTypes(Type types[])
    {
        Type result[] = new Type[types.length];
        for(int i = 0; i < types.length; i++)
            result[i] = resolveType(types[i]);

        return result;
    }

    private WildcardType resolveWildcardType(WildcardType type)
    {
        Type lowerBounds[] = type.getLowerBounds();
        Type upperBounds[] = type.getUpperBounds();
        return new Types.WildcardTypeImpl(resolveTypes(lowerBounds), resolveTypes(upperBounds));
    }

    private Type resolveGenericArrayType(GenericArrayType type)
    {
        Type componentType = type.getGenericComponentType();
        Type resolvedComponentType = resolveType(componentType);
        return Types.newArrayType(resolvedComponentType);
    }

    private ParameterizedType resolveParameterizedType(ParameterizedType type)
    {
        Type owner = type.getOwnerType();
        Type resolvedOwner = owner != null ? resolveType(owner) : null;
        Type resolvedRawType = resolveType(type.getRawType());
        Type args[] = type.getActualTypeArguments();
        Type resolvedArgs[] = resolveTypes(args);
        return Types.newParameterizedTypeWithOwner(resolvedOwner, (Class)resolvedRawType, resolvedArgs);
    }

    private static Object expectArgument(Class type, Object arg)
    {
        try
        {
            return type.cast(arg);
        }
        catch(ClassCastException e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append(arg).append(" is not a ").append(type.getSimpleName()).toString());
        }
    }


    private final TypeTable typeTable;



}
