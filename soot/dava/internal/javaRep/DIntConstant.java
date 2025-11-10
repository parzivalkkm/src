// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DIntConstant.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.jimple.IntConstant;

public class DIntConstant extends IntConstant
{

    private DIntConstant(int value, Type type)
    {
        super(value);
        this.type = type;
    }

    public static DIntConstant v(int value, Type type)
    {
        return new DIntConstant(value, type);
    }

    public String toString()
    {
        if(type != null)
        {
            if(type instanceof BooleanType)
                return value != 0 ? "true" : "false";
            if(type instanceof CharType)
            {
                String ch;
                switch(value)
                {
                case 8: // '\b'
                    ch = "\\b";
                    break;

                case 9: // '\t'
                    ch = "\\t";
                    break;

                case 10: // '\n'
                    ch = "\\n";
                    break;

                case 12: // '\f'
                    ch = "\\f";
                    break;

                case 13: // '\r'
                    ch = "\\r";
                    break;

                case 34: // '"'
                    ch = "\\\"";
                    break;

                case 39: // '\''
                    ch = "\\'";
                    break;

                case 92: // '\\'
                    ch = "\\\\";
                    break;

                default:
                    if(value > 31 && value < 127)
                    {
                        ch = (new Character((char)value)).toString();
                        break;
                    }
                    for(ch = Integer.toHexString(value); ch.length() < 4; ch = (new StringBuilder()).append("0").append(ch).toString());
                    if(ch.length() > 4)
                        ch = ch.substring(ch.length() - 4);
                    ch = (new StringBuilder()).append("\\u").append(ch).toString();
                    break;
                }
                return (new StringBuilder()).append("'").append(ch).append("'").toString();
            }
            if(type instanceof ByteType)
                return (new StringBuilder()).append("(byte) ").append(Integer.toString(value)).toString();
        }
        return Integer.toString(value);
    }

    public Type type;
}
