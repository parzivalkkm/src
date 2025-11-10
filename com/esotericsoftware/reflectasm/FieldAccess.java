// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldAccess.java

package com.esotericsoftware.reflectasm;

import com.esotericsoftware.asm.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

// Referenced classes of package com.esotericsoftware.reflectasm:
//            AccessClassLoader

public abstract class FieldAccess
{

    public FieldAccess()
    {
    }

    public int getIndex(String fieldName)
    {
        int i = 0;
        for(int n = fieldNames.length; i < n; i++)
            if(fieldNames[i].equals(fieldName))
                return i;

        throw new IllegalArgumentException((new StringBuilder()).append("Unable to find non-private field: ").append(fieldName).toString());
    }

    public int getIndex(Field field)
    {
        int i = 0;
        for(int n = fields.length; i < n; i++)
            if(fields[i].equals(field))
                return i;

        throw new IllegalArgumentException((new StringBuilder()).append("Unable to find non-private field: ").append(field).toString());
    }

    public void set(Object instance, String fieldName, Object value)
    {
        set(instance, getIndex(fieldName), value);
    }

    public Object get(Object instance, String fieldName)
    {
        return get(instance, getIndex(fieldName));
    }

    public String[] getFieldNames()
    {
        return fieldNames;
    }

    public Class[] getFieldTypes()
    {
        return fieldTypes;
    }

    public int getFieldCount()
    {
        return fieldTypes.length;
    }

    public Field[] getFields()
    {
        return fields;
    }

    public void setFields(Field fields[])
    {
        this.fields = fields;
    }

    public abstract void set(Object obj, int i, Object obj1);

    public abstract void setBoolean(Object obj, int i, boolean flag);

    public abstract void setByte(Object obj, int i, byte byte0);

    public abstract void setShort(Object obj, int i, short word0);

    public abstract void setInt(Object obj, int i, int j);

    public abstract void setLong(Object obj, int i, long l);

    public abstract void setDouble(Object obj, int i, double d);

    public abstract void setFloat(Object obj, int i, float f);

    public abstract void setChar(Object obj, int i, char c);

    public abstract Object get(Object obj, int i);

    public abstract String getString(Object obj, int i);

    public abstract char getChar(Object obj, int i);

    public abstract boolean getBoolean(Object obj, int i);

    public abstract byte getByte(Object obj, int i);

    public abstract short getShort(Object obj, int i);

    public abstract int getInt(Object obj, int i);

    public abstract long getLong(Object obj, int i);

    public abstract double getDouble(Object obj, int i);

    public abstract float getFloat(Object obj, int i);

