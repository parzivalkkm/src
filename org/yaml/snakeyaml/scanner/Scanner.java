// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scanner.java

package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.tokens.Token;

public interface Scanner
{

    public transient abstract boolean checkToken(org.yaml.snakeyaml.tokens.Token.ID aid[]);

    public abstract Token peekToken();

    public abstract Token getToken();
}
