// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOTParserTokenManager.java

package org.graphstream.stream.file.dot;

import java.io.IOException;
import java.io.PrintStream;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.dot:
//            DOTParserConstants

public class DOTParserTokenManager
    implements DOTParserConstants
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
            if((active0 & 0x3ff07e0000L) != 0L)
            {
                jjmatchedKind = 26;
                return 16;
            } else
            {
                return -1;
            }

        case 1: // '\001'
            if((active0 & 0xaa07e0000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 1;
                return 16;
            } else
            {
                return -1;
            }

        case 2: // '\002'
            if((active0 & 0x7e0000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 2;
                return 16;
            } else
            {
                return -1;
            }

        case 3: // '\003'
            if((active0 & 0x300000L) != 0L)
                return 16;
            if((active0 & 0x4e0000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 3;
                return 16;
            } else
            {
                return -1;
            }

        case 4: // '\004'
            if((active0 & 0x20000L) != 0L)
                return 16;
            if((active0 & 0x4c0000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 4;
                return 16;
            } else
            {
                return -1;
            }

        case 5: // '\005'
            if((active0 & 0xc0000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 5;
                return 16;
            }
            return (active0 & 0x400000L) == 0L ? -1 : 16;

        case 6: // '\006'
            if((active0 & 0x40000L) != 0L)
                return 16;
            if((active0 & 0x80000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 6;
                return 16;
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
        case 44: // ','
            return jjStopAtPos(0, 15);

        case 58: // ':'
            return jjStopAtPos(0, 14);

        case 59: // ';'
            return jjStopAtPos(0, 27);

        case 61: // '='
            return jjStopAtPos(0, 16);

        case 91: // '['
            return jjStopAtPos(0, 10);

        case 93: // ']'
            return jjStopAtPos(0, 11);

        case 95: // '_'
            return jjStartNfaWithStates_0(0, 26, 16);

        case 67: // 'C'
        case 99: // 'c'
            return jjStartNfaWithStates_0(0, 26, 16);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa1_0(0x40000L);

        case 69: // 'E'
        case 101: // 'e'
            jjmatchedKind = 26;
            return jjMoveStringLiteralDfa1_0(0x200000L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa1_0(0x20000L);

        case 78: // 'N'
        case 110: // 'n'
            jjmatchedKind = 26;
            return jjMoveStringLiteralDfa1_0(0x820100000L);

        case 83: // 'S'
        case 115: // 's'
            jjmatchedKind = 26;
            return jjMoveStringLiteralDfa1_0(0x280480000L);

        case 87: // 'W'
        case 119: // 'w'
            return jjStartNfaWithStates_0(0, 26, 16);

        case 123: // '{'
            return jjStopAtPos(0, 12);

        case 125: // '}'
            return jjStopAtPos(0, 13);

        case 45: // '-'
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 60: // '<'
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 70: // 'F'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 92: // '\\'
        case 94: // '^'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 102: // 'f'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 120: // 'x'
        case 121: // 'y'
        case 122: // 'z'
        case 124: // '|'
        default:
            return jjMoveNfa_0(0, 0);
        }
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
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 80: // 'P'
        case 81: // 'Q'
        case 83: // 'S'
        case 86: // 'V'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 99: // 'c'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 110: // 'n'
        case 112: // 'p'
        case 113: // 'q'
        case 115: // 's'
        case 118: // 'v'
        default:
            break;

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa2_0(active0, 0x200000L);

        case 69: // 'E'
        case 101: // 'e'
            if((active0 & 0x20000000L) != 0L)
                return jjStartNfaWithStates_0(1, 26, 16);
            if((active0 & 0x80000000L) != 0L)
                return jjStartNfaWithStates_0(1, 26, 16);
            break;

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa2_0(active0, 0x40000L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa2_0(active0, 0x100000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa2_0(active0, 0x20000L);

        case 84: // 'T'
        case 116: // 't'
            return jjMoveStringLiteralDfa2_0(active0, 0x400000L);

        case 85: // 'U'
        case 117: // 'u'
            return jjMoveStringLiteralDfa2_0(active0, 0x80000L);

        case 87: // 'W'
        case 119: // 'w'
            if((active0 & 0x200000000L) != 0L)
                return jjStartNfaWithStates_0(1, 26, 16);
            if((active0 & 0x800000000L) != 0L)
                return jjStartNfaWithStates_0(1, 26, 16);
            break;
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
            return jjMoveStringLiteralDfa3_0(active0, 0x20000L);

        case 66: // 'B'
        case 98: // 'b'
            return jjMoveStringLiteralDfa3_0(active0, 0x80000L);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa3_0(active0, 0x100000L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa3_0(active0, 0x240000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa3_0(active0, 0x400000L);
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
        case 69: // 'E'
        case 101: // 'e'
            if((active0 & 0x100000L) != 0L)
                return jjStartNfaWithStates_0(3, 20, 16);
            if((active0 & 0x200000L) != 0L)
                return jjStartNfaWithStates_0(3, 21, 16);
            break;

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa4_0(active0, 0x80000L);

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa4_0(active0, 0x400000L);

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa4_0(active0, 0x20000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa4_0(active0, 0x40000L);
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
            return jjMoveStringLiteralDfa5_0(active0, 0x40000L);

        case 67: // 'C'
        case 99: // 'c'
            return jjMoveStringLiteralDfa5_0(active0, 0x400000L);

        case 72: // 'H'
        case 104: // 'h'
            if((active0 & 0x20000L) != 0L)
                return jjStartNfaWithStates_0(4, 17, 16);
            break;

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa5_0(active0, 0x80000L);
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
        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa6_0(active0, 0x80000L);

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa6_0(active0, 0x40000L);

        case 84: // 'T'
        case 116: // 't'
            if((active0 & 0x400000L) != 0L)
                return jjStartNfaWithStates_0(5, 22, 16);
            break;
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
            if((active0 & 0x40000L) != 0L)
                return jjStartNfaWithStates_0(6, 18, 16);
            break;

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa7_0(active0, 0x80000L);
        }
        return jjStartNfa_0(5, active0);
    }

    private int jjMoveStringLiteralDfa7_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(5, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(6, active0);
            return 7;
        }
        switch(curChar)
        {
        case 72: // 'H'
        case 104: // 'h'
            if((active0 & 0x80000L) != 0L)
                return jjStartNfaWithStates_0(7, 19, 16);
            break;
        }
        return jjStartNfa_0(6, active0);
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
        jjnewStateCnt = 28;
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
                            if(kind > 24)
                                kind = 24;
                            jjCheckNAddTwoStates(4, 5);
                        } else
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(4);
                        else
                        if(curChar == '/')
                            jjAddStates(0, 1);
                        else
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(13, 14);
                        else
                        if(curChar == '"')
                            jjCheckNAddStates(2, 4);
                        else
                        if(curChar == '#')
                            jjCheckNAddTwoStates(1, 2);
                        if(curChar == '-')
                            jjAddStates(5, 6);
                        break;

                    case 1: // '\001'
                        if((-9217L & l) != 0L)
                            jjCheckNAddTwoStates(1, 2);
                        break;

                    case 2: // '\002'
                        if((9216L & l) != 0L && kind > 6)
                            kind = 6;
                        break;

                    case 3: // '\003'
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(4);
                        break;

                    case 4: // '\004'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 24)
                                kind = 24;
                            jjCheckNAddTwoStates(4, 5);
                        }
                        break;

                    case 5: // '\005'
                        if(curChar == '.')
                            jjCheckNAdd(6);
                        break;

                    case 6: // '\006'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 24)
                                kind = 24;
                            jjCheckNAdd(6);
                        }
                        break;

                    case 7: // '\007'
                    case 9: // '\t'
                        if(curChar == '"')
                            jjCheckNAddStates(2, 4);
                        break;

                    case 8: // '\b'
                        if((0xfffffffbffffffffL & l) != 0L)
                            jjCheckNAddStates(2, 4);
                        break;

                    case 11: // '\013'
                        if(curChar == '"' && kind > 25)
                            kind = 25;
                        break;

                    case 12: // '\f'
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(13, 14);
                        break;

                    case 13: // '\r'
                        if((0xffffff7fffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(13, 14);
                        break;

                    case 14: // '\016'
                        if(curChar == '\'' && kind > 25)
                            kind = 25;
                        break;

                    case 16: // '\020'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 26)
                                kind = 26;
                            jjstateSet[jjnewStateCnt++] = 16;
                        }
                        break;

                    case 17: // '\021'
                        if(curChar == '-')
                            jjAddStates(5, 6);
                        break;

                    case 18: // '\022'
                        if(curChar == '-' && kind > 23)
                            kind = 23;
                        break;

                    case 19: // '\023'
                        if(curChar == '>' && kind > 23)
                            kind = 23;
                        break;

                    case 20: // '\024'
                        if(curChar == '/')
                            jjAddStates(0, 1);
                        break;

                    case 21: // '\025'
                        if(curChar == '*')
                            jjCheckNAddStates(7, 9);
                        break;

                    case 22: // '\026'
                        if((0xfffffbffffffffffL & l) != 0L)
                            jjCheckNAddStates(7, 9);
                        break;

                    case 23: // '\027'
                        if(curChar == '*')
                            jjstateSet[jjnewStateCnt++] = 24;
                        break;

                    case 24: // '\030'
                        if((0xffff7fffffffffffL & l) != 0L)
                            jjCheckNAddStates(7, 9);
                        break;

                    case 25: // '\031'
                        if(curChar == '/' && kind > 5)
                            kind = 5;
                        break;

                    case 26: // '\032'
                        if(curChar == '*')
                            jjstateSet[jjnewStateCnt++] = 25;
                        break;

                    case 27: // '\033'
                        if(curChar == '/')
                            jjCheckNAddTwoStates(1, 2);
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
                    case 16: // '\020'
                        if((0x7fffffe87fffffeL & l) != 0L)
                        {
                            if(kind > 26)
                                kind = 26;
                            jjCheckNAdd(16);
                        }
                        break;

                    case 1: // '\001'
                        jjAddStates(10, 11);
                        break;

                    case 8: // '\b'
                        jjAddStates(2, 4);
                        break;

                    case 10: // '\n'
                        if(curChar == '\\')
                            jjstateSet[jjnewStateCnt++] = 9;
                        break;

                    case 13: // '\r'
                        jjAddStates(12, 13);
                        break;

                    case 22: // '\026'
                    case 24: // '\030'
                        jjCheckNAddStates(7, 9);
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
                    case 0: // '\0'
                    case 16: // '\020'
                        if((jjbitVec0[i2] & l2) != 0L)
                        {
                            if(kind > 26)
                                kind = 26;
                            jjCheckNAdd(16);
                        }
                        break;

                    case 1: // '\001'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(10, 11);
                        break;

                    case 8: // '\b'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(2, 4);
                        break;

                    case 13: // '\r'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(12, 13);
                        break;

                    case 22: // '\026'
                    case 24: // '\030'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjCheckNAddStates(7, 9);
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
            if((i = jjnewStateCnt) == (startsAt = 28 - (jjnewStateCnt = startsAt)))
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

    public DOTParserTokenManager(SimpleCharStream stream)
    {
        debugStream = System.out;
        jjrounds = new int[28];
        jjstateSet = new int[56];
        curLexState = 0;
        defaultLexState = 0;
        input_stream = stream;
    }

    public DOTParserTokenManager(SimpleCharStream stream, int lexState)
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
        for(int i = 28; i-- > 0;)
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

    private void jjCheckNAddStates(int start, int end)
    {
        do
            jjCheckNAdd(jjnextStates[start]);
        while(start++ != end);
    }

    public PrintStream debugStream;
    static final long jjbitVec0[] = {
        0L, 0L, -1L, -1L
    };
    static final int jjnextStates[] = {
        21, 27, 8, 10, 11, 18, 19, 22, 23, 26, 
        1, 2, 13, 14
    };
    public static final String jjstrLiteralImages[] = {
        "", null, null, null, null, null, null, null, null, null, 
        "[", "]", "{", "}", ":", ",", "=", null, null, null, 
        null, null, null, null, null, null, null, ";", null, null, 
        null, null, null, null, null, null, null, "_"
    };
    public static final String lexStateNames[] = {
        "DEFAULT"
    };
    static final long jjtoToken[] = {
        0x3ffffffc01L
    };
    static final long jjtoSkip[] = {
        126L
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
