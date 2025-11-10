// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodSubSignature.java

package soot;

import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.util.NumberedString;
import soot.util.StringNumberer;

// Referenced classes of package soot:
//            Scene, SootMethodRef, SootClass, Type, 
//            SootMethod

public class MethodSubSignature
{

    public MethodSubSignature(SootMethodRef r)
    {
        methodName = r.getName();
        returnType = r.getReturnType();
        parameterTypes = r.getParameterTypes();
        numberedSubSig = r.getSubSignature();
    }

    public MethodSubSignature(NumberedString subsig)
    {
        numberedSubSig = subsig;
        Matcher m = PATTERN_METHOD_SUBSIG.matcher(subsig.toString());
        if(!m.matches())
            throw new IllegalArgumentException((new StringBuilder()).append("Not a valid subsignature: ").append(subsig).toString());
        Scene sc = Scene.v();
        methodName = m.group(2);
        returnType = sc.getTypeUnsafe(m.group(1));
        String parameters = m.group(3);
        String spl[] = parameters.split(",");
        parameterTypes = new ArrayList(spl.length);
        if(parameters != null && !parameters.isEmpty())
        {
            String as[] = spl;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String p = as[j];
                parameterTypes.add(sc.getTypeUnsafe(p.trim()));
            }

        }
    }

    public MethodSubSignature(String methodName, Type returnType, List parameterTypes)
    {
        this.methodName = methodName;
        this.returnType = returnType;
        this.parameterTypes = parameterTypes;
        numberedSubSig = Scene.v().getSubSigNumberer().findOrAdd((new StringBuilder()).append(returnType).append(" ").append(methodName).append("(").append(Joiner.on(',').join(parameterTypes)).append(")").toString());
    }

    public MethodSubSignature(Stmt callSite)
    {
        this(callSite.getInvokeExpr().getMethodRef().getSubSignature());
    }

    public String getMethodName()
    {
        return methodName;
    }

    public Type getReturnType()
    {
        return returnType;
    }

    public List getParameterTypes()
    {
        return parameterTypes;
    }

    public NumberedString getNumberedSubSig()
    {
        return numberedSubSig;
    }

    public SootMethod getInClassUnsafe(SootClass c)
    {
        return c.getMethodUnsafe(numberedSubSig);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (numberedSubSig != null ? numberedSubSig.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        MethodSubSignature other = (MethodSubSignature)obj;
        if(numberedSubSig == null)
        {
            if(other.numberedSubSig != null)
                return false;
        } else
        if(!numberedSubSig.equals(other.numberedSubSig))
            return false;
        return true;
    }

    public String toString()
    {
        return numberedSubSig.toString();
    }

    public final String methodName;
    public final Type returnType;
    public final List parameterTypes;
    public final NumberedString numberedSubSig;
    private static final Pattern PATTERN_METHOD_SUBSIG = Pattern.compile("(?<returnType>.*?) (?<methodName>.*?)\\((?<parameters>.*?)\\)");

}
