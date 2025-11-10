// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TokenStream.java

package ch.qos.logback.core.pattern.parser;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.pattern.util.*;
import ch.qos.logback.core.spi.ScanException;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.pattern.parser:
//            Token, OptionTokenizer

class TokenStream
{
    static final class TokenizerState extends Enum
    {

        public static TokenizerState[] values()
        {
            return (TokenizerState[])$VALUES.clone();
        }

        public static TokenizerState valueOf(String name)
        {
            return (TokenizerState)Enum.valueOf(ch/qos/logback/core/pattern/parser/TokenStream$TokenizerState, name);
        }

        private static TokenizerState[] $values()
        {
            return (new TokenizerState[] {
                LITERAL_STATE, FORMAT_MODIFIER_STATE, KEYWORD_STATE, OPTION_STATE, RIGHT_PARENTHESIS_STATE
            });
        }

        public static final TokenizerState LITERAL_STATE = new TokenizerState("LITERAL_STATE", 0);
        public static final TokenizerState FORMAT_MODIFIER_STATE = new TokenizerState("FORMAT_MODIFIER_STATE", 1);
        public static final TokenizerState KEYWORD_STATE = new TokenizerState("KEYWORD_STATE", 2);
        public static final TokenizerState OPTION_STATE = new TokenizerState("OPTION_STATE", 3);
        public static final TokenizerState RIGHT_PARENTHESIS_STATE = new TokenizerState("RIGHT_PARENTHESIS_STATE", 4);
        private static final TokenizerState $VALUES[] = $values();


        private TokenizerState(String s, int i)
        {
            super(s, i);
        }
    }


    TokenStream(String pattern)
    {
        this(pattern, ((IEscapeUtil) (new RegularEscapeUtil())));
    }

    TokenStream(String pattern, IEscapeUtil escapeUtil)
    {
        optionEscapeUtil = new RestrictedEscapeUtil();
        state = TokenizerState.LITERAL_STATE;
        pointer = 0;
        if(pattern == null || pattern.length() == 0)
        {
            throw new IllegalArgumentException("null or empty pattern string not allowed");
        } else
        {
            this.pattern = pattern;
            patternLength = pattern.length();
            this.escapeUtil = escapeUtil;
            return;
        }
    }

