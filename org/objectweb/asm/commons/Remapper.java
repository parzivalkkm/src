// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Remapper.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;
import org.objectweb.asm.signature.*;

// Referenced classes of package org.objectweb.asm.commons:
//            SignatureRemapper

public abstract class Remapper
{

    public Remapper()
    {
    }

    public String mapDesc(String descriptor)
    {
        return mapType(Type.getType(descriptor)).getDescriptor();
    }

    private Type mapType(Type type)
    {
        switch(type.getSort())
        {
        case 9: // '\t'
            StringBuilder remappedDescriptor = new StringBuilder();
            for(int i = 0; i < type.getDimensions(); i++)
                remappedDescriptor.append('[');

            remappedDescriptor.append(mapType(type.getElementType()).getDescriptor());
            return Type.getType(remappedDescriptor.toString());

        case 10: // '\n'
            String remappedInternalName = map(type.getInternalName());
            return remappedInternalName == null ? type : Type.getObjectType(remappedInternalName);

        case 11: // '\013'
            return Type.getMethodType(mapMethodDesc(type.getDescriptor()));
        }
        return type;
    }

    public String mapType(String internalName)
    {
        if(internalName == null)
            return null;
        else
            return mapType(Type.getObjectType(internalName)).getInternalName();
    }

    public String[] mapTypes(String internalNames[])
    {
        String remappedInternalNames[] = null;
        for(int i = 0; i < internalNames.length; i++)
        {
            String internalName = internalNames[i];
            String remappedInternalName = mapType(internalName);
            if(remappedInternalName == null)
                continue;
            if(remappedInternalNames == null)
                remappedInternalNames = (String[])internalNames.clone();
            remappedInternalNames[i] = remappedInternalName;
        }

        return remappedInternalNames == null ? internalNames : remappedInternalNames;
    }

    public String mapMethodDesc(String methodDescriptor)
    {
        if("()V".equals(methodDescriptor))
            return methodDescriptor;
        StringBuilder stringBuilder = new StringBuilder("(");
        Type atype[] = Type.getArgumentTypes(methodDescriptor);
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type argumentType = atype[j];
            stringBuilder.append(mapType(argumentType).getDescriptor());
        }

        Type returnType = Type.getReturnType(methodDescriptor);
        if(returnType == Type.VOID_TYPE)
            stringBuilder.append(")V");
        else
            stringBuilder.append(')').append(mapType(returnType).getDescriptor());
        return stringBuilder.toString();
    }

    public Object mapValue(Object value)
    {
        if(value instanceof Type)
            return mapType((Type)value);
        if(value instanceof Handle)
        {
            Handle handle = (Handle)value;
            boolean isFieldHandle = handle.getTag() <= 4;
            return new Handle(handle.getTag(), mapType(handle.getOwner()), isFieldHandle ? mapFieldName(handle.getOwner(), handle.getName(), handle.getDesc()) : mapMethodName(handle.getOwner(), handle.getName(), handle.getDesc()), isFieldHandle ? mapDesc(handle.getDesc()) : mapMethodDesc(handle.getDesc()), handle.isInterface());
        }
        if(value instanceof ConstantDynamic)
        {
            ConstantDynamic constantDynamic = (ConstantDynamic)value;
            int bootstrapMethodArgumentCount = constantDynamic.getBootstrapMethodArgumentCount();
            Object remappedBootstrapMethodArguments[] = new Object[bootstrapMethodArgumentCount];
            for(int i = 0; i < bootstrapMethodArgumentCount; i++)
                remappedBootstrapMethodArguments[i] = mapValue(constantDynamic.getBootstrapMethodArgument(i));

            String descriptor = constantDynamic.getDescriptor();
            return new ConstantDynamic(mapInvokeDynamicMethodName(constantDynamic.getName(), descriptor), mapDesc(descriptor), (Handle)mapValue(constantDynamic.getBootstrapMethod()), remappedBootstrapMethodArguments);
        } else
        {
            return value;
        }
    }

    public String mapSignature(String signature, boolean typeSignature)
    {
        if(signature == null)
            return null;
        SignatureReader signatureReader = new SignatureReader(signature);
        SignatureWriter signatureWriter = new SignatureWriter();
        SignatureVisitor signatureRemapper = createSignatureRemapper(signatureWriter);
        if(typeSignature)
            signatureReader.acceptType(signatureRemapper);
        else
            signatureReader.accept(signatureRemapper);
        return signatureWriter.toString();
    }

    /**
     * @deprecated Method createRemappingSignatureAdapter is deprecated
     */

    protected SignatureVisitor createRemappingSignatureAdapter(SignatureVisitor signatureVisitor)
    {
        return createSignatureRemapper(signatureVisitor);
    }

    protected SignatureVisitor createSignatureRemapper(SignatureVisitor signatureVisitor)
    {
        return new SignatureRemapper(signatureVisitor, this);
    }

    public String mapAnnotationAttributeName(String descriptor, String name)
    {
        return name;
    }

    public String mapInnerClassName(String name, String ownerName, String innerName)
    {
        String remappedInnerName = mapType(name);
        if(remappedInnerName.equals(name))
            return innerName;
        int originSplit = name.lastIndexOf('/');
        int remappedSplit = remappedInnerName.lastIndexOf('/');
        if(originSplit != -1 && remappedSplit != -1 && name.substring(originSplit).equals(remappedInnerName.substring(remappedSplit)))
            return innerName;
        if(remappedInnerName.contains("$"))
        {
            int index;
            for(index = remappedInnerName.lastIndexOf('$') + 1; index < remappedInnerName.length() && Character.isDigit(remappedInnerName.charAt(index)); index++);
            return remappedInnerName.substring(index);
        } else
        {
            return innerName;
        }
    }

    public String mapMethodName(String owner, String name, String descriptor)
    {
        return name;
    }

    public String mapInvokeDynamicMethodName(String name, String descriptor)
    {
        return name;
    }

    public String mapRecordComponentName(String owner, String name, String descriptor)
    {
        return name;
    }

    public String mapFieldName(String owner, String name, String descriptor)
    {
        return name;
    }

    public String mapPackageName(String name)
    {
        return name;
    }

    public String mapModuleName(String name)
    {
        return name;
    }

    public String map(String internalName)
    {
        return internalName;
    }
}
