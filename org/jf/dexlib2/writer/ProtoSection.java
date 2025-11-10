// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoSection.java

package org.jf.dexlib2.writer;


// Referenced classes of package org.jf.dexlib2.writer:
//            IndexSection

public interface ProtoSection
    extends IndexSection
{

    public abstract Object getShorty(Object obj);

    public abstract Object getReturnType(Object obj);

    public abstract Object getParameters(Object obj);
}
