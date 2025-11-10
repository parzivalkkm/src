// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitValidationException.java

package soot.validation;

import soot.Body;
import soot.Unit;

// Referenced classes of package soot.validation:
//            ValidationException

public class UnitValidationException extends ValidationException
{

    public UnitValidationException(Unit concerned, Body body, String strMessage, boolean isWarning)
    {
        super(concerned, strMessage, formatMsg(strMessage, concerned, body), isWarning);
    }

    public UnitValidationException(Unit concerned, Body body, String strMessage)
    {
        super(concerned, strMessage, formatMsg(strMessage, concerned, body), false);
    }

    private static String formatMsg(String s, Unit u, Body b)
    {
        StringBuilder sb = new StringBuilder();
        sb.append(s).append('\n');
        sb.append("in unit: ").append(u).append('\n');
        sb.append("in body: \n ").append(b).append('\n');
        return sb.toString();
    }

    private static final long serialVersionUID = 1L;
}
