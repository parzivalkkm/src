// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectiveToken.java

package org.yaml.snakeyaml.tokens;

import java.util.List;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token

public final class DirectiveToken extends Token
{

    public DirectiveToken(String name, List value, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        this.name = name;
        if(value != null && value.size() != 2)
        {
            throw new YAMLException((new StringBuilder()).append("Two strings must be provided instead of ").append(value.size()).toString());
        } else
        {
            this.value = value;
            return;
        }
    }

    public String getName()
    {
        return name;
    }

    public List getValue()
    {
        return value;
    }

    public Token.ID getTokenId()
    {
        return Token.ID.Directive;
    }

    private final String name;
    private final List value;
}
