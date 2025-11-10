// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetField.java

package soot.dotnet.members;

import soot.SootField;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.specifications.DotnetModifier;
import soot.dotnet.types.DotnetTypeFactory;

// Referenced classes of package soot.dotnet.members:
//            AbstractDotnetMember

public class DotnetField extends AbstractDotnetMember
{

    public DotnetField(soot.dotnet.proto.ProtoAssemblyAllTypes.FieldDefinition protoField)
    {
        this.protoField = protoField;
    }

    public SootField makeSootField()
    {
        int modifier = DotnetModifier.toSootModifier(protoField);
        soot.Type type = DotnetTypeFactory.toSootType(protoField.getType());
        String name = protoField.getName();
        return new SootField(name, type, modifier);
    }

    private final soot.dotnet.proto.ProtoAssemblyAllTypes.FieldDefinition protoField;
}
