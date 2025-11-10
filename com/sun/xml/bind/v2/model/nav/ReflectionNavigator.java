// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionNavigator.java

package com.sun.xml.bind.v2.model.nav;

import com.sun.xml.bind.v2.runtime.Location;
import java.lang.reflect.*;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Collection;

// Referenced classes of package com.sun.xml.bind.v2.model.nav:
//            ParameterizedTypeImpl, Navigator, TypeVisitor, SecureLoader, 
//            GenericArrayTypeImpl, WildcardTypeImpl

final class ReflectionNavigator
    implements Navigator
{
    private static class BinderArg
    {

        Type replace(TypeVariable v)
        {
            for(int i = 0; i < params.length; i++)
                if(params[i].equals(v))
                    return args[i];

            return v;
        }

        final TypeVariable params[];
        final Type args[];
        static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/nav/ReflectionNavigator.desiredAssertionStatus();


        BinderArg(TypeVariable params[], Type args[])
        {
            this.params = params;
            this.args = args;
            if(!$assertionsDisabled && params.length != args.length)
                throw new AssertionError();
            else
                return;
        }

        public BinderArg(GenericDeclaration decl, Type args[])
        {
            this(decl.getTypeParameters(), args);
        }
    }


    static ReflectionNavigator getInstance()
    {
        return INSTANCE;
    }

    private ReflectionNavigator()
    {
    }

    public Class getSuperClass(Class clazz)
    {
        if(clazz == java/lang/Object)
            return null;
        Class sc = clazz.getSuperclass();
        if(sc == null)
            sc = java/lang/Object;
        return sc;
    }

    public Type getBaseClass(Type t, Class sup)
    {
        return (Type)baseClassFinder.visit(t, sup);
    }

    public String getClassName(Class clazz)
    {
        return clazz.getName();
    }

    public String getTypeName(Type type)
    {
        if(type instanceof Class)
        {
            Class c = (Class)type;
            if(c.isArray())
                return (new StringBuilder()).append(getTypeName(((Type) (c.getComponentType())))).append("[]").toString();
            else
                return c.getName();
        } else
        {
            return type.toString();
        }
    }

    public String getClassShortName(Class clazz)
    {
        return clazz.getSimpleName();
    }

    public Collection getDeclaredFields(final Class clazz)
    {
        Field fields[] = (Field[])AccessController.doPrivileged(new PrivilegedAction() {

            public Field[] run()
            {
                return clazz.getDeclaredFields();
            }

            public volatile Object run()
            {
                return run();
            }

            final Class val$clazz;
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                clazz = class1;
                super();
            }
        }
);
        return Arrays.asList(fields);
    }

    public Field getDeclaredField(final Class clazz, final String fieldName)
    {
        return (Field)AccessController.doPrivileged(new PrivilegedAction() {

            public Field run()
            {
                try
                {
                    return clazz.getDeclaredField(fieldName);
                }
                catch(NoSuchFieldException e)
                {
                    return null;
                }
            }

            public volatile Object run()
            {
                return run();
            }

            final Class val$clazz;
            final String val$fieldName;
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                clazz = class1;
                fieldName = s;
                super();
            }
        }
);
    }

    public Collection getDeclaredMethods(final Class clazz)
    {
        Method methods[] = (Method[])AccessController.doPrivileged(new PrivilegedAction() {

            public Method[] run()
            {
                return clazz.getDeclaredMethods();
            }

            public volatile Object run()
            {
                return run();
            }

            final Class val$clazz;
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                clazz = class1;
                super();
            }
        }
);
        return Arrays.asList(methods);
    }

    public Class getDeclaringClassForField(Field field)
    {
        return field.getDeclaringClass();
    }

    public Class getDeclaringClassForMethod(Method method)
    {
        return method.getDeclaringClass();
    }

    public Type getFieldType(Field field)
    {
        if(field.getType().isArray())
        {
            Class c = field.getType().getComponentType();
            if(c.isPrimitive())
                return Array.newInstance(c, 0).getClass();
        }
        return fix(field.getGenericType());
    }

    public String getFieldName(Field field)
    {
        return field.getName();
    }

    public String getMethodName(Method method)
    {
        return method.getName();
    }

    public Type getReturnType(Method method)
    {
        return fix(method.getGenericReturnType());
    }

    public Type[] getMethodParameters(Method method)
    {
        return method.getGenericParameterTypes();
    }

    public boolean isStaticMethod(Method method)
    {
        return Modifier.isStatic(method.getModifiers());
    }

    public boolean isFinalMethod(Method method)
    {
        return Modifier.isFinal(method.getModifiers());
    }

    public boolean isSubClassOf(Type sub, Type sup)
    {
        return erasure(sup).isAssignableFrom(erasure(sub));
    }

    public Class ref(Class c)
    {
        return c;
    }

    public Class use(Class c)
    {
        return c;
    }

    public Class asDecl(Type t)
    {
        return erasure(t);
    }

    public Class asDecl(Class c)
    {
        return c;
    }

    public Class erasure(Type t)
    {
        return (Class)eraser.visit(t, null);
    }

    public boolean isAbstract(Class clazz)
    {
        return Modifier.isAbstract(clazz.getModifiers());
    }

    public boolean isFinal(Class clazz)
    {
        return Modifier.isFinal(clazz.getModifiers());
    }

    public transient Type createParameterizedType(Class rawType, Type arguments[])
    {
        return new ParameterizedTypeImpl(rawType, arguments, null);
    }

    public boolean isArray(Type t)
    {
        if(t instanceof Class)
        {
            Class c = (Class)t;
            return c.isArray();
        }
        return t instanceof GenericArrayType;
    }

    public boolean isArrayButNotByteArray(Type t)
    {
        if(t instanceof Class)
        {
            Class c = (Class)t;
            return c.isArray() && c != [B;
        }
        if(t instanceof GenericArrayType)
        {
            t = ((GenericArrayType)t).getGenericComponentType();
            return t != Byte.TYPE;
        } else
        {
            return false;
        }
    }

    public Type getComponentType(Type t)
    {
        if(t instanceof Class)
        {
            Class c = (Class)t;
            return c.getComponentType();
        }
        if(t instanceof GenericArrayType)
            return ((GenericArrayType)t).getGenericComponentType();
        else
            throw new IllegalArgumentException();
    }

    public Type getTypeArgument(Type type, int i)
    {
        if(type instanceof ParameterizedType)
        {
            ParameterizedType p = (ParameterizedType)type;
            return fix(p.getActualTypeArguments()[i]);
        } else
        {
            throw new IllegalArgumentException();
        }
    }

    public boolean isParameterizedType(Type type)
    {
        return type instanceof ParameterizedType;
    }

    public boolean isPrimitive(Type type)
    {
        if(type instanceof Class)
        {
            Class c = (Class)type;
            return c.isPrimitive();
        } else
        {
            return false;
        }
    }

    public Type getPrimitive(Class primitiveType)
    {
        if(!$assertionsDisabled && !primitiveType.isPrimitive())
            throw new AssertionError();
        else
            return primitiveType;
    }

    public Location getClassLocation(final Class clazz)
    {
        return new Location() {

            public String toString()
            {
                return clazz.getName();
            }

            final Class val$clazz;
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                clazz = class1;
                super();
            }
        }
;
    }

    public Location getFieldLocation(final Field field)
    {
        return new Location() {

            public String toString()
            {
                return field.toString();
            }

            final Field val$field;
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                field = field1;
                super();
            }
        }
