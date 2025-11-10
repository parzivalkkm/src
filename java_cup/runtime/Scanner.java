// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scanner.java

package java_cup.runtime;


// Referenced classes of package java_cup.runtime:
//            Symbol

public interface Scanner
{

    public abstract Symbol next_token()
        throws Exception;
}
