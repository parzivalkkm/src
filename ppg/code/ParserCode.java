// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserCode.java

package ppg.code;


// Referenced classes of package ppg.code:
//            Code

public class ParserCode extends Code
{

    public ParserCode(String classname, String extendsimpls, String parserCode)
    {
        this.classname = classname;
        this.extendsimpls = extendsimpls;
        value = parserCode;
    }

    public Object clone()
    {
        return new ParserCode(classname, extendsimpls, value);
    }

    public String toString()
    {
        if(classname == null)
            classname = "code";
        return "parser " + classname + extendsimpls + " {:\n" + value + "\n:}\n";
    }

    String classname;
    String extendsimpls;
}
