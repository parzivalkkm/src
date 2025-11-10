// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLPParserTokenManager.java

package org.graphstream.stream.file.tlp;

import java.io.IOException;
import java.io.PrintStream;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.tlp:
//            TLPParserConstants

public class TLPParserTokenManager
    implements TLPParserConstants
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
            if((active0 & 0x900000L) != 0L)
                return 35;
            return (active0 & 0x240000L) == 0L ? -1 : 29;

        case 1: // '\001'
            return (active0 & 0x200000L) == 0L ? -1 : 28;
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
        case 40: // '('
            return jjStopAtPos(0, 10);

        case 41: // ')'
            return jjStopAtPos(0, 11);

        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa1_0(0x80000L);

        case 67: // 'C'
        case 99: // 'c'
            return jjMoveStringLiteralDfa1_0(0x240000L);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa1_0(0x900000L);

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa1_0(0x30000L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa1_0(8192L);

        case 78: // 'N'
        case 110: // 'n'
            return jjMoveStringLiteralDfa1_0(49152L);

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa1_0(0x400000L);

        case 84: // 'T'
        case 116: // 't'
            return jjMoveStringLiteralDfa1_0(4096L);

        case 42: // '*'
        case 43: // '+'
        case 44: // ','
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
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 66: // 'B'
        case 70: // 'F'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 79: // 'O'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 98: // 'b'
        case 102: // 'f'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 111: // 'o'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
        default:
            return jjMoveNfa_0(6, 0);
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
        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa2_0(active0, 0x100000L);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa2_0(active0, 0x30000L);

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa2_0(active0, 0x800000L);

        case 76: // 'L'
        case 108: // 'l'
            return jjMoveStringLiteralDfa2_0(active0, 0x41000L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa2_0(active0, 0x20c000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa2_0(active0, 0x402000L);

        case 85: // 'U'
        case 117: // 'u'
            return jjMoveStringLiteralDfa2_0(active0, 0x80000L);

        case 66: // 'B'
        case 67: // 'C'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 80: // 'P'
        case 81: // 'Q'
        case 83: // 'S'
        case 84: // 'T'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 98: // 'b'
        case 99: // 'c'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 109: // 'm'
        case 110: // 'n'
        case 112: // 'p'
        case 113: // 'q'
        case 115: // 's'
        case 116: // 't'
        default:
            return jjStartNfa_0(0, active0);
        }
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
            return jjMoveStringLiteralDfa3_0(active0, 8192L);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa3_0(active0, 49152L);

        case 70: // 'F'
        case 102: // 'f'
            return jjMoveStringLiteralDfa3_0(active0, 0x800000L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa3_0(active0, 0x30000L);

        case 77: // 'M'
        case 109: // 'm'
            return jjMoveStringLiteralDfa3_0(active0, 0x200000L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa3_0(active0, 0x400000L);

        case 84: // 'T'
        case 116: // 't'
            return jjMoveStringLiteralDfa3_0(active0, 0x180000L);

        case 85: // 'U'
        case 117: // 'u'
            return jjMoveStringLiteralDfa3_0(active0, 0x40000L);

        case 80: // 'P'
        case 112: // 'p'
            if((active0 & 4096L) != 0L)
                return jjStopAtPos(2, 12);
            // fall through

        case 66: // 'B'
        case 67: // 'C'
        case 69: // 'E'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 78: // 'N'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 98: // 'b'
        case 99: // 'c'
        case 101: // 'e'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 110: // 'n'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
        default:
            return jjStartNfa_0(1, active0);
        }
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
        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa4_0(active0, 0x800000L);

        case 69: // 'E'
        case 101: // 'e'
            if((active0 & 16384L) != 0L)
            {
                jjmatchedKind = 14;
                jjmatchedPos = 3;
            } else
            if((active0 & 0x10000L) != 0L)
            {
                jjmatchedKind = 16;
                jjmatchedPos = 3;
            } else
            if((active0 & 0x100000L) != 0L)
                return jjStopAtPos(3, 20);
            return jjMoveStringLiteralDfa4_0(active0, 0x28000L);

        case 72: // 'H'
        case 104: // 'h'
            return jjMoveStringLiteralDfa4_0(active0, 0x80000L);

        case 77: // 'M'
        case 109: // 'm'
            return jjMoveStringLiteralDfa4_0(active0, 0x200000L);

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa4_0(active0, 0x402000L);

        case 83: // 'S'
        case 115: // 's'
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
        case 70: // 'F'
        case 71: // 'G'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 86: // 'V'
        case 87: // 'W'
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
        case 100: // 'd'
        case 102: // 'f'
        case 103: // 'g'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 110: // 'n'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        default:
            break;

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa5_0(active0, 0x600000L);

        case 72: // 'H'
        case 104: // 'h'
            if((active0 & 8192L) != 0L)
                return jjStopAtPos(4, 13);
            break;

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa5_0(active0, 0x80000L);

        case 83: // 'S'
        case 115: // 's'
            if((active0 & 32768L) != 0L)
                return jjStopAtPos(4, 15);
            if((active0 & 0x20000L) != 0L)
                return jjStopAtPos(4, 17);
            break;

        case 84: // 'T'
        case 116: // 't'
            return jjMoveStringLiteralDfa5_0(active0, 0x40000L);

        case 85: // 'U'
        case 117: // 'u'
            return jjMoveStringLiteralDfa5_0(active0, 0x800000L);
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
        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa6_0(active0, 0x40000L);

        case 76: // 'L'
        case 108: // 'l'
            return jjMoveStringLiteralDfa6_0(active0, 0x800000L);

        case 78: // 'N'
        case 110: // 'n'
            return jjMoveStringLiteralDfa6_0(active0, 0x200000L);

        case 82: // 'R'
        case 114: // 'r'
            if((active0 & 0x80000L) != 0L)
                return jjStopAtPos(5, 19);
            else
                return jjMoveStringLiteralDfa6_0(active0, 0x400000L);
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
        default:
            break;

        case 82: // 'R'
        case 114: // 'r'
            if((active0 & 0x40000L) != 0L)
                return jjStopAtPos(6, 18);
            break;

        case 84: // 'T'
        case 116: // 't'
            if((active0 & 0x800000L) != 0L)
                return jjStopAtPos(6, 23);
            else
                return jjMoveStringLiteralDfa7_0(active0, 0x600000L);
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
        default:
            break;

        case 83: // 'S'
        case 115: // 's'
            if((active0 & 0x200000L) != 0L)
                return jjStopAtPos(7, 21);
            break;

        case 89: // 'Y'
        case 121: // 'y'
            if((active0 & 0x400000L) != 0L)
                return jjStopAtPos(7, 22);
            break;
        }
        return jjStartNfa_0(6, active0);
    }

    private int jjMoveNfa_0(int startState, int curPos)
    {
        int startsAt = 0;
        jjnewStateCnt = 55;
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
                    case 6: // '\006'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 24)
                                kind = 24;
                            jjCheckNAddStates(0, 2);
                        } else
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(11);
                        else
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(20, 21);
                        else
                        if(curChar == '"')
                            jjCheckNAddStates(3, 5);
                        else
                        if(curChar == ';')
                            jjCheckNAddTwoStates(8, 9);
                        else
                        if(curChar == '/')
                            jjstateSet[jjnewStateCnt++] = 0;
                        break;

                    case 0: // '\0'
                        if(curChar == '*')
                            jjCheckNAddStates(6, 8);
                        break;

                    case 1: // '\001'
                        if((0xfffffbffffffffffL & l) != 0L)
                            jjCheckNAddStates(6, 8);
                        break;

                    case 2: // '\002'
                        if(curChar == '*')
                            jjstateSet[jjnewStateCnt++] = 3;
                        break;

                    case 3: // '\003'
                        if((0xffff7fffffffffffL & l) != 0L)
                            jjCheckNAddStates(6, 8);
                        break;

                    case 4: // '\004'
                        if(curChar == '/' && kind > 5)
                            kind = 5;
                        break;

                    case 5: // '\005'
                        if(curChar == '*')
                            jjstateSet[jjnewStateCnt++] = 4;
                        break;

                    case 7: // '\007'
                        if(curChar == ';')
                            jjCheckNAddTwoStates(8, 9);
                        break;

                    case 8: // '\b'
                        if((-9217L & l) != 0L)
                            jjCheckNAddTwoStates(8, 9);
                        break;

                    case 9: // '\t'
                        if((9216L & l) != 0L && kind > 6)
                            kind = 6;
                        break;

                    case 10: // '\n'
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(11);
                        break;

                    case 11: // '\013'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 25)
                                kind = 25;
                            jjCheckNAddTwoStates(11, 12);
                        }
                        break;

                    case 12: // '\f'
                        if(curChar == '.')
                            jjCheckNAdd(13);
                        break;

                    case 13: // '\r'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 25)
                                kind = 25;
                            jjCheckNAdd(13);
                        }
                        break;

                    case 14: // '\016'
                    case 16: // '\020'
                        if(curChar == '"')
                            jjCheckNAddStates(3, 5);
                        break;

                    case 15: // '\017'
                        if((0xfffffffbffffffffL & l) != 0L)
                            jjCheckNAddStates(3, 5);
                        break;

                    case 18: // '\022'
                        if(curChar == '"' && kind > 26)
                            kind = 26;
                        break;

                    case 19: // '\023'
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(20, 21);
                        break;

                    case 20: // '\024'
                        if((0xffffff7fffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(20, 21);
                        break;

                    case 21: // '\025'
                        if(curChar == '\'' && kind > 26)
                            kind = 26;
                        break;

                    case 53: // '5'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 24)
                                kind = 24;
                            jjCheckNAddStates(0, 2);
                        }
                        break;

                    case 54: // '6'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 24)
                                kind = 24;
                            jjCheckNAdd(54);
                        }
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
                    case 6: // '\006'
                        if((0x8000000080000L & l) != 0L)
                            jjAddStates(9, 10);
                        else
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 43;
                        else
                        if((0x100000001000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 41;
                        else
                        if((0x1000000010L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 35;
                        else
                        if((0x800000008L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 29;
                        else
                        if((0x400000004L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 24;
                        break;

                    case 1: // '\001'
                    case 3: // '\003'
                        jjCheckNAddStates(6, 8);
                        break;

                    case 8: // '\b'
                        jjAddStates(11, 12);
                        break;

                    case 15: // '\017'
                        jjAddStates(3, 5);
                        break;

                    case 17: // '\021'
                        if(curChar == '\\')
                            jjstateSet[jjnewStateCnt++] = 16;
                        break;

                    case 20: // '\024'
                        jjAddStates(13, 14);
                        break;

                    case 22: // '\026'
                        if((0x100000001000L & l) != 0L && kind > 27)
                            kind = 27;
                        break;

                    case 23: // '\027'
                        if((0x800000008000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 22;
                        break;

                    case 24: // '\030'
                        if((0x800000008000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 23;
                        break;

                    case 25: // '\031'
                        if((0x400000004L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 24;
                        break;

                    case 26: // '\032'
                        if((0x4000000040000L & l) != 0L && kind > 27)
                            kind = 27;
                        break;

                    case 27: // '\033'
                        if((0x800000008000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 26;
                        break;

                    case 28: // '\034'
                        if((0x100000001000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 27;
                        break;

                    case 29: // '\035'
                        if((0x800000008000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 28;
                        break;

                    case 30: // '\036'
                        if((0x800000008L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 29;
                        break;

                    case 31: // '\037'
                        if((0x2000000020L & l) != 0L && kind > 27)
                            kind = 27;
                        break;

                    case 32: // ' '
                        if((0x100000001000L & l) != 0L)
                            jjCheckNAdd(31);
                        break;

                    case 33: // '!'
                        if((0x400000004L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 32;
                        break;

                    case 34: // '"'
                        if((0x20000000200000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 33;
                        break;

                    case 35: // '#'
                        if((0x800000008000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 34;
                        break;

                    case 36: // '$'
                        if((0x1000000010L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 35;
                        break;

                    case 37: // '%'
                        if((0x10000000100000L & l) != 0L && kind > 27)
                            kind = 27;
                        break;

                    case 38: // '&'
                        if((0x20000000200000L & l) != 0L)
                            jjCheckNAdd(37);
                        break;

                    case 39: // '\''
                        if((0x800000008000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 38;
                        break;

                    case 40: // '('
                        if((0x200000002000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 39;
                        break;

                    case 41: // ')'
                        if((0x200000002L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 40;
                        break;

                    case 42: // '*'
                        if((0x100000001000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 41;
                        break;

                    case 43: // '+'
                        if((0x400000004000L & l) != 0L)
                            jjCheckNAdd(37);
                        break;

                    case 44: // ','
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 43;
                        break;

                    case 45: // '-'
                        if((0x8000000080000L & l) != 0L)
                            jjAddStates(9, 10);
                        break;

                    case 46: // '.'
                        if((0x400000004000000L & l) != 0L)
                            jjCheckNAdd(31);
                        break;

                    case 47: // '/'
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 46;
                        break;

                    case 48: // '0'
                        if((0x8000000080L & l) != 0L && kind > 27)
                            kind = 27;
                        break;

                    case 49: // '1'
                        if((0x400000004000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 48;
                        break;

                    case 50: // '2'
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 49;
                        break;

                    case 51: // '3'
                        if((0x4000000040000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 50;
                        break;

                    case 52: // '4'
                        if((0x10000000100000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 51;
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
                    case 1: // '\001'
                    case 3: // '\003'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjCheckNAddStates(6, 8);
                        break;

                    case 8: // '\b'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(11, 12);
                        break;

                    case 15: // '\017'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(3, 5);
                        break;

                    case 20: // '\024'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(13, 14);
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
            if((i = jjnewStateCnt) == (startsAt = 55 - (jjnewStateCnt = startsAt)))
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

    public TLPParserTokenManager(SimpleCharStream stream)
    {
        debugStream = System.out;
        jjrounds = new int[55];
        jjstateSet = new int[110];
        curLexState = 0;
        defaultLexState = 0;
        input_stream = stream;
    }

    public TLPParserTokenManager(SimpleCharStream stream, int lexState)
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
        for(int i = 55; i-- > 0;)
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
        54, 11, 12, 15, 17, 18, 1, 2, 5, 47, 
        52, 8, 9, 20, 21
    };
    public static final String jjstrLiteralImages[] = {
        "", null, null, null, null, null, null, null, null, null, 
        "(", ")", null, null, null, null, null, null, null, null, 
        null, null, null, null, null, null, null, null
    };
    public static final String lexStateNames[] = {
        "DEFAULT"
    };
    static final long jjtoToken[] = {
        0xffffc01L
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
