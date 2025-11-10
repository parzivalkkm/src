// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple.parser;


public class Yytoken
{

    public Yytoken(int i, Object obj)
    {
        type = 0;
        value = null;
        type = i;
        value = obj;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        switch(type)
        {
        case 0: // '\0'
            stringbuffer.append("VALUE(").append(value).append(")");
            break;

        case 1: // '\001'
            stringbuffer.append("LEFT BRACE({)");
            break;

        case 2: // '\002'
            stringbuffer.append("RIGHT BRACE(})");
            break;

        case 3: // '\003'
            stringbuffer.append("LEFT SQUARE([)");
            break;

        case 4: // '\004'
            stringbuffer.append("RIGHT SQUARE(])");
            break;

        case 5: // '\005'
            stringbuffer.append("COMMA(,)");
            break;

        case 6: // '\006'
            stringbuffer.append("COLON(:)");
            break;

        case -1: 
            stringbuffer.append("END OF FILE");
            break;
        }
        return stringbuffer.toString();
    }

    public static final int TYPE_VALUE = 0;
    public static final int TYPE_LEFT_BRACE = 1;
    public static final int TYPE_RIGHT_BRACE = 2;
    public static final int TYPE_LEFT_SQUARE = 3;
    public static final int TYPE_RIGHT_SQUARE = 4;
    public static final int TYPE_COMMA = 5;
    public static final int TYPE_COLON = 6;
    public static final int TYPE_EOF = -1;
    public int type;
    public Object value;
}
