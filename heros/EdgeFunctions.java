// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeFunctions.java

package heros;


// Referenced classes of package heros:
//            EdgeFunction

public interface EdgeFunctions
{

    public abstract EdgeFunction getNormalEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3);

    public abstract EdgeFunction getCallEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3);

    public abstract EdgeFunction getReturnEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5);

    public abstract EdgeFunction getCallToReturnEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3);
}
