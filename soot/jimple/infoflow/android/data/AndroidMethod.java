// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidMethod.java

package soot.jimple.infoflow.android.data;

import java.util.*;
import soot.SootMethod;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;

public class AndroidMethod extends SootMethodAndClass
{

    public AndroidMethod(String methodName, String returnType, String className)
    {
        super(methodName, className, returnType, new ArrayList());
        sourceSinkType = SourceSinkType.Undefined;
        permissions = null;
    }

    public AndroidMethod(String methodName, List parameters, String returnType, String className)
    {
        super(methodName, className, returnType, parameters);
        sourceSinkType = SourceSinkType.Undefined;
        permissions = null;
    }

    public AndroidMethod(String methodName, List parameters, String returnType, String className, Set permissions)
    {
        super(methodName, className, returnType, parameters);
        sourceSinkType = SourceSinkType.Undefined;
        this.permissions = permissions;
    }

    public AndroidMethod(SootMethod sm)
    {
        super(sm);
        sourceSinkType = SourceSinkType.Undefined;
        permissions = null;
    }

    public AndroidMethod(SootMethodAndClass methodAndClass)
    {
        super(methodAndClass);
        sourceSinkType = SourceSinkType.Undefined;
        permissions = null;
    }

    public Set getPermissions()
    {
        return permissions != null ? permissions : Collections.emptySet();
    }

    public void setSourceSinkType(SourceSinkType sourceSinkType)
    {
        this.sourceSinkType = sourceSinkType;
    }

    public void addPermission(String permission)
    {
        if(permissions == null)
            permissions = new HashSet();
        permissions.add(permission);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(getSignature());
        if(permissions != null)
        {
            String perm;
            for(Iterator iterator = permissions.iterator(); iterator.hasNext(); sb.append(perm))
            {
                perm = (String)iterator.next();
                sb.append(" ");
            }

        }
        if(sourceSinkType != SourceSinkType.Undefined)
            sb.append(" ->");
        if(sourceSinkType == SourceSinkType.Source)
            sb.append(" _SOURCE_");
        else
        if(sourceSinkType == SourceSinkType.Sink)
            sb.append(" _SINK_ ");
        else
        if(sourceSinkType == SourceSinkType.Neither)
            sb.append(" _NONE_");
        else
        if(sourceSinkType == SourceSinkType.Both)
            sb.append(" _BOTH_");
        return sb.toString();
    }

    public String getSignatureAndPermissions()
    {
        String s = getSignature();
        if(permissions != null)
        {
            for(Iterator iterator = permissions.iterator(); iterator.hasNext();)
            {
                String perm = (String)iterator.next();
                s = (new StringBuilder()).append(s).append(" ").append(perm).toString();
            }

        }
        return s;
    }

    public boolean isAnnotated()
    {
        return sourceSinkType != SourceSinkType.Undefined;
    }

    public SourceSinkType getSourceSinkType()
    {
        return sourceSinkType;
    }

    public static AndroidMethod createFromSignature(String signature)
    {
        if(!signature.startsWith("<"))
            signature = (new StringBuilder()).append("<").append(signature).toString();
        if(!signature.endsWith(">"))
            signature = (new StringBuilder()).append(signature).append(">").toString();
        SootMethodAndClass smac = SootMethodRepresentationParser.v().parseSootMethodString(signature);
        if(smac == null)
            return null;
        else
            return new AndroidMethod(smac.getMethodName(), smac.getParameters(), smac.getReturnType(), smac.getClassName());
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (permissions != null ? permissions.hashCode() : 0);
        result = 31 * result + (sourceSinkType != null ? sourceSinkType.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        AndroidMethod other = (AndroidMethod)obj;
        if(permissions == null)
        {
            if(other.permissions != null)
                return false;
        } else
        if(!permissions.equals(other.permissions))
            return false;
        return sourceSinkType == other.sourceSinkType;
    }

    private Set permissions;
    private SourceSinkType sourceSinkType;
}
