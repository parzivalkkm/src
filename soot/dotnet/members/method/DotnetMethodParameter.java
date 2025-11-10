// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetMethodParameter.java

package soot.dotnet.members.method;

import java.util.*;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.types.DotnetTypeFactory;

public class DotnetMethodParameter
{

    public DotnetMethodParameter()
    {
    }

    public static List toSootTypeParamsList(List parameterList)
    {
        List types = new ArrayList();
        soot.Type type;
        for(Iterator iterator = parameterList.iterator(); iterator.hasNext(); types.add(type))
        {
            soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition parameter = (soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition)iterator.next();
            type = DotnetTypeFactory.toSootType(parameter.getType());
        }

        return types;
    }
}