;
    }

    public Location getMethodLocation(final Method method)
    {
        return new Location() {

            public String toString()
            {
                return method.toString();
            }

            final Method val$method;
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                method = method1;
                super();
            }
        }
;
    }

    public boolean hasDefaultConstructor(Class c)
    {
        try
        {
            c.getDeclaredConstructor(new Class[0]);
            return true;
        }
        catch(NoSuchMethodException e)
        {
            return false;
        }
    }

    public boolean isStaticField(Field field)
    {
        return Modifier.isStatic(field.getModifiers());
    }

    public boolean isPublicMethod(Method method)
    {
        return Modifier.isPublic(method.getModifiers());
    }

    public boolean isPublicField(Field field)
    {
        return Modifier.isPublic(field.getModifiers());
    }

    public boolean isEnum(Class c)
    {
        return java/lang/Enum.isAssignableFrom(c);
    }

    public Field[] getEnumConstants(Class clazz)
    {
        try
        {
            Object values[] = clazz.getEnumConstants();
            Field fields[] = new Field[values.length];
            for(int i = 0; i < values.length; i++)
                fields[i] = clazz.getField(((Enum)values[i]).name());

            return fields;
        }
        catch(NoSuchFieldException e)
        {
            throw new NoSuchFieldError(e.getMessage());
        }
    }

    public Type getVoidType()
    {
        return java/lang/Void;
    }

    public String getPackageName(Class clazz)
    {
        String name = clazz.getName();
        int idx = name.lastIndexOf('.');
        if(idx < 0)
            return "";
        else
            return name.substring(0, idx);
    }

    public Class loadObjectFactory(Class referencePoint, String pkg)
    {
        ClassLoader cl = SecureLoader.getClassClassLoader(referencePoint);
        if(cl == null)
            cl = SecureLoader.getSystemClassLoader();
        try
        {
            return cl.loadClass((new StringBuilder()).append(pkg).append(".ObjectFactory").toString());
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
    }

    public boolean isBridgeMethod(Method method)
    {
        return method.isBridge();
    }

    public boolean isOverriding(Method method, final Class base)
    {
        final String name = method.getName();
        final Class params[] = method.getParameterTypes();
        return ((Boolean)AccessController.doPrivileged(new PrivilegedAction() {

            public Boolean run()
            {
                for(Class clazz = base; clazz != null; clazz = clazz.getSuperclass())
                    try
                    {
                        Method m = clazz.getDeclaredMethod(name, params);
                        if(m != null)
                            return Boolean.TRUE;
                    }
                    catch(NoSuchMethodException nosuchmethodexception) { }

                return Boolean.FALSE;
            }

            public volatile Object run()
            {
                return run();
            }

            final Class val$base;
            final String val$name;
            final Class val$params[];
            final ReflectionNavigator this$0;

            
            {
                this.this$0 = ReflectionNavigator.this;
                base = class1;
                name = s;
                params = aclass;
                super();
            }
        }
)).booleanValue();
    }

    public boolean isInterface(Class clazz)
    {
        return clazz.isInterface();
    }

    public boolean isTransient(Field f)
    {
        return Modifier.isTransient(f.getModifiers());
    }

    public boolean isInnerClass(Class clazz)
    {
        return clazz.getEnclosingClass() != null && !Modifier.isStatic(clazz.getModifiers());
    }

    public boolean isSameType(Type t1, Type t2)
    {
        return t1.equals(t2);
    }

    private Type fix(Type t)
    {
        if(!(t instanceof GenericArrayType))
            return t;
        GenericArrayType gat = (GenericArrayType)t;
        if(gat.getGenericComponentType() instanceof Class)
        {
            Class c = (Class)gat.getGenericComponentType();
            return Array.newInstance(c, 0).getClass();
        } else
        {
            return t;
        }
    }

    public volatile boolean isSameType(Object obj, Object obj1)
    {
        return isSameType((Type)obj, (Type)obj1);
    }

    public volatile boolean isInnerClass(Object obj)
    {
        return isInnerClass((Class)obj);
    }

    public volatile boolean isTransient(Object obj)
    {
        return isTransient((Field)obj);
    }

    public volatile boolean isInterface(Object obj)
    {
        return isInterface((Class)obj);
    }

    public volatile boolean isOverriding(Object obj, Object obj1)
    {
        return isOverriding((Method)obj, (Class)obj1);
    }

    public volatile boolean isBridgeMethod(Object obj)
    {
        return isBridgeMethod((Method)obj);
    }

    public volatile Object loadObjectFactory(Object obj, String s)
    {
        return loadObjectFactory((Class)obj, s);
    }

    public volatile String getPackageName(Object obj)
    {
        return getPackageName((Class)obj);
    }

    public volatile Object getVoidType()
    {
        return getVoidType();
    }

    public volatile Object[] getEnumConstants(Object obj)
    {
        return getEnumConstants((Class)obj);
    }

    public volatile boolean isFinal(Object obj)
    {
        return isFinal((Class)obj);
    }

    public volatile boolean isAbstract(Object obj)
    {
        return isAbstract((Class)obj);
    }

    public volatile Object erasure(Object obj)
    {
        return erasure((Type)obj);
    }

    public volatile boolean isEnum(Object obj)
    {
        return isEnum((Class)obj);
    }

    public volatile boolean isPublicField(Object obj)
    {
        return isPublicField((Field)obj);
    }

    public volatile boolean isFinalMethod(Object obj)
    {
        return isFinalMethod((Method)obj);
    }

    public volatile boolean isPublicMethod(Object obj)
    {
        return isPublicMethod((Method)obj);
    }

    public volatile boolean isStaticField(Object obj)
    {
        return isStaticField((Field)obj);
    }

    public volatile boolean hasDefaultConstructor(Object obj)
    {
        return hasDefaultConstructor((Class)obj);
    }

    public volatile Location getMethodLocation(Object obj)
    {
        return getMethodLocation((Method)obj);
    }

    public volatile Location getFieldLocation(Object obj)
    {
        return getFieldLocation((Field)obj);
    }

    public volatile Location getClassLocation(Object obj)
    {
        return getClassLocation((Class)obj);
    }

    public volatile Object getPrimitive(Class class1)
    {
        return getPrimitive(class1);
    }

    public volatile boolean isPrimitive(Object obj)
    {
        return isPrimitive((Type)obj);
    }

    public volatile boolean isParameterizedType(Object obj)
    {
        return isParameterizedType((Type)obj);
    }

    public volatile Object getTypeArgument(Object obj, int i)
    {
        return getTypeArgument((Type)obj, i);
    }

    public volatile Object getComponentType(Object obj)
    {
        return getComponentType((Type)obj);
    }

    public volatile boolean isArrayButNotByteArray(Object obj)
    {
        return isArrayButNotByteArray((Type)obj);
    }

    public volatile boolean isArray(Object obj)
    {
        return isArray((Type)obj);
    }

    public volatile Object asDecl(Class class1)
    {
        return asDecl(class1);
    }

    public volatile Object asDecl(Object obj)
    {
        return asDecl((Type)obj);
    }

    public volatile Object use(Object obj)
    {
        return use((Class)obj);
    }

    public volatile Object ref(Class class1)
    {
        return ref(class1);
    }

    public volatile boolean isSubClassOf(Object obj, Object obj1)
    {
        return isSubClassOf((Type)obj, (Type)obj1);
    }

    public volatile boolean isStaticMethod(Object obj)
    {
        return isStaticMethod((Method)obj);
    }

    public volatile Object[] getMethodParameters(Object obj)
    {
        return getMethodParameters((Method)obj);
    }

    public volatile Object getReturnType(Object obj)
    {
        return getReturnType((Method)obj);
    }

    public volatile String getMethodName(Object obj)
    {
        return getMethodName((Method)obj);
    }

    public volatile String getFieldName(Object obj)
    {
        return getFieldName((Field)obj);
    }

    public volatile Object getFieldType(Object obj)
    {
        return getFieldType((Field)obj);
    }

    public volatile Object getDeclaringClassForMethod(Object obj)
    {
        return getDeclaringClassForMethod((Method)obj);
    }

    public volatile Object getDeclaringClassForField(Object obj)
    {
        return getDeclaringClassForField((Field)obj);
    }

    public volatile Collection getDeclaredMethods(Object obj)
    {
        return getDeclaredMethods((Class)obj);
    }

    public volatile Object getDeclaredField(Object obj, String s)
    {
        return getDeclaredField((Class)obj, s);
    }

    public volatile Collection getDeclaredFields(Object obj)
    {
        return getDeclaredFields((Class)obj);
    }

    public volatile String getClassShortName(Object obj)
    {
        return getClassShortName((Class)obj);
    }

    public volatile String getTypeName(Object obj)
    {
        return getTypeName((Type)obj);
    }

    public volatile String getClassName(Object obj)
    {
        return getClassName((Class)obj);
    }

    public volatile Object getBaseClass(Object obj, Object obj1)
    {
        return getBaseClass((Type)obj, (Class)obj1);
    }

    public volatile Object getSuperClass(Object obj)
    {
        return getSuperClass((Class)obj);
    }

    private static final ReflectionNavigator INSTANCE = new ReflectionNavigator();
    private static final TypeVisitor baseClassFinder = new TypeVisitor() {

        public Type onClass(Class c, Class sup)
        {
            if(sup == c)
                return sup;
            Type sc = c.getGenericSuperclass();
            if(sc != null)
            {
                Type r = (Type)visit(sc, sup);
                if(r != null)
                    return r;
            }
            Type atype[] = c.getGenericInterfaces();
            int j = atype.length;
            for(int k = 0; k < j; k++)
            {
                Type i = atype[k];
                Type r = (Type)visit(i, sup);
                if(r != null)
                    return r;
            }

            return null;
        }

        public Type onParameterizdType(ParameterizedType p, Class sup)
        {
            Class raw = (Class)p.getRawType();
            if(raw == sup)
                return p;
            Type r = raw.getGenericSuperclass();
            if(r != null)
                r = (Type)visit(bind(r, raw, p), sup);
            if(r != null)
                return r;
            Type atype[] = raw.getGenericInterfaces();
            int j = atype.length;
            for(int k = 0; k < j; k++)
            {
                Type i = atype[k];
                r = (Type)visit(bind(i, raw, p), sup);
                if(r != null)
                    return r;
            }

            return null;
        }

        public Type onGenericArray(GenericArrayType g, Class sup)
        {
            return null;
        }

        public Type onVariable(TypeVariable v, Class sup)
        {
            return (Type)visit(v.getBounds()[0], sup);
        }

        public Type onWildcard(WildcardType w, Class sup)
        {
            return null;
        }

        private Type bind(Type t, GenericDeclaration decl, ParameterizedType args)
        {
            return (Type)ReflectionNavigator.binder.visit(t, new BinderArg(decl, args.getActualTypeArguments()));
        }

        public volatile Object onWildcard(WildcardType wildcardtype, Object obj)
        {
            return onWildcard(wildcardtype, (Class)obj);
        }

        public volatile Object onVariable(TypeVariable typevariable, Object obj)
        {
            return onVariable(typevariable, (Class)obj);
        }

        public volatile Object onGenericArray(GenericArrayType genericarraytype, Object obj)
        {
            return onGenericArray(genericarraytype, (Class)obj);
        }

        public volatile Object onParameterizdType(ParameterizedType parameterizedtype, Object obj)
        {
            return onParameterizdType(parameterizedtype, (Class)obj);
        }

        public volatile Object onClass(Class class1, Object obj)
        {
            return onClass(class1, (Class)obj);
        }

    }
;
    private static final TypeVisitor binder = new TypeVisitor() {

        public Type onClass(Class c, BinderArg args)
        {
            return c;
        }

        public Type onParameterizdType(ParameterizedType p, BinderArg args)
        {
            Type params[] = p.getActualTypeArguments();
            boolean different = false;
            for(int i = 0; i < params.length; i++)
            {
                Type t = params[i];
                params[i] = (Type)visit(t, args);
                different |= t != params[i];
            }

            Type newOwner = p.getOwnerType();
            if(newOwner != null)
                newOwner = (Type)visit(newOwner, args);
            different |= p.getOwnerType() != newOwner;
            if(!different)
                return p;
            else
                return new ParameterizedTypeImpl((Class)p.getRawType(), params, newOwner);
        }

        public Type onGenericArray(GenericArrayType g, BinderArg types)
        {
            Type c = (Type)visit(g.getGenericComponentType(), types);
            if(c == g.getGenericComponentType())
                return g;
            else
                return new GenericArrayTypeImpl(c);
        }

        public Type onVariable(TypeVariable v, BinderArg types)
        {
            return types.replace(v);
        }

        public Type onWildcard(WildcardType w, BinderArg types)
        {
            Type lb[] = w.getLowerBounds();
            Type ub[] = w.getUpperBounds();
            boolean diff = false;
            for(int i = 0; i < lb.length; i++)
            {
                Type t = lb[i];
                lb[i] = (Type)visit(t, types);
                diff |= t != lb[i];
            }

            for(int i = 0; i < ub.length; i++)
            {
                Type t = ub[i];
                ub[i] = (Type)visit(t, types);
                diff |= t != ub[i];
            }

            if(!diff)
                return w;
            else
                return new WildcardTypeImpl(lb, ub);
        }

        public volatile Object onWildcard(WildcardType wildcardtype, Object obj)
        {
            return onWildcard(wildcardtype, (BinderArg)obj);
        }

        public volatile Object onVariable(TypeVariable typevariable, Object obj)
        {
            return onVariable(typevariable, (BinderArg)obj);
        }

        public volatile Object onGenericArray(GenericArrayType genericarraytype, Object obj)
        {
            return onGenericArray(genericarraytype, (BinderArg)obj);
        }

        public volatile Object onParameterizdType(ParameterizedType parameterizedtype, Object obj)
        {
            return onParameterizdType(parameterizedtype, (BinderArg)obj);
        }

        public volatile Object onClass(Class class1, Object obj)
        {
            return onClass(class1, (BinderArg)obj);
        }

    }
;
    private static final TypeVisitor eraser = new TypeVisitor() {

        public Class onClass(Class c, Void v)
        {
            return c;
        }

        public Class onParameterizdType(ParameterizedType p, Void v)
        {
            return (Class)visit(p.getRawType(), null);
        }

        public Class onGenericArray(GenericArrayType g, Void v)
        {
            return Array.newInstance((Class)visit(g.getGenericComponentType(), null), 0).getClass();
        }

        public Class onVariable(TypeVariable tv, Void v)
        {
            return (Class)visit(tv.getBounds()[0], null);
        }

        public Class onWildcard(WildcardType w, Void v)
        {
            return (Class)visit(w.getUpperBounds()[0], null);
        }

        public volatile Object onWildcard(WildcardType wildcardtype, Object obj)
        {
            return onWildcard(wildcardtype, (Void)obj);
        }

        public volatile Object onVariable(TypeVariable typevariable, Object obj)
        {
            return onVariable(typevariable, (Void)obj);
        }

        public volatile Object onGenericArray(GenericArrayType genericarraytype, Object obj)
        {
            return onGenericArray(genericarraytype, (Void)obj);
        }

        public volatile Object onParameterizdType(ParameterizedType parameterizedtype, Object obj)
        {
            return onParameterizdType(parameterizedtype, (Void)obj);
        }

        public volatile Object onClass(Class class1, Object obj)
        {
            return onClass(class1, (Void)obj);
        }

    }
;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/nav/ReflectionNavigator.desiredAssertionStatus();


}
