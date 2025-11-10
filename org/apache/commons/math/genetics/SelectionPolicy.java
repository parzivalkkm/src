// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SelectionPolicy.java

package org.apache.commons.math.genetics;


// Referenced classes of package org.apache.commons.math.genetics:
//            Population, ChromosomePair

public interface SelectionPolicy
{

    public abstract ChromosomePair select(Population population);
}
