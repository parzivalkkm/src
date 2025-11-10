// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OptionTokenizer.java

package ch.qos.logback.core.pattern.parser;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.pattern.util.AsIsEscapeUtil;
import ch.qos.logback.core.pattern.util.IEscapeUtil;
import ch.qos.logback.core.spi.ScanException;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.pattern.parser:
//            TokenStream, Token

public class OptionTokenizer
{

    OptionTokenizer(TokenStream tokenStream)
    {
        this(tokenStream, ((IEscapeUtil) (new AsIsEscapeUtil())));
    }

    OptionTokenizer(TokenStream tokenStream, IEscapeUtil escapeUtil)
    {
        state = 0;
        this.tokenStream = tokenStream;
        pattern = tokenStream.pattern;
        patternLength = tokenStream.patternLength;
        this.escapeUtil = escapeUtil;
    }

    void tokenize(char firstChar, List tokenList)
        throws ScanException
    {
        StringBuffer buf = new StringBuffer();
        List optionList = new ArrayList();
        char c = firstChar;
        for(; tokenStream.pointer < patternLength; tokenStream.pointer++)
        {
            switch(state)
            {
            default:
                break;

            case 0: // '\0'
                switch(c)
                {
                case 34: // '"'
                case 39: // '\''
                    state = 2;
                    quoteChar = c;
                    break;

                case 125: // '}'
                    emitOptionToken(tokenList, optionList);
                    return;

                default:
                    buf.append(c);
                    state = 1;
                    break;

                case 9: // '\t'
                case 10: // '\n'
                case 13: // '\r'
                case 32: // ' '
                case 44: // ','
                    break;
                }
                break;

            case 1: // '\001'
                switch(c)
                {
                case 44: // ','
                    optionList.add(buf.toString().trim());
                    buf.setLength(0);
                    state = 0;
                    break;

                case 125: // '}'
                    optionList.add(buf.toString().trim());
                    emitOptionToken(tokenList, optionList);
                    return;

                default:
                    buf.append(c);
                    break;
                }
                break;

            case 2: // '\002'
                if(c == quoteChar)
                {
                    optionList.add(buf.toString());
                    buf.setLength(0);
                    state = 0;
                    break;
                }
                if(c == '\\')
                    escape(String.valueOf(quoteChar), buf);
                else
                    buf.append(c);
                break;
            }
            c = pattern.charAt(tokenStream.pointer);
        }

        if(c == '}')
        {
            if(state == 0)
                emitOptionToken(tokenList, optionList);
            else
            if(state == 1)
            {
                optionList.add(buf.toString().trim());
                emitOptionToken(tokenList, optionList);
            } else
            {
                throw new ScanException("Unexpected end of pattern string in OptionTokenizer");
            }
        } else
        {
            throw new ScanException("Unexpected end of pattern string in OptionTokenizer");
        }
    }

    void emitOptionToken(List tokenList, List optionList)
    {
        tokenList.add(new Token(1006, optionList));
        tokenStream.state = TokenStream.TokenizerState.LITERAL_STATE;
    }

    void escape(String escapeChars, StringBuffer buf)
    {
        if(tokenStream.pointer < patternLength)
        {
            char next = pattern.charAt(tokenStream.pointer++);
            escapeUtil.escape(escapeChars, buf, next, tokenStream.pointer);
        }
    }

    private static final int EXPECTING_STATE = 0;
    private static final int RAW_COLLECTING_STATE = 1;
    private static final int QUOTED_COLLECTING_STATE = 2;
    final IEscapeUtil escapeUtil;
    final TokenStream tokenStream;
    final String pattern;
    final int patternLength;
    char quoteChar;
    int state;
}
