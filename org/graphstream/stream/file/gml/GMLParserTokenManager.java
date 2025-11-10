// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GMLParserTokenManager.java

package org.graphstream.stream.file.gml;

import java.io.IOException;
import java.io.PrintStream;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.gml:
//            GMLParserConstants

public class GMLParserTokenManager
    implements GMLParserConstants
{

    public void setDebugStream(PrintStream ds)
    {
        debugStream = ds;
    }

    private final int jjStopStringLiteralDfa_0(int pos, long active0)
    {
        switch(pos)
        {
        case 0: // '\0'
            if((active0 & 12288L) != 0L)
            {
                jjmatchedKind = 14;
                return 11;
            } else
            {
                return -1;
            }

        case 1: // '\001'
            if((active0 & 12288L) != 0L)
            {
                jjmatchedKind = 14;
                jjmatchedPos = 1;
                return 11;
            } else
            {
                return -1;
            }

        case 2: // '\002'
            if((active0 & 12288L) != 0L)
            {
                jjmatchedKind = 14;
                jjmatchedPos = 2;
                return 11;
            } else
            {
                return -1;
            }

        case 3: // '\003'
            if((active0 & 12288L) != 0L)
            {
                jjmatchedKind = 14;
                jjmatchedPos = 3;
                return 11;
            } else
            {
                return -1;
            }

        case 4: // '\004'
            if((active0 & 4096L) != 0L)
                return 11;
            if((active0 & 8192L) != 0L)
            {
                jjmatchedKind = 14;
                jjmatchedPos = 4;
                return 11;
            } else
            {
                return -1;
            }

        case 5: // '\005'
            if((active0 & 8192L) != 0L)
            {
                jjmatchedKind = 14;
                jjmatchedPos = 5;
                return 11;
            } else
            {
                return -1;
            }
        }
        return -1;
    }

    private final int jjStartNfa_0(int pos, long active0)
    {
        return jjMoveNfa_0(jjStopStringLiteralDfa_0(pos, active0), pos + 1);
    }

    private int jjStopAtPos(int pos, int kind)
    {
        jjmatchedKind = kind;
        jjmatchedPos = pos;
        return pos + 1;
    }

    private int jjMoveStringLiteralDfa0_0()
    {
        switch(curChar)
        {
        case 91: // '['
            return jjStopAtPos(0, 8);

        case 93: // ']'
            return jjStopAtPos(0, 9);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa1_0(8192L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa1_0(4096L);
        }
        return jjMoveNfa_0(0, 0);
    }

    private int jjMoveStringLiteralDfa1_0(long active0)
    {
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(0, active0);
            return 1;
        }
        switch(curChar)
        {
        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa2_0(active0, 8192L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa2_0(active0, 4096L);
        }
        return jjStartNfa_0(0, active0);
    }

    private int jjMoveStringLiteralDfa2_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(0, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(1, active0);
            return 2;
        }
        switch(curChar)
        {
        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa3_0(active0, 4096L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa3_0(active0, 8192L);
        }
        return jjStartNfa_0(1, active0);
    }

    private int jjMoveStringLiteralDfa3_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(1, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(2, active0);
            return 3;
        }
        switch(curChar)
        {
        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa4_0(active0, 4096L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa4_0(active0, 8192L);
        }
        return jjStartNfa_0(2, active0);
    }

    private int jjMoveStringLiteralDfa4_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(2, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(3, active0);
            return 4;
        }
        switch(curChar)
        {
        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa5_0(active0, 8192L);

        case 72: // 'H'
        case 104: // 'h'
            if((active0 & 4096L) != 0L)
                return jjStartNfaWithStates_0(4, 12, 11);
            break;
        }
        return jjStartNfa_0(3, active0);
    }

    private int jjMoveStringLiteralDfa5_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(3, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(4, active0);
            return 5;
        }
        switch(curChar)
        {
        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa6_0(active0, 8192L);
        }
        return jjStartNfa_0(4, active0);
    }

    private int jjMoveStringLiteralDfa6_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(4, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(5, active0);
            return 6;
        }
        switch(curChar)
        {
        case 72: // 'H'
        case 104: // 'h'
            if((active0 & 8192L) != 0L)
                return jjStartNfaWithStates_0(6, 13, 11);
            break;
        }
        return jjStartNfa_0(5, active0);
    }

    private int jjStartNfaWithStates_0(int pos, int kind, int state)
    {
        jjmatchedKind = kind;
        jjmatchedPos = pos;
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            return pos + 1;
        }
        return jjMoveNfa_0(state, pos + 1);
    }

    private int jjMoveNfa_0(int startState, int curPos)
    {
        int startsAt = 0;
        jjnewStateCnt = 15;
        int i = 1;
        jjstateSet[0] = startState;
        int kind = 0x7fffffff;
        do
        {
            if(++jjround == 0x7fffffff)
                ReInitRounds();
            if(curChar < '@')
            {
                long l = 1L << curChar;
                do
                    switch(jjstateSet[--i])
                    {
                    case 0: // '\0'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 10)
                                kind = 10;
                            jjCheckNAddTwoStates(1, 2);
                        } else
                        if((0x280000000000L & l) != 0L)
                        {
                            if(kind > 14)
                                kind = 14;
                            jjCheckNAdd(11);
                        } else
                        if(curChar == '#')
                            jjCheckNAddTwoStates(13, 14);
                        else
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(8, 9);
                        else
                        if(curChar == '"')
                            jjCheckNAddTwoStates(5, 6);
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(1);
                        break;

                    case 1: // '\001'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 10)
                                kind = 10;
                            jjCheckNAddTwoStates(1, 2);
                        }
                        break;

                    case 2: // '\002'
                        if(curChar == '.')
                            jjCheckNAdd(3);
                        break;

                    case 3: // '\003'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 10)
                                kind = 10;
                            jjCheckNAdd(3);
                        }
                        break;

                    case 4: // '\004'
                        if(curChar == '"')
                            jjCheckNAddTwoStates(5, 6);
                        break;

                    case 5: // '\005'
                        if((0xfffffffbffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(5, 6);
                        break;

                    case 6: // '\006'
                        if(curChar == '"' && kind > 11)
                            kind = 11;
                        break;

                    case 7: // '\007'
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(8, 9);
                        break;

                    case 8: // '\b'
                        if((0xffffff7fffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(8, 9);
                        break;

                    case 9: // '\t'
                        if(curChar == '\'' && kind > 11)
                            kind = 11;
                        break;

                    case 10: // '\n'
                        if((0x280000000000L & l) != 0L)
                        {
                            if(kind > 14)
                                kind = 14;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 11: // '\013'
                        if((0x3ff600000000000L & l) != 0L)
                        {
                            if(kind > 14)
                                kind = 14;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 12: // '\f'
                        if(curChar == '#')
                            jjCheckNAddTwoStates(13, 14);
                        break;

                    case 13: // '\r'
                        if((-9217L & l) != 0L)
                            jjCheckNAddTwoStates(13, 14);
                        break;

                    case 14: // '\016'
                        if((9216L & l) != 0L && kind > 15)
                            kind = 15;
                        break;
                    }
                while(i != startsAt);
            } else
            if(curChar < '\200')
            {
                long l = 1L << (curChar & 0x3f);
                do
                    switch(jjstateSet[--i])
                    {
                    case 0: // '\0'
                        if((0x7fffffe07fffffeL & l) != 0L)
                        {
                            if(kind > 14)
                                kind = 14;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 5: // '\005'
                        jjAddStates(0, 1);
                        break;

                    case 8: // '\b'
                        jjAddStates(2, 3);
                        break;

                    case 11: // '\013'
                        if((0x7fffffe87fffffeL & l) != 0L)
                        {
                            if(kind > 14)
                                kind = 14;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 13: // '\r'
                        jjAddStates(4, 5);
                        break;
                    }
                while(i != startsAt);
            } else
            {
                int i2 = (curChar & 0xff) >> 6;
                long l2 = 1L << (curChar & 0x3f);
                do
                    switch(jjstateSet[--i])
                    {
                    case 5: // '\005'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(0, 1);
                        break;

                    case 8: // '\b'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(2, 3);
                        break;

                    case 13: // '\r'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(4, 5);
                        break;
                    }
                while(i != startsAt);
            }
            if(kind != 0x7fffffff)
            {
                jjmatchedKind = kind;
                jjmatchedPos = curPos;
                kind = 0x7fffffff;
            }
            curPos++;
            if((i = jjnewStateCnt) == (startsAt = 15 - (jjnewStateCnt = startsAt)))
                return curPos;
            try
            {
                curChar = input_stream.readChar();
            }
            catch(IOException e)
            {
                return curPos;
            }
        } while(true);
    }

    public GMLParserTokenManager(SimpleCharStream stream)
    {
        debugStream = System.out;
        jjrounds = new int[15];
        jjstateSet = new int[30];
        curLexState = 0;
        defaultLexState = 0;
        input_stream = stream;
    }

    public GMLParserTokenManager(SimpleCharStream stream, int lexState)
    {
        this(stream);
        SwitchTo(lexState);
    }

    public void ReInit(SimpleCharStream stream)
    {
        jjmatchedPos = jjnewStateCnt = 0;
        curLexState = defaultLexState;
        input_stream = stream;
        ReInitRounds();
    }

    private void ReInitRounds()
    {
        jjround = 0x80000001;
        for(int i = 15; i-- > 0;)
            jjrounds[i] = 0x80000000;

    }

    public void ReInit(SimpleCharStream stream, int lexState)
    {
        ReInit(stream);
        SwitchTo(lexState);
    }

    public void SwitchTo(int lexState)
    {
        if(lexState >= 1 || lexState < 0)
        {
            throw new TokenMgrError((new StringBuilder()).append("Error: Ignoring invalid lexical state : ").append(lexState).append(". State unchanged.").toString(), 2);
        } else
        {
            curLexState = lexState;
            return;
        }
    }

    protected Token jjFillToken()
    {
        String im = jjstrLiteralImages[jjmatchedKind];
        String curTokenImage = im != null ? im : input_stream.GetImage();
        int beginLine = input_stream.getBeginLine();
        int beginColumn = input_stream.getBeginColumn();
        int endLine = input_stream.getEndLine();
        int endColumn = input_stream.getEndColumn();
        Token t = Token.newToken(jjmatchedKind, curTokenImage);
        t.beginLine = beginLine;
        t.endLine = endLine;
        t.beginColumn = beginColumn;
        t.endColumn = endColumn;
        return t;
    }

    public Token getNextToken()
    {
        int curPos = 0;
        do
        {
            do
            {
                try
                {
                    curChar = input_stream.BeginToken();
                }
                catch(IOException e)
                {
                    jjmatchedKind = 0;
                    Token matchedToken = jjFillToken();
                    return matchedToken;
                }
                try
                {
                    input_stream.backup(0);
                    for(; curChar <= ' ' && (0x100002600L & 1L << curChar) != 0L; curChar = input_stream.BeginToken());
                    break;
                }
                catch(IOException e1) { }
            } while(true);
            jjmatchedKind = 0x7fffffff;
            jjmatchedPos = 0;
            curPos = jjMoveStringLiteralDfa0_0();
            if(jjmatchedKind != 0x7fffffff)
            {
                if(jjmatchedPos + 1 < curPos)
                    input_stream.backup(curPos - jjmatchedPos - 1);
                if((jjtoToken[jjmatchedKind >> 6] & 1L << (jjmatchedKind & 0x3f)) != 0L)
                {
                    Token matchedToken = jjFillToken();
                    return matchedToken;
                }
            } else
            {
                int error_line = input_stream.getEndLine();
                int error_column = input_stream.getEndColumn();
                String error_after = null;
                boolean EOFSeen = false;
                try
                {
                    input_stream.readChar();
                    input_stream.backup(1);
                }
                catch(IOException e1)
                {
                    EOFSeen = true;
                    error_after = curPos > 1 ? input_stream.GetImage() : "";
                    if(curChar == '\n' || curChar == '\r')
                    {
                        error_line++;
                        error_column = 0;
                    } else
                    {
                        error_column++;
                    }
                }
                if(!EOFSeen)
                {
                    input_stream.backup(1);
                    error_after = curPos > 1 ? input_stream.GetImage() : "";
                }
                throw new TokenMgrError(EOFSeen, curLexState, error_line, error_column, error_after, curChar, 0);
            }
        } while(true);
    }

    private void jjCheckNAdd(int state)
    {
        if(jjrounds[state] != jjround)
        {
            jjstateSet[jjnewStateCnt++] = state;
            jjrounds[state] = jjround;
        }
    }

    private void jjAddStates(int start, int end)
    {
        do
            jjstateSet[jjnewStateCnt++] = jjnextStates[start];
        while(start++ != end);
    }

    private void jjCheckNAddTwoStates(int state1, int state2)
    {
        jjCheckNAdd(state1);
        jjCheckNAdd(state2);
    }

    public PrintStream debugStream;
    static final long jjbitVec0[] = {
        0L, 0L, -1L, -1L
    };
    static final int jjnextStates[] = {
        5, 6, 8, 9, 13, 14
    };
    public static final String jjstrLiteralImages[] = {
        "", null, null, null, null, null, null, null, "[", "]", 
        null, null, null, null, null, null
    };
    public static final String lexStateNames[] = {
        "DEFAULT"
    };
    static final long jjtoToken[] = {
        65281L
    };
    static final long jjtoSkip[] = {
        30L
    };
    protected SimpleCharStream input_stream;
    private final int jjrounds[];
    private final int jjstateSet[];
    protected char curChar;
    int curLexState;
    int defaultLexState;
    int jjnewStateCnt;
    int jjround;
    int jjmatchedPos;
    int jjmatchedKind;

}
