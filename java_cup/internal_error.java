// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   internal_error.java

package java_cup;


// Referenced classes of package java_cup:
//            ErrorManager

public class internal_error extends Exception
{

    public internal_error(String msg)
    {
        super(msg);
    }

    public void crash()
    {
        ErrorManager.getManager().emit_fatal((new StringBuilder("JavaCUP Internal Error Detected: ")).append(getMessage()).toString());
        printStackTrace();
        System.exit(-1);
    }
}
