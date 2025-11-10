// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetModifier.java

package soot.dotnet.specifications;

import soot.Modifier;
import soot.dotnet.proto.ProtoAssemblyAllTypes;

public class DotnetModifier
{

    public DotnetModifier()
    {
    }

    public static int toSootModifier(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeDefinition protoType)
    {
        int modifier = convertAccessibility(protoType.getAccessibility());
        if(protoType.getIsAbstract())
            modifier |= 0x400;
        if(protoType.getIsStatic())
            modifier |= 8;
        if(protoType.getIsSealed())
            modifier |= 0x10;
        if(protoType.getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.INTERFACE))
            modifier |= 0x200;
        if(protoType.getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.ENUM))
            modifier |= 0x4000;
        return modifier;
    }

    public static int toSootModifier(soot.dotnet.proto.ProtoAssemblyAllTypes.MethodDefinition methodDefinition)
    {
        int modifier = convertAccessibility(methodDefinition.getAccessibility());
        if(methodDefinition.getIsAbstract())
            modifier |= 0x400;
        if(methodDefinition.getIsStatic())
            modifier |= 8;
        if(methodDefinition.getIsSealed())
            modifier |= 0x10;
        if(methodDefinition.getIsExtern())
            modifier |= 0x100;
        return modifier;
    }

    public static int toSootModifier(soot.dotnet.proto.ProtoAssemblyAllTypes.FieldDefinition fieldDefinition)
    {
        int modifier = convertAccessibility(fieldDefinition.getAccessibility());
        if(fieldDefinition.getIsAbstract() || fieldDefinition.getIsVirtual())
            modifier |= 0x400;
        if(fieldDefinition.getIsStatic())
            modifier |= 8;
        if(fieldDefinition.getIsReadOnly())
            modifier |= 0x10;
        return modifier;
    }

    private static int convertAccessibility(soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility accessibility)
    {
        int modifier = 0;
        static class _cls1
        {

            static final int $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[];

            static 
            {
                $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility = new int[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.values().length];
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.PRIVATE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.INTERNAL.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.PROTECTED_AND_INTERNAL.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.PROTECTED_OR_INTERNAL.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.PUBLIC.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoAssemblyAllTypes$Accessibility[soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.PROTECTED.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility[accessibility.ordinal()])
        {
        case 1: // '\001'
            modifier |= 2;
            break;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            modifier |= 1;
            break;

        case 6: // '\006'
            modifier |= 4;
            break;
        }
        return modifier;
    }
}
