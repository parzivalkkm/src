// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tokenizer.java

package ch.qos.logback.core.subst;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ScanException;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.subst:
//            Token

public class Tokenizer
{
    static final class TokenizerState extends Enum
    {

        public static TokenizerState[] values()
        {
            return (TokenizerState[])$VALUES.clone();
        }

        public static TokenizerState valueOf(String name)
        {
            return (TokenizerState)Enum.valueOf(ch/qos/logback/core/subst/Tokenizer$TokenizerState, name);
        }

        private static TokenizerState[] $values()
        {
            return (new TokenizerState[] {
                LITERAL_STATE, START_STATE, DEFAULT_VAL_STATE
            });
        }

        public static final TokenizerState LITERAL_STATE = new TokenizerState("LITERAL_STATE", 0);
        public static final TokenizerState START_STATE = new TokenizerState("START_STATE", 1);
        public static final TokenizerState DEFAULT_VAL_STATE = new TokenizerState("DEFAULT_VAL_STATE", 2);
        private static final TokenizerState $VALUES[] = $values();


        private TokenizerState(String s, int i)
        {
            super(s, i);
        }
    }


    public Tokenizer(String pattern)
    {
        state = TokenizerState.LITERAL_STATE;
        pointer = 0;
        this.pattern = pattern;
        patternLength = pattern.length();
    }

    List tokenize()
        throws ScanException
    {
        List tokenList = new ArrayList();
        StringBuilder buf = new StringBuilder();
        static class _cls1
        {

            static final int $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[];

            static 
            {
                $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState = new int[TokenizerState.values().length];
                try
                {
                    $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[TokenizerState.LITERAL_STATE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[TokenizerState.START_STATE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[TokenizerState.DEFAULT_VAL_STATE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        do
            if(pointer < patternLength)
            {
                char c = pattern.charAt(pointer);
                pointer++;
                switch(_cls1..SwitchMap.ch.qos.logback.core.subst.Tokenizer.TokenizerState[state.ordinal()])
                {
                case 1: // '\001'
                    handleLiteralState(c, tokenList, buf);
                    break;

                case 2: // '\002'
                    handleStartState(c, tokenList, buf);
                    break;

                case 3: // '\003'
                    handleDefaultValueState(c, tokenList, buf);
                    break;
                }
            } else
            {
                switch(_cls1..SwitchMap.ch.qos.logback.core.subst.Tokenizer.TokenizerState[state.ordinal()])
                {
                case 1: // '\001'
                    addLiteralToken(tokenList, buf);
                    break;

                case 3: // '\003'
                    buf.append(':');
                    addLiteralToken(tokenList, buf);
                    break;

                case 2: // '\002'
                    buf.append('$');
                    addLiteralToken(tokenList, buf);
                    break;
                }
                return tokenList;
            }
        while(true);
    }

    private void handleDefaultValueState(char c, List tokenList, StringBuilder stringBuilder)
    {
        switch(c)
        {
        case 45: // '-'
            tokenList.add(Token.DEFAULT_SEP_TOKEN);
            state = TokenizerState.LITERAL_STATE;
            break;

        case 36: // '$'
            stringBuilder.append(':');
            addLiteralToken(tokenList, stringBuilder);
            stringBuilder.setLength(0);
            state = TokenizerState.START_STATE;
            break;

        case 123: // '{'
            stringBuilder.append(':');
            addLiteralToken(tokenList, stringBuilder);
            stringBuilder.setLength(0);
            tokenList.add(Token.CURLY_LEFT_TOKEN);
            state = TokenizerState.LITERAL_STATE;
            break;

        default:
            stringBuilder.append(':').append(c);
            state = TokenizerState.LITERAL_STATE;
            break;
        }
    }

    private void handleStartState(char c, List tokenList, StringBuilder stringBuilder)
    {
        if(c == '{')
            tokenList.add(Token.START_TOKEN);
        else
            stringBuilder.append('$').append(c);
        state = TokenizerState.LITERAL_STATE;
    }

    private void handleLiteralState(char c, List tokenList, StringBuilder stringBuilder)
    {
        switch(c)
        {
        case 36: // '$'
            addLiteralToken(tokenList, stringBuilder);
            stringBuilder.setLength(0);
            state = TokenizerState.START_STATE;
            break;

        case 58: // ':'
            addLiteralToken(tokenList, stringBuilder);
            stringBuilder.setLength(0);
            state = TokenizerState.DEFAULT_VAL_STATE;
            break;

        case 123: // '{'
            addLiteralToken(tokenList, stringBuilder);
            tokenList.add(Token.CURLY_LEFT_TOKEN);
            stringBuilder.setLength(0);
            break;

        case 125: // '}'
            addLiteralToken(tokenList, stringBuilder);
            tokenList.add(Token.CURLY_RIGHT_TOKEN);
            stringBuilder.setLength(0);
            break;

        default:
            stringBuilder.append(c);
            break;
        }
    }

    private void addLiteralToken(List tokenList, StringBuilder stringBuilder)
    {
        if(stringBuilder.length() == 0)
        {
            return;
        } else
        {
            tokenList.add(new Token(Token.Type.LITERAL, stringBuilder.toString()));
            return;
        }
    }

    final String pattern;
    final int patternLength;
    TokenizerState state;
    int pointer;
}
