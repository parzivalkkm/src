// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.Function1;

// Referenced classes of package scala.util.parsing.json:
//            JSONFormat$

public abstract class JSONType
{

    public abstract String toString(Function1 function1);

    public String toString()
    {
        return toString(JSONFormat$.MODULE$.defaultFormatter());
    }

    public JSONType()
    {
    }
}
