// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ActionCode.java

package ppg.code;


// Referenced classes of package ppg.code:
//            Code

public class ActionCode extends Code
{

    public ActionCode(String actionCode)
    {
        value = actionCode;
    }

    public Object clone()
    {
        return new ActionCode(value.toString());
    }

    public String toString()
    {
        return "action code {:\n" + value + "\n:}\n";
    }
}
