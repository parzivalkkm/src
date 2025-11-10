// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AliasToken.java

package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token

public final class AliasToken extends Token
{

    public AliasToken(String value, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        if(value == null)
        {
            throw new NullPointerException("alias is expected");
        } else
        {
            this.value = value;
            return;
        }
    }

    public String getValue()
    {
        return value;
    }

    public Token.ID getTokenId()
    {
        return Token.ID.Alias;
    }

    private final String value;
}
