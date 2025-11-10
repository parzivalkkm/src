// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple.parser;


public class ParseException extends Exception
{

    public ParseException(int i)
    {
        this(-1, i, null);
    }

    public ParseException(int i, Object obj)
    {
        this(-1, i, obj);
    }

    public ParseException(int i, int j, Object obj)
    {
        position = i;
        errorType = j;
        unexpectedObject = obj;
    }

    public int getErrorType()
    {
        return errorType;
    }

    public void setErrorType(int i)
    {
        errorType = i;
    }

    public int getPosition()
    {
        return position;
    }

    public void setPosition(int i)
    {
        position = i;
    }

    public Object getUnexpectedObject()
    {
        return unexpectedObject;
    }

    public void setUnexpectedObject(Object obj)
    {
        unexpectedObject = obj;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        switch(errorType)
        {
        case 0: // '\0'
            stringbuffer.append("Unexpected character (").append(unexpectedObject).append(") at position ").append(position).append(".");
            break;

        case 1: // '\001'
            stringbuffer.append("Unexpected token ").append(unexpectedObject).append(" at position ").append(position).append(".");
            break;

        case 2: // '\002'
            stringbuffer.append("Unexpected exception at position ").append(position).append(": ").append(unexpectedObject);
            break;

        default:
            stringbuffer.append("Unkown error at position ").append(position).append(".");
            break;
        }
        return stringbuffer.toString();
    }

    private static final long serialVersionUID = 0x92a2220acb620d5cL;
    public static final int ERROR_UNEXPECTED_CHAR = 0;
    public static final int ERROR_UNEXPECTED_TOKEN = 1;
    public static final int ERROR_UNEXPECTED_EXCEPTION = 2;
    private int errorType;
    private Object unexpectedObject;
    private int position;
}
