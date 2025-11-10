// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessClassLoader.java

package com.esotericsoftware.reflectasm;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.security.ProtectionDomain;
import java.util.HashSet;
import java.util.WeakHashMap;

// Referenced classes of package com.esotericsoftware.reflectasm:
//            FieldAccess, MethodAccess, ConstructorAccess, PublicConstructorAccess

class AccessClassLoader extends ClassLoader
{

    private AccessClassLoader(ClassLoader parent)
    {
        super(parent);
    }

    Class loadAccessClass(String name)
    {
        if(localClassNames.contains(name))
            try
            {
                return loadClass(name, false);
            }
            catch(ClassNotFoundException ex)
            {
                throw new RuntimeException(ex);
            }
        else
            return null;
    }

    Class defineAccessClass(String name, byte bytes[])
        throws ClassFormatError
    {
        localClassNames.add(name);
        return defineClass(name, bytes);
    }

    protected Class loadClass(String name, boolean resolve)
        throws ClassNotFoundException
    {
        if(name.equals(com/esotericsoftware/reflectasm/FieldAccess.getName()))
            return com/esotericsoftware/reflectasm/FieldAccess;
        if(name.equals(com/esotericsoftware/reflectasm/MethodAccess.getName()))
            return com/esotericsoftware/reflectasm/MethodAccess;
        if(name.equals(com/esotericsoftware/reflectasm/ConstructorAccess.getName()))
            return com/esotericsoftware/reflectasm/ConstructorAccess;
        if(name.equals(com/esotericsoftware/reflectasm/PublicConstructorAccess.getName()))
            return com/esotericsoftware/reflectasm/PublicConstructorAccess;
        else
            return super.loadClass(name, resolve);
    }

    Class defineClass(String name, byte bytes[])
        throws ClassFormatError
    {
        try
        {
            return (Class)getDefineClassMethod().invoke(getParent(), new Object[] {
                name, bytes, Integer.valueOf(0), Integer.valueOf(bytes.length), getClass().getProtectionDomain()
            });
        }
        catch(Exception exception)
        {
            return defineClass(name, bytes, 0, bytes.length, getClass().getProtectionDomain());
        }
    }

    static boolean areInSameRuntimeClassLoader(Class type1, Class type2)
    {
        if(type1.getPackage() != type2.getPackage())
            return false;
        ClassLoader loader1 = type1.getClassLoader();
        ClassLoader loader2 = type2.getClassLoader();
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        if(loader1 == null)
            return loader2 == null || loader2 == systemClassLoader;
        if(loader2 == null)
            return loader1 == systemClassLoader;
        else
            return loader1 == loader2;
    }

    private static ClassLoader getParentClassLoader(Class type)
    {
        ClassLoader parent = type.getClassLoader();
        if(parent == null)
            parent = ClassLoader.getSystemClassLoader();
        return parent;
    }

    private static Method getDefineClassMethod()
        throws Exception
    {
        if(defineClassMethod == null)
            synchronized(accessClassLoaders)
            {
                if(defineClassMethod == null)
                {
                    defineClassMethod = java/lang/ClassLoader.getDeclaredMethod("defineClass", new Class[] {
                        java/lang/String, [B, Integer.TYPE, Integer.TYPE, java/security/ProtectionDomain
                    });
                    try
                    {
                        defineClassMethod.setAccessible(true);
                    }
                    catch(Exception exception) { }
                }
            }
        return defineClassMethod;
    }

    static AccessClassLoader get(Class type)
    {
        ClassLoader parent;
        parent = getParentClassLoader(type);
        if(selfContextParentClassLoader.equals(parent))
        {
            if(selfContextAccessClassLoader == null)
                synchronized(accessClassLoaders)
                {
                    if(selfContextAccessClassLoader == null)
                        selfContextAccessClassLoader = new AccessClassLoader(selfContextParentClassLoader);
                }
            return selfContextAccessClassLoader;
        }
        WeakHashMap weakhashmap1 = accessClassLoaders;
        JVM INSTR monitorenter ;
        AccessClassLoader accessClassLoader;
        WeakReference ref = (WeakReference)accessClassLoaders.get(parent);
        if(ref == null)
            break MISSING_BLOCK_LABEL_108;
        accessClassLoader = (AccessClassLoader)ref.get();
        if(accessClassLoader != null)
            return accessClassLoader;
        accessClassLoaders.remove(parent);
        accessClassLoader = new AccessClassLoader(parent);
        accessClassLoaders.put(parent, new WeakReference(accessClassLoader));
        accessClassLoader;
        weakhashmap1;
        JVM INSTR monitorexit ;
        return;
        Exception exception1;
        exception1;
        throw exception1;
    }

    public static void remove(ClassLoader parent)
    {
        if(selfContextParentClassLoader.equals(parent))
            selfContextAccessClassLoader = null;
        else
            synchronized(accessClassLoaders)
            {
                accessClassLoaders.remove(parent);
            }
    }

    public static int activeAccessClassLoaders()
    {
        int sz = accessClassLoaders.size();
        if(selfContextAccessClassLoader != null)
            sz++;
        return sz;
    }

    private static final WeakHashMap accessClassLoaders = new WeakHashMap();
    private static final ClassLoader selfContextParentClassLoader;
    private static volatile AccessClassLoader selfContextAccessClassLoader;
    private static volatile Method defineClassMethod;
    private final HashSet localClassNames = new HashSet();

    static 
    {
        selfContextParentClassLoader = getParentClassLoader(com/esotericsoftware/reflectasm/AccessClassLoader);
        selfContextAccessClassLoader = new AccessClassLoader(selfContextParentClassLoader);
    }
}
