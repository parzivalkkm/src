// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashingStrategy.java

package gnu.trove.strategy;

import java.io.Serializable;

public interface HashingStrategy
    extends Serializable
{

    public abstract int computeHashCode(Object obj);

    public abstract boolean equals(Object obj, Object obj1);

    public static final long serialVersionUID = 0x4ebe714f7ec54274L;
}
