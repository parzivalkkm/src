// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleVerifier.java

package org.objectweb.asm.tree.analysis;

import java.util.Iterator;
import java.util.List;
import org.objectweb.asm.Type;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            BasicVerifier, BasicValue, AnalyzerException, Value

public class SimpleVerifier extends BasicVerifier
{

    public SimpleVerifier()
    {
        this(null, null, false);
    }

    public SimpleVerifier(Type currentClass, Type currentSuperClass, boolean isInterface)
    {
        this(currentClass, currentSuperClass, null, isInterface);
    }

    public SimpleVerifier(Type currentClass, Type currentSuperClass, List currentClassInterfaces, boolean isInterface)
    {
        this(0x90000, currentClass, currentSuperClass, currentClassInterfaces, isInterface);
        if(getClass() != org/objectweb/asm/tree/analysis/SimpleVerifier)
            throw new IllegalStateException();
        else
            return;
    }

    protected SimpleVerifier(int api, Type currentClass, Type currentSuperClass, List currentClassInterfaces, boolean isInterface)
    {
        super(api);
        loader = getClass().getClassLoader();
        this.currentClass = currentClass;
        this.currentSuperClass = currentSuperClass;
        this.currentClassInterfaces = currentClassInterfaces;
        this.isInterface = isInterface;
    }

    public void setClassLoader(ClassLoader loader)
    {
        this.loader = loader;
    }

    public BasicValue newValue(Type type)
    {
        if(type == null)
            return BasicValue.UNINITIALIZED_VALUE;
        boolean isArray = type.getSort() == 9;
        if(isArray)
            switch(type.getElementType().getSort())
            {
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
                return new BasicValue(type);
            }
        BasicValue value = super.newValue(type);
        if(BasicValue.REFERENCE_VALUE.equals(value))
            if(isArray)
            {
                value = newValue(type.getElementType());
                StringBuilder descriptor = new StringBuilder();
                for(int i = 0; i < type.getDimensions(); i++)
                    descriptor.append('[');

                descriptor.append(value.getType().getDescriptor());
                value = new BasicValue(Type.getType(descriptor.toString()));
            } else
            {
                value = new BasicValue(type);
            }
        return value;
    }

    protected boolean isArrayValue(BasicValue value)
    {
        Type type = value.getType();
        return type != null && (type.getSort() == 9 || type.equals(NULL_TYPE));
    }

    protected BasicValue getElementValue(BasicValue objectArrayValue)
        throws AnalyzerException
    {
        Type arrayType = objectArrayValue.getType();
        if(arrayType != null)
        {
            if(arrayType.getSort() == 9)
                return newValue(Type.getType(arrayType.getDescriptor().substring(1)));
            if(arrayType.equals(NULL_TYPE))
                return objectArrayValue;
        }
        throw new AssertionError();
    }

    protected boolean isSubTypeOf(BasicValue value, BasicValue expected)
    {
        Type expectedType = expected.getType();
        Type type = value.getType();
        switch(expectedType.getSort())
        {
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return type.equals(expectedType);

        case 9: // '\t'
        case 10: // '\n'
            if(type.equals(NULL_TYPE))
                return true;
            if(type.getSort() == 10 || type.getSort() == 9)
            {
                if(isAssignableFrom(expectedType, type))
                    return true;
                if(getClass(expectedType).isInterface())
                    return java/lang/Object.isAssignableFrom(getClass(type));
                else
                    return false;
            } else
            {
                return false;
            }
        }
        throw new AssertionError();
    }

    public BasicValue merge(BasicValue value1, BasicValue value2)
    {
        if(!value1.equals(value2))
        {
            Type type1 = value1.getType();
            Type type2 = value2.getType();
            if(type1 != null && (type1.getSort() == 10 || type1.getSort() == 9) && type2 != null && (type2.getSort() == 10 || type2.getSort() == 9))
            {
                if(type1.equals(NULL_TYPE))
                    return value2;
                if(type2.equals(NULL_TYPE))
                    return value1;
                if(isAssignableFrom(type1, type2))
                    return value1;
                if(isAssignableFrom(type2, type1))
                    return value2;
                int numDimensions = 0;
                if(type1.getSort() == 9 && type2.getSort() == 9 && type1.getDimensions() == type2.getDimensions() && type1.getElementType().getSort() == 10 && type2.getElementType().getSort() == 10)
                {
                    numDimensions = type1.getDimensions();
                    type1 = type1.getElementType();
                    type2 = type2.getElementType();
                }
                do
                {
                    if(type1 == null || isInterface(type1))
                        return newArrayValue(Type.getObjectType("java/lang/Object"), numDimensions);
                    type1 = getSuperClass(type1);
                } while(!isAssignableFrom(type1, type2));
                return newArrayValue(type1, numDimensions);
            } else
            {
                return BasicValue.UNINITIALIZED_VALUE;
            }
        } else
        {
            return value1;
        }
    }

    private BasicValue newArrayValue(Type type, int dimensions)
    {
        if(dimensions == 0)
            return newValue(type);
        StringBuilder descriptor = new StringBuilder();
        for(int i = 0; i < dimensions; i++)
            descriptor.append('[');

        descriptor.append(type.getDescriptor());
        return newValue(Type.getType(descriptor.toString()));
    }

    protected boolean isInterface(Type type)
    {
        if(currentClass != null && currentClass.equals(type))
            return isInterface;
        else
            return getClass(type).isInterface();
    }

    protected Type getSuperClass(Type type)
    {
        if(currentClass != null && currentClass.equals(type))
        {
            return currentSuperClass;
        } else
        {
            Class superClass = getClass(type).getSuperclass();
            return superClass != null ? Type.getType(superClass) : null;
        }
    }

    protected boolean isAssignableFrom(Type type1, Type type2)
    {
label0:
        {
label1:
            {
                if(type1.equals(type2))
                    return true;
                if(currentClass != null && currentClass.equals(type1))
                {
                    if(getSuperClass(type2) == null)
                        return false;
                    if(isInterface)
                        return type2.getSort() == 10 || type2.getSort() == 9;
                    else
                        return isAssignableFrom(type1, getSuperClass(type2));
                }
                if(currentClass == null || !currentClass.equals(type2))
                    break label0;
                if(isAssignableFrom(type1, currentSuperClass))
                    return true;
                if(currentClassInterfaces == null)
                    break label1;
                Iterator iterator = currentClassInterfaces.iterator();
                Type currentClassInterface;
                do
                {
                    if(!iterator.hasNext())
                        break label1;
                    currentClassInterface = (Type)iterator.next();
                } while(!isAssignableFrom(type1, currentClassInterface));
                return true;
            }
            return false;
        }
        return getClass(type1).isAssignableFrom(getClass(type2));
    }

    protected Class getClass(Type type)
    {
        try
        {
            if(type.getSort() == 9)
                return Class.forName(type.getDescriptor().replace('/', '.'), false, loader);
        }
        catch(ClassNotFoundException e)
        {
            throw new TypeNotPresentException(e.toString(), e);
        }
        return Class.forName(type.getClassName(), false, loader);
    }

    public volatile Value merge(Value value, Value value1)
    {
        return merge((BasicValue)value, (BasicValue)value1);
    }

    public volatile Value newValue(Type type)
    {
        return newValue(type);
    }

    private final Type currentClass;
    private final Type currentSuperClass;
    private final List currentClassInterfaces;
    private final boolean isInterface;
    private ClassLoader loader;
}
