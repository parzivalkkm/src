// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccess.java

package com.esotericsoftware.reflectasm;

import com.esotericsoftware.asm.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;

// Referenced classes of package com.esotericsoftware.reflectasm:
//            AccessClassLoader

public abstract class MethodAccess
{

    public MethodAccess()
    {
    }

    public transient abstract Object invoke(Object obj, int i, Object aobj[]);

    public transient Object invoke(Object object, String methodName, Class paramTypes[], Object args[])
    {
        return invoke(object, getIndex(methodName, paramTypes), args);
    }

    public transient Object invoke(Object object, String methodName, Object args[])
    {
        return invoke(object, getIndex(methodName, args != null ? args.length : 0), args);
    }

    public int getIndex(String methodName)
    {
        int i = 0;
        for(int n = methodNames.length; i < n; i++)
            if(methodNames[i].equals(methodName))
                return i;

        throw new IllegalArgumentException((new StringBuilder()).append("Unable to find non-private method: ").append(methodName).toString());
    }

    public transient int getIndex(String methodName, Class paramTypes[])
    {
        int i = 0;
        for(int n = methodNames.length; i < n; i++)
            if(methodNames[i].equals(methodName) && Arrays.equals(paramTypes, parameterTypes[i]))
                return i;

        throw new IllegalArgumentException((new StringBuilder()).append("Unable to find non-private method: ").append(methodName).append(" ").append(Arrays.toString(paramTypes)).toString());
    }

    public int getIndex(String methodName, int paramsCount)
    {
        int i = 0;
        for(int n = methodNames.length; i < n; i++)
            if(methodNames[i].equals(methodName) && parameterTypes[i].length == paramsCount)
                return i;

        throw new IllegalArgumentException((new StringBuilder()).append("Unable to find non-private method: ").append(methodName).append(" with ").append(paramsCount).append(" params.").toString());
    }

    public String[] getMethodNames()
    {
        return methodNames;
    }

    public Class[][] getParameterTypes()
    {
        return parameterTypes;
    }

    public Class[] getReturnTypes()
    {
        return returnTypes;
    }