    List tokenize()
        throws ScanException
    {
        List tokenList = new ArrayList();
        StringBuffer buf = new StringBuffer();
        static class _cls1
        {

            static final int $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[];

            static 
            {
                $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState = new int[TokenizerState.values().length];
                try
                {
                    $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenizerState.LITERAL_STATE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenizerState.FORMAT_MODIFIER_STATE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenizerState.OPTION_STATE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenizerState.KEYWORD_STATE.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenizerState.RIGHT_PARENTHESIS_STATE.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        do
            if(pointer < patternLength)
            {
                char c = pattern.charAt(pointer);
                pointer++;
                switch(_cls1..SwitchMap.ch.qos.logback.core.pattern.parser.TokenStream.TokenizerState[state.ordinal()])
                {
                case 1: // '\001'
                    handleLiteralState(c, tokenList, buf);
                    break;

                case 2: // '\002'
                    handleFormatModifierState(c, tokenList, buf);
                    break;

                case 3: // '\003'
                    processOption(c, tokenList, buf);
                    break;

                case 4: // '\004'
                    handleKeywordState(c, tokenList, buf);
                    break;

                case 5: // '\005'
                    handleRightParenthesisState(c, tokenList, buf);
                    break;
                }
            } else
            {
                switch(_cls1..SwitchMap.ch.qos.logback.core.pattern.parser.TokenStream.TokenizerState[state.ordinal()])
                {
                case 1: // '\001'
                    addValuedToken(1000, buf, tokenList);
                    break;

                case 4: // '\004'
                    tokenList.add(new Token(1004, buf.toString()));
                    break;

                case 5: // '\005'
                    tokenList.add(Token.RIGHT_PARENTHESIS_TOKEN);
                    break;

                case 2: // '\002'
                case 3: // '\003'
                    throw new ScanException("Unexpected end of pattern string");
                }
                return tokenList;
            }
        while(true);
    }

    private void handleRightParenthesisState(char c, List tokenList, StringBuffer buf)
    {
        tokenList.add(Token.RIGHT_PARENTHESIS_TOKEN);
        switch(c)
        {
        case 123: // '{'
            state = TokenizerState.OPTION_STATE;
            break;

        case 92: // '\\'
            escape("%{}", buf);
            state = TokenizerState.LITERAL_STATE;
            break;

        default:
            buf.append(c);
            state = TokenizerState.LITERAL_STATE;
            break;

        case 41: // ')'
            break;
        }
    }

    private void processOption(char c, List tokenList, StringBuffer buf)
        throws ScanException
    {
        OptionTokenizer ot = new OptionTokenizer(this);
        ot.tokenize(c, tokenList);
    }

    private void handleFormatModifierState(char c, List tokenList, StringBuffer buf)
    {
        if(c == '(')
        {
            addValuedToken(1002, buf, tokenList);
            tokenList.add(Token.BARE_COMPOSITE_KEYWORD_TOKEN);
            state = TokenizerState.LITERAL_STATE;
        } else
        if(Character.isJavaIdentifierStart(c))
        {
            addValuedToken(1002, buf, tokenList);
            state = TokenizerState.KEYWORD_STATE;
            buf.append(c);
        } else
        {
            buf.append(c);
        }
    }

    private void handleLiteralState(char c, List tokenList, StringBuffer buf)
    {
        switch(c)
        {
        case 92: // '\\'
            escape("%()", buf);
            break;

        case 37: // '%'
            addValuedToken(1000, buf, tokenList);
            tokenList.add(Token.PERCENT_TOKEN);
            state = TokenizerState.FORMAT_MODIFIER_STATE;
            break;

        case 41: // ')'
            addValuedToken(1000, buf, tokenList);
            state = TokenizerState.RIGHT_PARENTHESIS_STATE;
            break;

        default:
            buf.append(c);
            break;
        }
    }

    private void handleKeywordState(char c, List tokenList, StringBuffer buf)
    {
        if(Character.isJavaIdentifierPart(c))
            buf.append(c);
        else
        if(c == '{')
        {
            addValuedToken(1004, buf, tokenList);
            state = TokenizerState.OPTION_STATE;
        } else
        if(c == '(')
        {
            addValuedToken(1005, buf, tokenList);
            state = TokenizerState.LITERAL_STATE;
        } else
        if(c == '%')
        {
            addValuedToken(1004, buf, tokenList);
            tokenList.add(Token.PERCENT_TOKEN);
            state = TokenizerState.FORMAT_MODIFIER_STATE;
        } else
        if(c == ')')
        {
            addValuedToken(1004, buf, tokenList);
            state = TokenizerState.RIGHT_PARENTHESIS_STATE;
        } else
        {
            addValuedToken(1004, buf, tokenList);
            if(c == '\\')
            {
                if(pointer < patternLength)
                {
                    char next = pattern.charAt(pointer++);
                    escapeUtil.escape("%()", buf, next, pointer);
                }
            } else
            {
                buf.append(c);
            }
            state = TokenizerState.LITERAL_STATE;
        }
    }

    void escape(String escapeChars, StringBuffer buf)
    {
        if(pointer < patternLength)
        {
            char next = pattern.charAt(pointer++);
            escapeUtil.escape(escapeChars, buf, next, pointer);
        }
    }

    void optionEscape(String escapeChars, StringBuffer buf)
    {
        if(pointer < patternLength)
        {
            char next = pattern.charAt(pointer++);
            optionEscapeUtil.escape(escapeChars, buf, next, pointer);
        }
    }

    private void addValuedToken(int type, StringBuffer buf, List tokenList)
    {
        if(buf.length() > 0)
        {
            tokenList.add(new Token(type, buf.toString()));
            buf.setLength(0);
        }
    }

    final String pattern;
    final int patternLength;
    final IEscapeUtil escapeUtil;
    final IEscapeUtil optionEscapeUtil;
    TokenizerState state;
    int pointer;
}
