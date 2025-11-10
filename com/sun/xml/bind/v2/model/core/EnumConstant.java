// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumConstant.java

package com.sun.xml.bind.v2.model.core;


// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            EnumLeafInfo

public interface EnumConstant
{

    public abstract EnumLeafInfo getEnclosingClass();

    public abstract String getLexicalValue();

    public abstract String getName();
}
