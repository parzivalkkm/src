// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableScope.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            SimpleSet

public interface VariableScope
{

    public abstract SimpleSet lookupVariable(String s);
}
