// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityHashingStrategy.java

package gnu.trove.strategy;


// Referenced classes of package gnu.trove.strategy:
//            HashingStrategy

public class IdentityHashingStrategy
    implements HashingStrategy
{

    public IdentityHashingStrategy()
    {
    }

    public int computeHashCode(Object object)
    {
        return System.identityHashCode(object);
    }

    public boolean equals(Object o1, Object o2)
    {
        return o1 == o2;
    }

    static final long serialVersionUID = 0xb7fe9f6751a8d858L;
    public static final IdentityHashingStrategy INSTANCE = new IdentityHashingStrategy();

}
