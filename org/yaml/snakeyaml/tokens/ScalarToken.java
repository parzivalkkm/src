// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalarToken.java

package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token

public final class ScalarToken extends Token
{

    public ScalarToken(String value, Mark startMark, Mark endMark, boolean plain)
    {
        this(value, plain, startMark, endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN);
    }

    public ScalarToken(String value, boolean plain, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle style)
    {
        super(startMark, endMark);
        this.value = value;
        this.plain = plain;
        if(style == null)
        {
            throw new NullPointerException("Style must be provided.");
        } else
        {
            this.style = style;
            return;
        }
    }

    public boolean getPlain()
    {
        return plain;
    }

    public String getValue()
    {
        return value;
    }

    public org.yaml.snakeyaml.DumperOptions.ScalarStyle getStyle()
    {
        return style;
    }

    public Token.ID getTokenId()
    {
        return Token.ID.Scalar;
    }

    private final String value;
    private final boolean plain;
    private final org.yaml.snakeyaml.DumperOptions.ScalarStyle style;
}
