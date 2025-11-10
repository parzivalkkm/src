// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n;

import java.util.Locale;

// Referenced classes of package org.bouncycastle.i18n:
//            ErrorBundle

public class LocalizedException extends Exception
{

    public LocalizedException(ErrorBundle errorbundle)
    {
        super(errorbundle.getText(Locale.getDefault()));
        message = errorbundle;
    }

    public LocalizedException(ErrorBundle errorbundle, Throwable throwable)
    {
        super(errorbundle.getText(Locale.getDefault()));
        message = errorbundle;
        cause = throwable;
    }

    public ErrorBundle getErrorMessage()
    {
        return message;
    }

    public Throwable getCause()
    {
        return cause;
    }

    protected ErrorBundle message;
    private Throwable cause;
}
