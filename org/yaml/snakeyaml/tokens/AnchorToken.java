// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnchorToken.java

package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token

public final class AnchorToken extends Token
{

    public AnchorToken(String value, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        this.value = value;
    }

    public String getValue()
    {
        return value;
    }

    public Token.ID getTokenId()
    {
        return Token.ID.Anchor;
    }

    private final String value;
}
