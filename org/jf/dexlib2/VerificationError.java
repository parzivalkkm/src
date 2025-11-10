// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VerificationError.java

package org.jf.dexlib2;

import com.google.common.collect.Maps;
import java.util.HashMap;
import org.jf.util.ExceptionWithContext;

public class VerificationError
{

    public VerificationError()
    {
    }

    public static String getVerificationErrorName(int verificationError)
    {
        switch(verificationError)
        {
        case 1: // '\001'
            return "generic-error";

        case 2: // '\002'
            return "no-such-class";

        case 3: // '\003'
            return "no-such-field";

        case 4: // '\004'
            return "no-such-method";

        case 5: // '\005'
            return "illegal-class-access";

        case 6: // '\006'
            return "illegal-field-access";

        case 7: // '\007'
            return "illegal-method-access";

        case 8: // '\b'
            return "class-change-error";

        case 9: // '\t'
            return "instantiation-error";
        }
        return null;
    }

    public static int getVerificationError(String verificationError)
    {
        Integer ret = (Integer)verificationErrorNames.get(verificationError);
        if(ret == null)
            throw new ExceptionWithContext("Invalid verification error: %s", new Object[] {
                verificationError
            });
        else
            return ret.intValue();
    }

    public static boolean isValidVerificationError(int verificationError)
    {
        return verificationError > 0 && verificationError < 10;
    }

    public static final int GENERIC = 1;
    public static final int NO_SUCH_CLASS = 2;
    public static final int NO_SUCH_FIELD = 3;
    public static final int NO_SUCH_METHOD = 4;
    public static final int ILLEGAL_CLASS_ACCESS = 5;
    public static final int ILLEGAL_FIELD_ACCESS = 6;
    public static final int ILLEGAL_METHOD_ACCESS = 7;
    public static final int CLASS_CHANGE_ERROR = 8;
    public static final int INSTANTIATION_ERROR = 9;
    private static final HashMap verificationErrorNames;

    static 
    {
        verificationErrorNames = Maps.newHashMap();
        verificationErrorNames.put("generic-error", Integer.valueOf(1));
        verificationErrorNames.put("no-such-class", Integer.valueOf(2));
        verificationErrorNames.put("no-such-field", Integer.valueOf(3));
        verificationErrorNames.put("no-such-method", Integer.valueOf(4));
        verificationErrorNames.put("illegal-class-access", Integer.valueOf(5));
        verificationErrorNames.put("illegal-field-access", Integer.valueOf(6));
        verificationErrorNames.put("illegal-method-access", Integer.valueOf(7));
        verificationErrorNames.put("class-change-error", Integer.valueOf(8));
        verificationErrorNames.put("instantiation-error", Integer.valueOf(9));
    }
}