    public static MethodAccess get(Class type)
    {
        boolean isInterface = type.isInterface();
        if(!isInterface && type.getSuperclass() == null && type != java/lang/Object)
            throw new IllegalArgumentException("The type must not be an interface, a primitive type, or void.");
        ArrayList methods = new ArrayList();
        if(!isInterface)
        {
            for(Class nextClass = type; nextClass != java/lang/Object; nextClass = nextClass.getSuperclass())
                addDeclaredMethodsToList(nextClass, methods);

        } else
        {
            recursiveAddInterfaceMethodsToList(type, methods);
        }
        int n = methods.size();
        String methodNames[] = new String[n];
        Class parameterTypes[][] = new Class[n][];
        Class returnTypes[] = new Class[n];
        for(int i = 0; i < n; i++)
        {
            Method method = (Method)methods.get(i);
            methodNames[i] = method.getName();
            parameterTypes[i] = method.getParameterTypes();
            returnTypes[i] = method.getReturnType();
        }

        String className = type.getName();
        String accessClassName = (new StringBuilder()).append(className).append("MethodAccess").toString();
        if(accessClassName.startsWith("java."))
            accessClassName = (new StringBuilder()).append("reflectasm.").append(accessClassName).toString();
        AccessClassLoader loader = AccessClassLoader.get(type);
        Class accessClass;
        synchronized(loader)
        {
            accessClass = loader.loadAccessClass(accessClassName);
            if(accessClass == null)
            {
                String accessClassNameInternal = accessClassName.replace('.', '/');
                String classNameInternal = className.replace('.', '/');
                ClassWriter cw = new ClassWriter(1);
                cw.visit(0x3002d, 33, accessClassNameInternal, null, "com/esotericsoftware/reflectasm/MethodAccess", null);
                MethodVisitor mv = cw.visitMethod(1, "<init>", "()V", null, null);
                mv.visitCode();
                mv.visitVarInsn(25, 0);
                mv.visitMethodInsn(183, "com/esotericsoftware/reflectasm/MethodAccess", "<init>", "()V");
                mv.visitInsn(177);
                mv.visitMaxs(0, 0);
                mv.visitEnd();
                mv = cw.visitMethod(129, "invoke", "(Ljava/lang/Object;I[Ljava/lang/Object;)Ljava/lang/Object;", null, null);
                mv.visitCode();
                if(!methods.isEmpty())
                {
                    mv.visitVarInsn(25, 1);
                    mv.visitTypeInsn(192, classNameInternal);
                    mv.visitVarInsn(58, 4);
                    mv.visitVarInsn(21, 2);
                    Label labels[] = new Label[n];
                    for(int i = 0; i < n; i++)
                        labels[i] = new Label();

                    Label defaultLabel = new Label();
                    mv.visitTableSwitchInsn(0, labels.length - 1, defaultLabel, labels);
                    StringBuilder buffer = new StringBuilder(128);
                    for(int i = 0; i < n; i++)
                    {
                        mv.visitLabel(labels[i]);
                        if(i == 0)
                            mv.visitFrame(1, 1, new Object[] {
                                classNameInternal
                            }, 0, null);
                        else
                            mv.visitFrame(3, 0, null, 0, null);
                        mv.visitVarInsn(25, 4);
                        buffer.setLength(0);
                        buffer.append('(');
                        Class paramTypes[] = parameterTypes[i];
                        Class returnType = returnTypes[i];
                        for(int paramIndex = 0; paramIndex < paramTypes.length; paramIndex++)
                        {
                            mv.visitVarInsn(25, 3);
                            mv.visitIntInsn(16, paramIndex);
                            mv.visitInsn(50);
                            Type paramType = Type.getType(paramTypes[paramIndex]);
                            switch(paramType.getSort())
                            {
                            case 1: // '\001'
                                mv.visitTypeInsn(192, "java/lang/Boolean");
                                mv.visitMethodInsn(182, "java/lang/Boolean", "booleanValue", "()Z");
                                break;

                            case 3: // '\003'
                                mv.visitTypeInsn(192, "java/lang/Byte");
                                mv.visitMethodInsn(182, "java/lang/Byte", "byteValue", "()B");
                                break;

                            case 2: // '\002'
                                mv.visitTypeInsn(192, "java/lang/Character");
                                mv.visitMethodInsn(182, "java/lang/Character", "charValue", "()C");
                                break;

                            case 4: // '\004'
                                mv.visitTypeInsn(192, "java/lang/Short");
                                mv.visitMethodInsn(182, "java/lang/Short", "shortValue", "()S");
                                break;

                            case 5: // '\005'
                                mv.visitTypeInsn(192, "java/lang/Integer");
                                mv.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I");
                                break;

                            case 6: // '\006'
                                mv.visitTypeInsn(192, "java/lang/Float");
                                mv.visitMethodInsn(182, "java/lang/Float", "floatValue", "()F");
                                break;

                            case 7: // '\007'
                                mv.visitTypeInsn(192, "java/lang/Long");
                                mv.visitMethodInsn(182, "java/lang/Long", "longValue", "()J");
                                break;

                            case 8: // '\b'
                                mv.visitTypeInsn(192, "java/lang/Double");
                                mv.visitMethodInsn(182, "java/lang/Double", "doubleValue", "()D");
                                break;

                            case 9: // '\t'
                                mv.visitTypeInsn(192, paramType.getDescriptor());
                                break;

                            case 10: // '\n'
                                mv.visitTypeInsn(192, paramType.getInternalName());
                                break;
                            }
                            buffer.append(paramType.getDescriptor());
                        }

                        buffer.append(')');
                        buffer.append(Type.getDescriptor(returnType));
                        int invoke;
                        if(isInterface)
                            invoke = 185;
                        else
                        if(Modifier.isStatic(((Method)methods.get(i)).getModifiers()))
                            invoke = 184;
                        else
                            invoke = 182;
                        mv.visitMethodInsn(invoke, classNameInternal, methodNames[i], buffer.toString());
                        switch(Type.getType(returnType).getSort())
                        {
                        case 0: // '\0'
                            mv.visitInsn(1);
                            break;

                        case 1: // '\001'
                            mv.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                            break;

                        case 3: // '\003'
                            mv.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                            break;

                        case 2: // '\002'
                            mv.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
                            break;

                        case 4: // '\004'
                            mv.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                            break;

                        case 5: // '\005'
                            mv.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                            break;

                        case 6: // '\006'
                            mv.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                            break;

                        case 7: // '\007'
                            mv.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                            break;

                        case 8: // '\b'
                            mv.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                            break;
                        }
                        mv.visitInsn(176);
                    }

                    mv.visitLabel(defaultLabel);
                    mv.visitFrame(3, 0, null, 0, null);
                }
                mv.visitTypeInsn(187, "java/lang/IllegalArgumentException");
                mv.visitInsn(89);
                mv.visitTypeInsn(187, "java/lang/StringBuilder");
                mv.visitInsn(89);
                mv.visitLdcInsn("Method not found: ");
                mv.visitMethodInsn(183, "java/lang/StringBuilder", "<init>", "(Ljava/lang/String;)V");
                mv.visitVarInsn(21, 2);
                mv.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(I)Ljava/lang/StringBuilder;");
                mv.visitMethodInsn(182, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;");
                mv.visitMethodInsn(183, "java/lang/IllegalArgumentException", "<init>", "(Ljava/lang/String;)V");
                mv.visitInsn(191);
                mv.visitMaxs(0, 0);
                mv.visitEnd();
                cw.visitEnd();
                byte data[] = cw.toByteArray();
                accessClass = loader.defineAccessClass(accessClassName, data);
            }
        }
        try
        {
            MethodAccess access = (MethodAccess)accessClass.newInstance();
            access.methodNames = methodNames;
            access.parameterTypes = parameterTypes;
            access.returnTypes = returnTypes;
            return access;
        }
        catch(Throwable t)
        {
            throw new RuntimeException((new StringBuilder()).append("Error constructing method access class: ").append(accessClassName).toString(), t);
        }
    }

    private static void addDeclaredMethodsToList(Class type, ArrayList methods)
    {
        Method declaredMethods[] = type.getDeclaredMethods();
        int i = 0;
        for(int n = declaredMethods.length; i < n; i++)
        {
            Method method = declaredMethods[i];
            int modifiers = method.getModifiers();
            if(!Modifier.isPrivate(modifiers))
                methods.add(method);
        }

    }

    private static void recursiveAddInterfaceMethodsToList(Class interfaceType, ArrayList methods)
    {
        addDeclaredMethodsToList(interfaceType, methods);
        Class aclass[] = interfaceType.getInterfaces();
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class nextInterface = aclass[j];
            recursiveAddInterfaceMethodsToList(nextInterface, methods);
        }

    }

    private String methodNames[];
    private Class parameterTypes[][];
    private Class returnTypes[];
}
