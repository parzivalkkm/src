// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lexer.java

package polyglot.lex;

import java.io.IOException;

// Referenced classes of package polyglot.lex:
//            Token

public interface Lexer
{

    public abstract String file();

    public abstract Token nextToken()
        throws IOException;

    public static final int YYEOF = -1;
}
