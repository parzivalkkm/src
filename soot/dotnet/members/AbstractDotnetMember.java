// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDotnetMember.java

package soot.dotnet.members;

import soot.SootClass;
import soot.Value;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.NullConstant;
import soot.jimple.StringConstant;

// Referenced classes of package soot.dotnet.members:
//            DotnetTypeMember

public abstract class AbstractDotnetMember
    implements DotnetTypeMember
{

    public AbstractDotnetMember()
    {
    }

    public static Value checkRewriteCilSpecificMember(SootClass declaringClass, String fieldMethodName)
    {
        if(declaringClass.getName().equals("System.String") && fieldMethodName.equals("Empty"))
            return StringConstant.v("");
        if(declaringClass.getName().equals("System.Array") && fieldMethodName.equals("Empty"))
            return NullConstant.v();
        else
            return null;
    }
}
