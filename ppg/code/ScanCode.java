// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScanCode.java

package ppg.code;


// Referenced classes of package ppg.code:
//            Code

public class ScanCode extends Code
{

    public ScanCode(String scanCode)
    {
        value = scanCode;
    }

    public Object clone()
    {
        return new ScanCode(value.toString());
    }

    public String toString()
    {
        return "scan with {:" + value + ":};";
    }
}
