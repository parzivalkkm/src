// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitCode.java

package ppg.code;


// Referenced classes of package ppg.code:
//            Code

public class InitCode extends Code
{

    public InitCode(String initCode)
    {
        value = initCode;
    }

    public Object clone()
    {
        return new InitCode(value.toString());
    }

    public String toString()
    {
        return "init code {:\n" + value + "\n:}\n";
    }
}
