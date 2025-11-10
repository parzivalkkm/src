// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Encloser.java

package org.apache.commons.math3.geometry.enclosing;


// Referenced classes of package org.apache.commons.math3.geometry.enclosing:
//            EnclosingBall

public interface Encloser
{

    public abstract EnclosingBall enclose(Iterable iterable);
}