    public static FieldAccess get(Class type)
    {
        if(type.getSuperclass() == null)
            throw new IllegalArgumentException("The type must not be the Object class, an interface, a primitive type, or void.");
        ArrayList fields = new ArrayList();
        for(Class nextClass = type; nextClass != java/lang/Object; nextClass = nextClass.getSuperclass())
        {
            Field declaredFields[] = nextClass.getDeclaredFields();
            int i = 0;
            for(int n = declaredFields.length; i < n; i++)
            {
                Field field = declaredFields[i];
                int modifiers = field.getModifiers();
                if(!Modifier.isStatic(modifiers) && !Modifier.isPrivate(modifiers))
                    fields.add(field);
            }

        }

        String fieldNames[] = new String[fields.size()];
        Class fieldTypes[] = new Class[fields.size()];
        int i = 0;
        for(int n = fieldNames.length; i < n; i++)
        {
            fieldNames[i] = ((Field)fields.get(i)).getName();
            fieldTypes[i] = ((Field)fields.get(i)).getType();
        }

        String className = type.getName();
        String accessClassName = (new StringBuilder()).append(className).append("FieldAccess").toString();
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
                ClassWriter cw = new ClassWriter(0);
                cw.visit(0x3002d, 33, accessClassNameInternal, null, "com/esotericsoftware/reflectasm/FieldAccess", null);
                insertConstructor(cw);
                insertGetObject(cw, classNameInternal, fields);
                insertSetObject(cw, classNameInternal, fields);
                insertGetPrimitive(cw, classNameInternal, fields, Type.BOOLEAN_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.BOOLEAN_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.BYTE_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.BYTE_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.SHORT_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.SHORT_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.INT_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.INT_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.LONG_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.LONG_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.DOUBLE_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.DOUBLE_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.FLOAT_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.FLOAT_TYPE);
                insertGetPrimitive(cw, classNameInternal, fields, Type.CHAR_TYPE);
                insertSetPrimitive(cw, classNameInternal, fields, Type.CHAR_TYPE);
                insertGetString(cw, classNameInternal, fields);
                cw.visitEnd();
                accessClass = loader.defineAccessClass(accessClassName, cw.toByteArray());
            }
        }
        try
        {
            FieldAccess access = (FieldAccess)accessClass.newInstance();
            access.fieldNames = fieldNames;
            access.fieldTypes = fieldTypes;
            access.fields = (Field[])fields.toArray(new Field[fields.size()]);
            return access;
        }
        catch(Throwable t)
        {
            throw new RuntimeException((new StringBuilder()).append("Error constructing field access class: ").append(accessClassName).toString(), t);
        }
    }

    private static void insertConstructor(ClassWriter cw)
    {
        MethodVisitor mv = cw.visitMethod(1, "<init>", "()V", null, null);
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitMethodInsn(183, "com/esotericsoftware/reflectasm/FieldAccess", "<init>", "()V");
        mv.visitInsn(177);
        mv.visitMaxs(1, 1);
        mv.visitEnd();
    }

    private static void insertSetObject(ClassWriter cw, String classNameInternal, ArrayList fields)
    {
        int maxStack = 6;
        MethodVisitor mv = cw.visitMethod(1, "set", "(Ljava/lang/Object;ILjava/lang/Object;)V", null, null);
        mv.visitCode();
        mv.visitVarInsn(21, 2);
        if(!fields.isEmpty())
        {
            maxStack--;
            Label labels[] = new Label[fields.size()];
            int i = 0;
            for(int n = labels.length; i < n; i++)
                labels[i] = new Label();

            Label defaultLabel = new Label();
            mv.visitTableSwitchInsn(0, labels.length - 1, defaultLabel, labels);
            int i = 0;
            for(int n = labels.length; i < n; i++)
            {
                Field field = (Field)fields.get(i);
                Type fieldType = Type.getType(field.getType());
                mv.visitLabel(labels[i]);
                mv.visitFrame(3, 0, null, 0, null);
                mv.visitVarInsn(25, 1);
                mv.visitTypeInsn(192, classNameInternal);
                mv.visitVarInsn(25, 3);
                switch(fieldType.getSort())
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
                    mv.visitTypeInsn(192, fieldType.getDescriptor());
                    break;

                case 10: // '\n'
                    mv.visitTypeInsn(192, fieldType.getInternalName());
                    break;
                }
                mv.visitFieldInsn(181, field.getDeclaringClass().getName().replace('.', '/'), field.getName(), fieldType.getDescriptor());
                mv.visitInsn(177);
            }

            mv.visitLabel(defaultLabel);
            mv.visitFrame(3, 0, null, 0, null);
        }
        mv = insertThrowExceptionForFieldNotFound(mv);
        mv.visitMaxs(maxStack, 4);
        mv.visitEnd();
    }

    private static void insertGetObject(ClassWriter cw, String classNameInternal, ArrayList fields)
    {
        int maxStack = 6;
        MethodVisitor mv = cw.visitMethod(1, "get", "(Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
        mv.visitCode();
        mv.visitVarInsn(21, 2);
        if(!fields.isEmpty())
        {
            maxStack--;
            Label labels[] = new Label[fields.size()];
            int i = 0;
            for(int n = labels.length; i < n; i++)
                labels[i] = new Label();

            Label defaultLabel = new Label();
            mv.visitTableSwitchInsn(0, labels.length - 1, defaultLabel, labels);
            int i = 0;
            for(int n = labels.length; i < n; i++)
            {
                Field field = (Field)fields.get(i);
                mv.visitLabel(labels[i]);
                mv.visitFrame(3, 0, null, 0, null);
                mv.visitVarInsn(25, 1);
                mv.visitTypeInsn(192, classNameInternal);
                mv.visitFieldInsn(180, field.getDeclaringClass().getName().replace('.', '/'), field.getName(), Type.getDescriptor(field.getType()));
                Type fieldType = Type.getType(field.getType());
                switch(fieldType.getSort())
                {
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
        insertThrowExceptionForFieldNotFound(mv);
        mv.visitMaxs(maxStack, 3);
        mv.visitEnd();
    }

    private static void insertGetString(ClassWriter cw, String classNameInternal, ArrayList fields)
    {
        int maxStack = 6;
        MethodVisitor mv = cw.visitMethod(1, "getString", "(Ljava/lang/Object;I)Ljava/lang/String;", null, null);
        mv.visitCode();
        mv.visitVarInsn(21, 2);
        if(!fields.isEmpty())
        {
            maxStack--;
            Label labels[] = new Label[fields.size()];
            Label labelForInvalidTypes = new Label();
            boolean hasAnyBadTypeLabel = false;
            int i = 0;
            for(int n = labels.length; i < n; i++)
                if(((Field)fields.get(i)).getType().equals(java/lang/String))
                {
                    labels[i] = new Label();
                } else
                {
                    labels[i] = labelForInvalidTypes;
                    hasAnyBadTypeLabel = true;
                }

            Label defaultLabel = new Label();
            mv.visitTableSwitchInsn(0, labels.length - 1, defaultLabel, labels);
            int i = 0;
            for(int n = labels.length; i < n; i++)
                if(!labels[i].equals(labelForInvalidTypes))
                {
                    Field field = (Field)fields.get(i);
                    mv.visitLabel(labels[i]);
                    mv.visitFrame(3, 0, null, 0, null);
                    mv.visitVarInsn(25, 1);
                    mv.visitTypeInsn(192, classNameInternal);
                    mv.visitFieldInsn(180, field.getDeclaringClass().getName().replace('.', '/'), field.getName(), "Ljava/lang/String;");
                    mv.visitInsn(176);
                }

            if(hasAnyBadTypeLabel)
            {
                mv.visitLabel(labelForInvalidTypes);
                mv.visitFrame(3, 0, null, 0, null);
                insertThrowExceptionForFieldType(mv, "String");
            }
            mv.visitLabel(defaultLabel);
            mv.visitFrame(3, 0, null, 0, null);
        }
        insertThrowExceptionForFieldNotFound(mv);
        mv.visitMaxs(maxStack, 3);
        mv.visitEnd();
    }

    private static void insertSetPrimitive(ClassWriter cw, String classNameInternal, ArrayList fields, Type primitiveType)
    {
        int maxStack = 6;
        int maxLocals = 4;
        String typeNameInternal = primitiveType.getDescriptor();
        String setterMethodName;
        int loadValueInstruction;
        switch(primitiveType.getSort())
        {
        case 1: // '\001'
            setterMethodName = "setBoolean";
            loadValueInstruction = 21;
            break;

        case 3: // '\003'
            setterMethodName = "setByte";
            loadValueInstruction = 21;
            break;

        case 2: // '\002'
            setterMethodName = "setChar";
            loadValueInstruction = 21;
            break;

        case 4: // '\004'
            setterMethodName = "setShort";
            loadValueInstruction = 21;
            break;

        case 5: // '\005'
            setterMethodName = "setInt";
            loadValueInstruction = 21;
            break;

        case 6: // '\006'
            setterMethodName = "setFloat";
            loadValueInstruction = 23;
            break;

        case 7: // '\007'
            setterMethodName = "setLong";
            loadValueInstruction = 22;
            maxLocals++;
            break;

        case 8: // '\b'
            setterMethodName = "setDouble";
            loadValueInstruction = 24;
            maxLocals++;
            break;

        default:
            setterMethodName = "set";
            loadValueInstruction = 25;
            break;
        }
        MethodVisitor mv = cw.visitMethod(1, setterMethodName, (new StringBuilder()).append("(Ljava/lang/Object;I").append(typeNameInternal).append(")V").toString(), null, null);
        mv.visitCode();
        mv.visitVarInsn(21, 2);
        if(!fields.isEmpty())
        {
            maxStack--;
            Label labels[] = new Label[fields.size()];
            Label labelForInvalidTypes = new Label();
            boolean hasAnyBadTypeLabel = false;
            int i = 0;
            for(int n = labels.length; i < n; i++)
                if(Type.getType(((Field)fields.get(i)).getType()).equals(primitiveType))
                {
                    labels[i] = new Label();
                } else
                {
                    labels[i] = labelForInvalidTypes;
                    hasAnyBadTypeLabel = true;
                }

            Label defaultLabel = new Label();
            mv.visitTableSwitchInsn(0, labels.length - 1, defaultLabel, labels);
            int i = 0;
            for(int n = labels.length; i < n; i++)
                if(!labels[i].equals(labelForInvalidTypes))
                {
                    Field field = (Field)fields.get(i);
                    mv.visitLabel(labels[i]);
                    mv.visitFrame(3, 0, null, 0, null);
                    mv.visitVarInsn(25, 1);
                    mv.visitTypeInsn(192, classNameInternal);
                    mv.visitVarInsn(loadValueInstruction, 3);
                    mv.visitFieldInsn(181, field.getDeclaringClass().getName().replace('.', '/'), field.getName(), typeNameInternal);
                    mv.visitInsn(177);
                }

            if(hasAnyBadTypeLabel)
            {
                mv.visitLabel(labelForInvalidTypes);
                mv.visitFrame(3, 0, null, 0, null);
                insertThrowExceptionForFieldType(mv, primitiveType.getClassName());
            }
            mv.visitLabel(defaultLabel);
            mv.visitFrame(3, 0, null, 0, null);
        }
        mv = insertThrowExceptionForFieldNotFound(mv);
        mv.visitMaxs(maxStack, maxLocals);
        mv.visitEnd();
    }

    private static void insertGetPrimitive(ClassWriter cw, String classNameInternal, ArrayList fields, Type primitiveType)
    {
        int maxStack = 6;
        String typeNameInternal = primitiveType.getDescriptor();
        String getterMethodName;
        int returnValueInstruction;
        switch(primitiveType.getSort())
        {
        case 1: // '\001'
            getterMethodName = "getBoolean";
            returnValueInstruction = 172;
            break;

        case 3: // '\003'
            getterMethodName = "getByte";
            returnValueInstruction = 172;
            break;

        case 2: // '\002'
            getterMethodName = "getChar";
            returnValueInstruction = 172;
            break;

        case 4: // '\004'
            getterMethodName = "getShort";
            returnValueInstruction = 172;
            break;

        case 5: // '\005'
            getterMethodName = "getInt";
            returnValueInstruction = 172;
            break;

        case 6: // '\006'
            getterMethodName = "getFloat";
            returnValueInstruction = 174;
            break;

        case 7: // '\007'
            getterMethodName = "getLong";
            returnValueInstruction = 173;
            break;

        case 8: // '\b'
            getterMethodName = "getDouble";
            returnValueInstruction = 175;
            break;

        default:
            getterMethodName = "get";
            returnValueInstruction = 176;
            break;
        }
        MethodVisitor mv = cw.visitMethod(1, getterMethodName, (new StringBuilder()).append("(Ljava/lang/Object;I)").append(typeNameInternal).toString(), null, null);
        mv.visitCode();
        mv.visitVarInsn(21, 2);
        if(!fields.isEmpty())
        {
            maxStack--;
            Label labels[] = new Label[fields.size()];
            Label labelForInvalidTypes = new Label();
            boolean hasAnyBadTypeLabel = false;
            int i = 0;
            for(int n = labels.length; i < n; i++)
                if(Type.getType(((Field)fields.get(i)).getType()).equals(primitiveType))
                {
                    labels[i] = new Label();
                } else
                {
                    labels[i] = labelForInvalidTypes;
                    hasAnyBadTypeLabel = true;
                }

            Label defaultLabel = new Label();
            mv.visitTableSwitchInsn(0, labels.length - 1, defaultLabel, labels);
            int i = 0;
            for(int n = labels.length; i < n; i++)
            {
                Field field = (Field)fields.get(i);
                if(!labels[i].equals(labelForInvalidTypes))
                {
                    mv.visitLabel(labels[i]);
                    mv.visitFrame(3, 0, null, 0, null);
                    mv.visitVarInsn(25, 1);
                    mv.visitTypeInsn(192, classNameInternal);
                    mv.visitFieldInsn(180, field.getDeclaringClass().getName().replace('.', '/'), field.getName(), typeNameInternal);
                    mv.visitInsn(returnValueInstruction);
                }
            }

            if(hasAnyBadTypeLabel)
            {
                mv.visitLabel(labelForInvalidTypes);
                mv.visitFrame(3, 0, null, 0, null);
                insertThrowExceptionForFieldType(mv, primitiveType.getClassName());
            }
            mv.visitLabel(defaultLabel);
            mv.visitFrame(3, 0, null, 0, null);
        }
        mv = insertThrowExceptionForFieldNotFound(mv);
        mv.visitMaxs(maxStack, 3);
        mv.visitEnd();
    }

    private static MethodVisitor insertThrowExceptionForFieldNotFound(MethodVisitor mv)
    {
        mv.visitTypeInsn(187, "java/lang/IllegalArgumentException");
        mv.visitInsn(89);
        mv.visitTypeInsn(187, "java/lang/StringBuilder");
        mv.visitInsn(89);
        mv.visitLdcInsn("Field not found: ");
        mv.visitMethodInsn(183, "java/lang/StringBuilder", "<init>", "(Ljava/lang/String;)V");
        mv.visitVarInsn(21, 2);
        mv.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(I)Ljava/lang/StringBuilder;");
        mv.visitMethodInsn(182, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;");
        mv.visitMethodInsn(183, "java/lang/IllegalArgumentException", "<init>", "(Ljava/lang/String;)V");
        mv.visitInsn(191);
        return mv;
    }

    private static MethodVisitor insertThrowExceptionForFieldType(MethodVisitor mv, String fieldType)
    {
        mv.visitTypeInsn(187, "java/lang/IllegalArgumentException");
        mv.visitInsn(89);
        mv.visitTypeInsn(187, "java/lang/StringBuilder");
        mv.visitInsn(89);
        mv.visitLdcInsn((new StringBuilder()).append("Field not declared as ").append(fieldType).append(": ").toString());
        mv.visitMethodInsn(183, "java/lang/StringBuilder", "<init>", "(Ljava/lang/String;)V");
        mv.visitVarInsn(21, 2);
        mv.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(I)Ljava/lang/StringBuilder;");
        mv.visitMethodInsn(182, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;");
        mv.visitMethodInsn(183, "java/lang/IllegalArgumentException", "<init>", "(Ljava/lang/String;)V");
        mv.visitInsn(191);
        return mv;
    }

    private String fieldNames[];
    private Class fieldTypes[];
    private Field fields[];
}
