// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleSheetParserTokenManager.java

package org.graphstream.ui.graphicGraph.stylesheet.parser;

import java.io.IOException;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet.parser:
//            StyleSheetParserConstants

public class StyleSheetParserTokenManager
    implements StyleSheetParserConstants
{

    private final int jjStopStringLiteralDfa_0(int pos, long active0, long active1, long active2)
    {
        switch(pos)
        {
        case 0: // '\0'
            if((active0 & 0xffffffffff8c0000L) != 0L || (active1 & -1L) != 0L || (active2 & 16383L) != 0L)
            {
                jjmatchedKind = 142;
                return 63;
            }
            return (active0 & 16384L) == 0L ? -1 : 1;

        case 1: // '\001'
            if((active2 & 512L) != 0L)
                return 63;
            if((active0 & 0x10000000000000L) != 0L || (active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            }
            if((active0 & 0xffefffffff8c0000L) != 0L || (active1 & 0x7fffffffffffffffL) != 0L || (active2 & 15871L) != 0L)
            {
                jjmatchedKind = 142;
                jjmatchedPos = 1;
                return 63;
            } else
            {
                return -1;
            }

        case 2: // '\002'
            if((active0 & 0xffefffffff000000L) != 0L || (active1 & 0x7ffefffcf77fffffL) != 0L || (active2 & 15871L) != 0L)
            {
                if(jjmatchedPos != 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return 63;
            }
            if((active0 & 0x8c0000L) != 0L || (active1 & 0x1000008000000L) != 0L)
                return 63;
            if((active1 & 0x300800000L) != 0L)
            {
                if(jjmatchedPos < 1)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 1;
                }
                return -1;
            }
            if((active0 & 0x10000000000000L) != 0L || (active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 3: // '\003'
            if((active0 & 0x306000006040000L) != 0L || (active1 & 0x2100000830080080L) != 0L || (active2 & 1416L) != 0L)
                return 63;
            if((active1 & 56L) != 0L || (active2 & 16L) != 0L)
            {
                if(jjmatchedPos < 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return -1;
            }
            if((active0 & 0xfce9fffff9000000L) != 0L || (active1 & 0x5efefff4c777ff47L) != 0L || (active2 & 14439L) != 0L)
            {
                if(jjmatchedPos != 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return 63;
            }
            if((active1 & 0x300800000L) != 0L)
            {
                if(jjmatchedPos < 1)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 1;
                }
                return -1;
            }
            if((active0 & 0x10000000000000L) != 0L || (active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 4: // '\004'
            if((active0 & 0xe480000001000000L) != 0L || (active1 & 0x884007085078004L) != 0L || (active2 & 1380L) != 0L)
                return 63;
            if((active1 & 56L) != 0L || (active2 & 16L) != 0L)
            {
                if(jjmatchedPos < 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return -1;
            }
            if((active0 & 0x801ffc070000000L) != 0L || (active1 & 0x40f80002400000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active1 & 0x300800000L) != 0L)
            {
                if(jjmatchedPos < 1)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 1;
                }
                return -1;
            }
            if((active0 & 0x10000000000000L) != 0L || (active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            }
            if((active0 & 0x1068003f88000000L) != 0L || (active1 & 0x563a078440307f43L) != 0L || (active2 & 14339L) != 0L)
            {
                if(jjmatchedPos != 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return 63;
            } else
            {
                return -1;
            }

        case 5: // '\005'
            if((active0 & 0x1068003f80000000L) != 0L || (active1 & 0x461a068000203e02L) != 0L || (active2 & 14339L) != 0L)
            {
                if(jjmatchedPos != 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return 63;
            }
            if((active0 & 0x8000000L) != 0L || (active1 & 0x20010440104141L) != 0L || (active2 & 64L) != 0L)
                return 63;
            if((active1 & 0x1000000000000000L) != 0L)
            {
                if(jjmatchedPos < 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return -1;
            }
            if((active1 & 56L) != 0L || (active2 & 16L) != 0L)
            {
                if(jjmatchedPos < 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return -1;
            }
            if((active0 & 0x801ffc070000000L) != 0L || (active1 & 0x40f80002400000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active1 & 0x300800000L) != 0L)
            {
                if(jjmatchedPos < 1)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 1;
                }
                return -1;
            }
            if((active0 & 0x10000000000000L) != 0L || (active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 6: // '\006'
            if((active0 & 0x8000000000000L) != 0L || (active1 & 0x18008000000000L) != 0L || (active2 & 4096L) != 0L)
                return 63;
            if((active0 & 0x1060000000000000L) != 0L || (active1 & 0x602060000203e00L) != 0L || (active2 & 10243L) != 0L)
            {
                jjmatchedKind = 142;
                jjmatchedPos = 6;
                return 63;
            }
            if((active1 & 0x1000000000000000L) != 0L)
            {
                if(jjmatchedPos < 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return -1;
            }
            if((active1 & 56L) != 0L || (active2 & 16L) != 0L)
            {
                if(jjmatchedPos < 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return -1;
            }
            if((active0 & 0x3f80000000L) != 0L || (active1 & 0x4000000000000002L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            }
            if((active0 & 0x801ffc070000000L) != 0L || (active1 & 0x40f80002400000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active1 & 0x300800000L) != 0L)
            {
                if(jjmatchedPos < 1)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 1;
                }
                return -1;
            }
            if((active0 & 0x10000000000000L) != 0L || (active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 7: // '\007'
            if((active1 & 0x1000000000000000L) != 0L)
            {
                if(jjmatchedPos < 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return -1;
            }
            if((active0 & 0x801ffc070000000L) != 0L || (active1 & 0x40f80002400000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active1 & 0x600020000000000L) != 0L || (active2 & 8192L) != 0L)
                return 63;
            if((active1 & 56L) != 0L || (active2 & 16L) != 0L)
            {
                if(jjmatchedPos < 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return -1;
            }
            if((active1 & 0x200000000L) != 0L)
            {
                if(jjmatchedPos < 1)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 1;
                }
                return -1;
            }
            if((active1 & 0x2000000000000L) != 0L)
            {
                if(jjmatchedPos < 6)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 6;
                }
                return -1;
            }
            if((active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            }
            if((active0 & 0x3f80000000L) != 0L || (active1 & 0x4000000000000002L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            }
            if((active0 & 0x1060000000000000L) != 0L || (active1 & 0x40000203e00L) != 0L || (active2 & 2051L) != 0L)
            {
                if(jjmatchedPos != 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return 63;
            } else
            {
                return -1;
            }

        case 8: // '\b'
            if((active1 & 0x1000000000000000L) != 0L)
            {
                if(jjmatchedPos < 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return -1;
            }
            if((active0 & 0x801ffc070000000L) != 0L || (active1 & 0x40f00002400000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active1 & 0x40000200000L) != 0L)
                return 63;
            if((active1 & 8L) != 0L || (active2 & 16L) != 0L)
            {
                if(jjmatchedPos < 2)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 2;
                }
                return -1;
            }
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x1060000000000000L) != 0L || (active2 & 2049L) != 0L)
            {
                jjmatchedKind = 142;
                jjmatchedPos = 8;
                return 63;
            }
            if((active1 & 0x2000000000000L) != 0L)
            {
                if(jjmatchedPos < 6)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 6;
                }
                return -1;
            }
            if((active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            }
            if((active0 & 0x3f80000000L) != 0L || (active1 & 0x4000000000000002L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 9: // '\t'
            if((active0 & 0x1060000000000000L) != 0L || (active2 & 2048L) != 0L)
                return 63;
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos != 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return 63;
            }
            if((active1 & 0x1000000000000000L) != 0L)
            {
                if(jjmatchedPos < 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return -1;
            }
            if((active1 & 0x2000000000000L) != 0L)
            {
                if(jjmatchedPos < 6)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 6;
                }
                return -1;
            }
            if((active0 & 0x3f80000000L) != 0L || (active1 & 0x4000000000000002L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            }
            if((active0 & 0x801f98060000000L) != 0L || (active1 & 0x40f00000400000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 10: // '\n'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active1 & 0x1000000000000000L) != 0L)
            {
                if(jjmatchedPos < 4)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 4;
                }
                return -1;
            }
            if((active1 & 0x2000000000000L) != 0L)
            {
                if(jjmatchedPos < 6)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 6;
                }
                return -1;
            }
            if((active0 & 0x801f80000000000L) != 0L || (active1 & 0xf00000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active0 & 0x3f80000000L) != 0L || (active1 & 0x4000000000000002L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            }
            if((active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 11: // '\013'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x801780000000000L) != 0L || (active1 & 0xd00000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active0 & 0x3b00000000L) != 0L || (active1 & 2L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            }
            if((active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 12: // '\f'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x800780000000000L) != 0L || (active1 & 0x900000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            }
            if((active0 & 0x2000000000L) != 0L)
            {
                if(jjmatchedPos < 5)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 5;
                }
                return -1;
            }
            if((active1 & 0x8000000000000000L) != 0L)
            {
                if(jjmatchedPos == 0)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 0;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 13: // '\r'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x800780000000000L) != 0L || (active1 & 0x900000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 14: // '\016'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 15872L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x780000000000L) != 0L || (active1 & 0x100000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 15: // '\017'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 11776L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x680000000000L) != 0L || (active1 & 0x100000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 16: // '\020'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 11776L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x680000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 17: // '\021'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 3584L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x680000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 18: // '\022'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active1 & 2048L) != 0L || (active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active0 & 0x680000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 19: // '\023'
            if((active2 & 2L) != 0L)
            {
                if(jjmatchedPos < 7)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 7;
                }
                return -1;
            }
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active0 & 0x680000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }

        case 20: // '\024'
            if((active2 & 1L) != 0L)
            {
                if(jjmatchedPos < 9)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 9;
                }
                return -1;
            }
            if((active0 & 0x400000000000L) != 0L)
            {
                if(jjmatchedPos < 3)
                {
                    jjmatchedKind = 142;
                    jjmatchedPos = 3;
                }
                return -1;
            } else
            {
                return -1;
            }
        }
        return -1;
    }

    private final int jjStartNfa_0(int pos, long active0, long active1, long active2)
    {
        return jjMoveNfa_0(jjStopStringLiteralDfa_0(pos, active0, active1, active2), pos + 1);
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
        case 35: // '#'
            return jjStartNfaWithStates_0(0, 14, 1);

        case 40: // '('
            return jjStopAtPos(0, 12);

        case 41: // ')'
            return jjStopAtPos(0, 13);

        case 44: // ','
            return jjStopAtPos(0, 17);

        case 46: // '.'
            return jjStopAtPos(0, 9);

        case 58: // ':'
            return jjStopAtPos(0, 15);

        case 59: // ';'
            return jjStopAtPos(0, 16);

        case 76: // 'L'
            return jjMoveStringLiteralDfa1_0(0L, 0x8000000000000000L, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa1_0(0xe000000000000000L, 0x800004380800000L, 4L);

        case 98: // 'b'
            return jjMoveStringLiteralDfa1_0(0L, 0x2021000030000000L, 0L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa1_0(0L, 0x1004010400000002L, 4096L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa1_0(0L, 0x80000000001f8L, 0L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa1_0(0x2000000L, 0L, 0L);

        case 102: // 'f'
            return jjMoveStringLiteralDfa1_0(0x70000000L, 0x40008000000L, 136L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa1_0(0x1000000L, 15872L, 0L);

        case 104: // 'h'
            return jjMoveStringLiteralDfa1_0(0L, 16384L, 1L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa1_0(0x6000000000000L, 0x40078000L, 96L);

        case 106: // 'j'
            return jjMoveStringLiteralDfa1_0(0x1000000000000000L, 0x8000000000L, 0L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa1_0(0L, 0x100000800000000L, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa1_0(0x4000000L, 0x180000L, 1280L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa1_0(0L, 0x2000000L, 0L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa1_0(0x8000000000000L, 0x690000000000004L, 2064L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa1_0(0xc0000L, 0x2001000000000L, 0L);

        case 115: // 's'
            return jjMoveStringLiteralDfa1_0(0x780003f88000000L, 0x4000000000000001L, 8192L);

        case 116: // 't'
            return jjMoveStringLiteralDfa1_0(0x801ffc000000000L, 0x40fa0000200000L, 512L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa1_0(0x800000L, 0x2001000000L, 0L);

        case 118: // 'v'
            return jjMoveStringLiteralDfa1_0(0x60000000000000L, 0L, 2L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa1_0(0x10000000000000L, 0x4400000L, 0L);

        case 123: // '{'
            return jjStopAtPos(0, 10);

        case 125: // '}'
            return jjStopAtPos(0, 11);

        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 42: // '*'
        case 43: // '+'
        case 45: // '-'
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
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 107: // 'k'
        case 109: // 'm'
        case 113: // 'q'
        case 119: // 'w'
        case 120: // 'x'
        case 121: // 'y'
        case 124: // '|'
        default:
            return jjMoveNfa_0(0, 0);
        }
    }

    private int jjMoveStringLiteralDfa1_0(long active0, long active1, long active2)
    {
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(0, active0, active1, active2);
            return 1;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa2_0(active0, 0x10000000000000L, active1, 0x8000000000000000L, active2, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa2_0(active0, 0x8000000000000L, active1, 0x80000000000042L, active2, 0L);

        case 98: // 'b'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x4000000000L, active2, 0L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa2_0(active0, 0x1006000000000000L, active1, 0L, active2, 0L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa2_0(active0, 0x2000000L, active1, 0L, active2, 0L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa2_0(active0, 0x801ffc000000000L, active1, 0x40f80c00000000L, active2, 8194L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa2_0(active0, 0xc0000L, active1, 0L, active2, 0L);

        case 104: // 'h'
            return jjMoveStringLiteralDfa2_0(active0, 0x480003c00000000L, active1, 0L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa2_0(active0, 0x360000070000000L, active1, 0x108011008004000L, active2, 16L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x2000000080000004L, active2, 4104L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x78000L, active2, 96L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x800002001000000L, active2, 0L);

        case 111: // 'o'
            if((active2 & 512L) != 0L)
                return jjStartNfaWithStates_0(1, 137, 63);
            else
                return jjMoveStringLiteralDfa2_0(active0, 0x4000000L, active1, 0x613000034580180L, active2, 1281L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa2_0(active0, 0x8000000L, active1, 1L, active2, 0L);

        case 113: // 'q'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x4000000000000000L, active2, 0L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa2_0(active0, 0xe000000001800000L, active1, 0x4060000203e00L, active2, 2180L);

        case 116: // 't'
            return jjMoveStringLiteralDfa2_0(active0, 0x380000000L, active1, 0x340800000L, active2, 0L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x1020008000000000L, active2, 0L);

        case 118: // 'v'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 0x2000000L, active2, 0L);

        case 121: // 'y'
            return jjMoveStringLiteralDfa2_0(active0, 0L, active1, 56L, active2, 0L);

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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 102: // 'f'
        case 106: // 'j'
        case 107: // 'k'
        case 115: // 's'
        case 119: // 'w'
        case 120: // 'x'
        default:
            return jjStartNfa_0(0, active0, active1, active2);
        }
    }

    private int jjMoveStringLiteralDfa2_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(0, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(1, active0, active1, active2);
            return 2;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa3_0(active0, 0L, active1, 0x300800000L, active2, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa3_0(active0, 0x480003c01000000L, active1, 0x800004007be04L, active2, 96L);

        case 98: // 'b'
            if((active0 & 0x80000L) != 0L)
            {
                jjmatchedKind = 19;
                jjmatchedPos = 2;
            }
            return jjMoveStringLiteralDfa3_0(active0, 0x40000L, active1, 0x1000000000000000L, active2, 0L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa3_0(active0, 0x8000004000000L, active1, 0x2001004000L, active2, 1280L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa3_0(active0, 0L, active1, 0x40002000000L, active2, 16L);

        case 102: // 'f'
            return jjMoveStringLiteralDfa3_0(active0, 0L, active1, 0x800000000L, active2, 0L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa3_0(active0, 0x2000000L, active1, 0x800001000000000L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa3_0(active0, 0x10000000000000L, active1, 0x20000000000L, active2, 4096L);

        case 108: // 'l'
            if((active0 & 0x800000L) != 0L)
                return jjStartNfaWithStates_0(2, 23, 63);
            else
                return jjMoveStringLiteralDfa3_0(active0, 0x70000000L, active1, 0x610000030000000L, active2, 8192L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa3_0(active0, 0L, active1, 0x18000040008003aL, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa3_0(active0, 0x1006000000000000L, active1, 0x2004004084400000L, active2, 2184L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa3_0(active0, 0xe000000388000000L, active1, 0x10000100001L, active2, 7L);

        case 115: // 's'
            return jjMoveStringLiteralDfa3_0(active0, 0x60000000000000L, active1, 0x8000008000000040L, active2, 0L);

        case 116: // 't'
            if((active1 & 0x8000000L) != 0L)
                return jjStartNfaWithStates_0(2, 91, 63);
            else
                return jjMoveStringLiteralDfa3_0(active0, 0L, active1, 0x20000000000080L, active2, 0L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa3_0(active0, 0L, active1, 0x4002000000200100L, active2, 0L);

        case 120: // 'x'
            if((active1 & 0x1000000000000L) != 0L)
                return jjStartNfaWithStates_0(2, 112, 63);
            else
                return jjMoveStringLiteralDfa3_0(active0, 0x801ffc000000000L, active1, 0x40f80000000000L, active2, 0L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa3_0(active0, 0x300000000000000L, active1, 0L, active2, 0L);
        }
        return jjStartNfa_0(1, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa3_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(1, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(2, active0, active1, active2);
            return 3;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 56L, active2, 16L);

        case 97: // 'a'
            if((active0 & 0x40000L) != 0L)
                return jjStartNfaWithStates_0(3, 18, 63);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x4000020000000000L, active2, 0L);

        case 98: // 'b'
            if((active1 & 0x2000000000000000L) != 0L)
                return jjStartNfaWithStates_0(3, 125, 63);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 256L, active2, 0L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x10000000000L, active2, 4096L);

        case 100: // 'd'
            if((active1 & 0x10000000L) != 0L)
            {
                jjmatchedKind = 92;
                jjmatchedPos = 3;
            }
            return jjMoveStringLiteralDfa4_0(active0, 0x8003c00000000L, active1, 0x20007e00L, active2, 0L);

        case 101: // 'e'
            if((active0 & 0x2000000L) != 0L)
                return jjStartNfaWithStates_0(3, 25, 63);
            if((active0 & 0x4000000L) != 0L)
            {
                jjmatchedKind = 26;
                jjmatchedPos = 3;
            } else
            if((active0 & 0x100000000000000L) != 0L)
            {
                jjmatchedKind = 56;
                jjmatchedPos = 3;
            } else
            {
                if((active1 & 0x80000L) != 0L)
                    return jjStartNfaWithStates_0(3, 83, 63);
                if((active1 & 0x100000000000000L) != 0L)
                    return jjStartNfaWithStates_0(3, 120, 63);
            }
            return jjMoveStringLiteralDfa4_0(active0, 0x200000000000000L, active1, 0x80042001000000L, active2, 9472L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x78000L, active2, 96L);

        case 104: // 'h'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x1000000040L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa4_0(active0, 0x60000008000000L, active1, 0x1000000000000005L, active2, 1L);

        case 106: // 'j'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0L, active2, 2048L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa4_0(active0, 0x70000000L, active1, 0x800000140000000L, active2, 0L);

        case 109: // 'm'
            if((active2 & 128L) != 0L)
                return jjStartNfaWithStates_0(3, 135, 63);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0x1000000000000000L, active1, 0x8000004500000L, active2, 0L);

        case 110: // 'n'
            if((active0 & 0x4000000000000L) != 0L)
            {
                jjmatchedKind = 50;
                jjmatchedPos = 3;
            }
            return jjMoveStringLiteralDfa4_0(active0, 0x12000000000000L, active1, 0x2000080200000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa4_0(active0, 0xe000000380000000L, active1, 0L, active2, 4L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa4_0(active0, 0x480000001000000L, active1, 0L, active2, 0L);

        case 113: // 'q'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x8000000000000000L, active2, 0L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x202000000L, active2, 0L);

        case 115: // 's'
            if((active1 & 128L) != 0L)
                return jjStartNfaWithStates_0(3, 71, 63);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x4000000000000L, active2, 0L);

        case 116: // 't'
            if((active1 & 0x800000000L) != 0L)
                return jjStartNfaWithStates_0(3, 99, 63);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0x801ffc000000000L, active1, 0x60f88400000000L, active2, 2L);

        case 118: // 'v'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x4000000002L, active2, 0L);

        case 121: // 'y'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x610000000000000L, active2, 0L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa4_0(active0, 0L, active1, 0x800000L, active2, 0L);

        case 119: // 'w'
            if((active2 & 8L) != 0L)
                return jjStartNfaWithStates_0(3, 131, 63);
            // fall through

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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 102: // 'f'
        case 107: // 'k'
        case 117: // 'u'
        case 120: // 'x'
        default:
            return jjStartNfa_0(2, active0, active1, active2);
        }
    }

    private int jjMoveStringLiteralDfa4_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(2, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(3, active0, active1, active2);
            return 4;
        }
        switch(curChar)
        {
        case 46: // '.'
        case 47: // '/'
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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 102: // 'f'
        case 106: // 'j'
        case 109: // 'm'
        case 113: // 'q'
        case 118: // 'v'
        case 120: // 'x'
        case 121: // 'y'
        default:
            break;

        case 45: // '-'
            return jjMoveStringLiteralDfa5_0(active0, 0xa03ffc070000000L, active1, 0x40f80022400000L, active2, 0L);

        case 48: // '0'
            if((active2 & 256L) != 0L)
                return jjStartNfaWithStates_0(4, 136, 63);
            break;

        case 49: // '1'
            if((active2 & 1024L) != 0L)
                return jjStartNfaWithStates_0(4, 138, 63);
            break;

        case 97: // 'a'
            return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x100002L, active2, 0L);

        case 98: // 'b'
            return jjMoveStringLiteralDfa5_0(active0, 0x60000000000000L, active1, 0L, active2, 0L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x1000000000200000L, active2, 8208L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa5_0(active0, 0x10000000000000L, active1, 0x2000000000000L, active2, 0L);

        case 101: // 'e'
            if((active0 & 0x80000000000000L) != 0L)
            {
                jjmatchedKind = 55;
                jjmatchedPos = 4;
            } else
            {
                if((active1 & 0x4000000000L) != 0L)
                    return jjStartNfaWithStates_0(4, 102, 63);
                if((active1 & 0x800000000000000L) != 0L)
                    return jjStartNfaWithStates_0(4, 123, 63);
                if((active2 & 32L) != 0L)
                {
                    jjmatchedKind = 133;
                    jjmatchedPos = 4;
                }
            }
            return jjMoveStringLiteralDfa5_0(active0, 0x400000000000000L, active1, 0x50007c040L, active2, 2112L);

        case 103: // 'g'
            if((active1 & 0x80000000L) != 0L)
                return jjStartNfaWithStates_0(4, 95, 63);
            else
                return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x10000000000000L, active2, 0L);

        case 104: // 'h'
            if((active0 & 0x1000000L) != 0L)
                return jjStartNfaWithStates_0(4, 24, 63);
            break;

        case 105: // 'i'
            return jjMoveStringLiteralDfa5_0(active0, 0x8000000000000L, active1, 0x8240003e20L, active2, 2L);

        case 107: // 'k'
            return jjMoveStringLiteralDfa5_0(active0, 0x380000000L, active1, 0L, active2, 4096L);

        case 108: // 'l'
            if((active1 & 0x80000000000000L) != 0L)
                return jjStartNfaWithStates_0(4, 119, 63);
            else
                return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x600010000000100L, active2, 0L);

        case 110: // 'n'
            if((active1 & 4L) != 0L)
                return jjStartNfaWithStates_0(4, 66, 63);
            else
                return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x20000000000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa5_0(active0, 0x3c00000000L, active1, 0x28000000800000L, active2, 0L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa5_0(active0, 0x1000000000000000L, active1, 0x40000000008L, active2, 0L);

        case 114: // 'r'
            if((active1 & 0x2000000000L) != 0L)
            {
                jjmatchedKind = 101;
                jjmatchedPos = 4;
            }
            return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x4000000001000000L, active2, 0L);

        case 115: // 's'
            if((active1 & 0x4000000L) != 0L)
                return jjStartNfaWithStates_0(4, 90, 63);
            if((active1 & 0x4000000000000L) != 0L)
                return jjStartNfaWithStates_0(4, 114, 63);
            else
                return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 16L, active2, 0L);

        case 116: // 't'
            if((active1 & 0x1000000000L) != 0L)
                return jjStartNfaWithStates_0(4, 100, 63);
            else
                return jjMoveStringLiteralDfa5_0(active0, 0x8000000L, active1, 1L, active2, 0L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0x8000000000000000L, active2, 0L);

        case 119: // 'w'
            if((active2 & 4L) != 0L)
            {
                jjmatchedKind = 130;
                jjmatchedPos = 4;
            }
            return jjMoveStringLiteralDfa5_0(active0, 0xe000000000000000L, active1, 0L, active2, 0L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa5_0(active0, 0L, active1, 0L, active2, 1L);
        }
        return jjStartNfa_0(3, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa5_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(3, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(4, active0, active1, active2);
            return 5;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa6_0(active0, 0xe400000000000000L, active1, 0x1000000001078000L, active2, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa6_0(active0, 0x800000000000000L, active1, 0x8000000000200000L, active2, 0L);

        case 98: // 'b'
            return jjMoveStringLiteralDfa6_0(active0, 0x600000000000L, active1, 0x80000000000L, active2, 0L);

        case 99: // 'c'
            if((active1 & 0x40000000L) != 0L)
                return jjStartNfaWithStates_0(5, 94, 63);
            else
                return jjMoveStringLiteralDfa6_0(active0, 0x8020000000L, active1, 0x200000000020L, active2, 2050L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0x400000000000L, active2, 0L);

        case 101: // 'e'
            if((active0 & 0x8000000L) != 0L)
            {
                jjmatchedKind = 27;
                jjmatchedPos = 5;
            } else
            {
                if((active1 & 256L) != 0L)
                    return jjStartNfaWithStates_0(5, 72, 63);
                if((active1 & 0x10000000000L) != 0L)
                    return jjStartNfaWithStates_0(5, 104, 63);
            }
            return jjMoveStringLiteralDfa6_0(active0, 0x10000380000000L, active1, 0x4002000000003e01L, active2, 4096L);

        case 102: // 'f'
            return jjMoveStringLiteralDfa6_0(active0, 0x20000000000L, active1, 0x40008100000000L, active2, 0L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0x20200000000L, active2, 0L);

        case 104: // 'h'
            return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0L, active2, 16L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa6_0(active0, 0x60000040000000L, active1, 0x600000020000010L, active2, 0L);

        case 108: // 'l'
            if((active1 & 0x100000L) != 0L)
                return jjStartNfaWithStates_0(5, 84, 63);
            else
                return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0x40000000008L, active2, 0L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa6_0(active0, 0x202004010000000L, active1, 0L, active2, 0L);

        case 110: // 'n'
            if((active1 & 16384L) != 0L)
                return jjStartNfaWithStates_0(5, 78, 63);
            if((active1 & 0x20000000000000L) != 0L)
                return jjStartNfaWithStates_0(5, 117, 63);
            else
                return jjMoveStringLiteralDfa6_0(active0, 0x8000000000000L, active1, 0x8000000000000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa6_0(active0, 0x1000800000000000L, active1, 0x10000000800000L, active2, 1L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa6_0(active0, 0x1000000000000L, active1, 0x800000000000L, active2, 0L);

        case 114: // 'r'
            if((active1 & 0x400000000L) != 0L)
                return jjStartNfaWithStates_0(5, 98, 63);
            else
                return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0x100000400000L, active2, 0L);

        case 115: // 's'
            if((active1 & 64L) != 0L)
                return jjStartNfaWithStates_0(5, 70, 63);
            if((active2 & 64L) != 0L)
                return jjStartNfaWithStates_0(5, 134, 63);
            else
                return jjMoveStringLiteralDfa6_0(active0, 0x50000000000L, active1, 2L, active2, 0L);

        case 116: // 't'
            return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0L, active2, 8192L);

        case 118: // 'v'
            return jjMoveStringLiteralDfa6_0(active0, 0x180000000000L, active1, 0L, active2, 0L);

        case 119: // 'w'
            return jjMoveStringLiteralDfa6_0(active0, 0x3c00000000L, active1, 0L, active2, 0L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa6_0(active0, 0L, active1, 0x2000000L, active2, 0L);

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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 106: // 'j'
        case 107: // 'k'
        case 113: // 'q'
        case 117: // 'u'
        case 120: // 'x'
        case 121: // 'y'
        default:
            return jjStartNfa_0(4, active0, active1, active2);
        }
    }

    private int jjMoveStringLiteralDfa6_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(4, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(5, active0, active1, active2);
            return 6;
        }
        switch(curChar)
        {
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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 106: // 'j'
        case 107: // 'k'
        case 113: // 'q'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        default:
            break;

        case 45: // '-'
            return jjMoveStringLiteralDfa7_0(active0, 0x3f80000000L, active1, 0x4000000000000003L, active2, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa7_0(active0, 0x1600000000000L, active1, 0x840000400008L, active2, 18L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa7_0(active0, 0L, active1, 0x1000000000000000L, active2, 0L);

        case 100: // 'd'
            if((active1 & 0x8000000000000L) != 0L)
                return jjStartNfaWithStates_0(6, 115, 63);
            if((active2 & 4096L) != 0L)
                return jjStartNfaWithStates_0(6, 140, 63);
            else
                return jjMoveStringLiteralDfa7_0(active0, 0L, active1, 0x2000000000000L, active2, 0L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa7_0(active0, 0L, active1, 0L, active2, 8192L);

        case 102: // 'f'
            return jjMoveStringLiteralDfa7_0(active0, 0x800000000000L, active1, 0L, active2, 0L);

        case 103: // 'g'
            if((active0 & 0x8000000000000L) != 0L)
                return jjStartNfaWithStates_0(6, 51, 63);
            break;

        case 104: // 'h'
            return jjMoveStringLiteralDfa7_0(active0, 0L, active1, 0x200000000L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa7_0(active0, 0x20001c0000000000L, active1, 0x40600000000000L, active2, 0L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa7_0(active0, 0x860000000000000L, active1, 0x20000000000L, active2, 0L);

        case 109: // 'm'
            if((active1 & 0x800000L) != 0L)
                return jjStopAtPos(6, 87);
            else
                return jjMoveStringLiteralDfa7_0(active0, 0x40000000L, active1, 0L, active2, 0L);

        case 110: // 'n'
            if((active1 & 0x10000000000000L) != 0L)
                return jjStartNfaWithStates_0(6, 116, 63);
            else
                return jjMoveStringLiteralDfa7_0(active0, 0x1000000000000000L, active1, 0x600000000003e00L, active2, 1L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa7_0(active0, 0x20202c030000000L, active1, 0x180002000020L, active2, 0L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa7_0(active0, 0x400000000000000L, active1, 0L, active2, 0L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa7_0(active0, 0L, active1, 0x8000000000000000L, active2, 0L);

        case 115: // 's'
            return jjMoveStringLiteralDfa7_0(active0, 0xc000000000000000L, active1, 0x70000L, active2, 0L);

        case 116: // 't'
            if((active1 & 0x100000000L) != 0L)
                return jjStopAtPos(6, 96);
            else
                return jjMoveStringLiteralDfa7_0(active0, 0x10000000000L, active1, 0x20208000L, active2, 2048L);

        case 120: // 'x'
            if((active0 & 0x10000000000000L) != 0L)
                return jjStopAtPos(6, 52);
            break;

        case 121: // 'y'
            if((active1 & 0x8000000000L) != 0L)
                return jjStartNfaWithStates_0(6, 103, 63);
            break;

        case 122: // 'z'
            return jjMoveStringLiteralDfa7_0(active0, 0L, active1, 0x1000010L, active2, 0L);
        }
        return jjStartNfa_0(5, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa7_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(5, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(6, active0, active1, active2);
            return 7;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa8_0(active0, 0L, active1, 0x2000000000000L, active2, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa8_0(active0, 0x40000000L, active1, 0x400020000000L, active2, 0L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa8_0(active0, 0x600900000000L, active1, 0x70002L, active2, 0L);

        case 100: // 'd'
            if((active2 & 8192L) != 0L)
                return jjStartNfaWithStates_0(7, 141, 63);
            else
                return jjMoveStringLiteralDfa8_0(active0, 0x203004010000000L, active1, 0L, active2, 0L);

        case 101: // 'e'
            if((active1 & 16L) != 0L)
                return jjStopAtPos(7, 68);
            if((active1 & 0x20000000000L) != 0L)
                return jjStartNfaWithStates_0(7, 105, 63);
            if((active1 & 0x200000000000000L) != 0L)
            {
                jjmatchedKind = 121;
                jjmatchedPos = 7;
            }
            return jjMoveStringLiteralDfa8_0(active0, 0x1000000000000000L, active1, 0x8440000000200000L, active2, 0L);

        case 102: // 'f'
            return jjMoveStringLiteralDfa8_0(active0, 0x800000000000L, active1, 0L, active2, 0L);

        case 104: // 'h'
            return jjMoveStringLiteralDfa8_0(active0, 0x8000000000000000L, active1, 0L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa8_0(active0, 0x4860000000000000L, active1, 32776L, active2, 2048L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa8_0(active0, 0x8020000000L, active1, 0x4000000000000000L, active2, 2L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa8_0(active0, 0x2000000480000000L, active1, 0L, active2, 0L);

        case 110: // 'n'
            if((active1 & 32L) != 0L)
                return jjStopAtPos(7, 69);
            else
                return jjMoveStringLiteralDfa8_0(active0, 0x20000000000L, active1, 0x40000400000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa8_0(active0, 0x400002000000000L, active1, 0x3000001L, active2, 0L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa8_0(active0, 0L, active1, 0xa00000000000L, active2, 16L);

        case 115: // 's'
            return jjMoveStringLiteralDfa8_0(active0, 0x180000000000L, active1, 0L, active2, 0L);

        case 116: // 't'
            if((active1 & 0x200000000L) != 0L)
                return jjStopAtPos(7, 97);
            else
                return jjMoveStringLiteralDfa8_0(active0, 0L, active1, 15872L, active2, 1L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa8_0(active0, 0L, active1, 0x1000100000000000L, active2, 0L);

        case 119: // 'w'
            return jjMoveStringLiteralDfa8_0(active0, 0x1200000000L, active1, 0L, active2, 0L);

        case 121: // 'y'
            return jjMoveStringLiteralDfa8_0(active0, 0x10000000000L, active1, 0L, active2, 0L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa8_0(active0, 0x40000000000L, active1, 0L, active2, 0L);

        case 120: // 'x'
            if((active1 & 0x80000000000L) != 0L)
                return jjStopAtPos(7, 107);
            // fall through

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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 103: // 'g'
        case 106: // 'j'
        case 107: // 'k'
        case 112: // 'p'
        case 113: // 'q'
        case 118: // 'v'
        default:
            return jjStartNfa_0(6, active0, active1, active2);
        }
    }

    private int jjMoveStringLiteralDfa8_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(6, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(7, active0, active1, active2);
            return 8;
        }
        switch(curChar)
        {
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
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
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
        case 104: // 'h'
        case 106: // 'j'
        case 112: // 'p'
        case 113: // 'q'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 120: // 'x'
        case 121: // 'y'
        default:
            break;

        case 45: // '-'
            return jjMoveStringLiteralDfa9_0(active0, 0L, active1, 0x8400000000003e00L, active2, 2L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa9_0(active0, 0xa000000000000000L, active1, 0x800000070000L, active2, 1L);

        case 98: // 'b'
            return jjMoveStringLiteralDfa9_0(active0, 0L, active1, 0x2000000000000L, active2, 0L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa9_0(active0, 0L, active1, 0x200000000000L, active2, 0L);

        case 100: // 'd'
            if((active1 & 0x200000L) != 0L)
                return jjStartNfaWithStates_0(8, 85, 63);
            else
                return jjMoveStringLiteralDfa9_0(active0, 0x1000000000000L, active1, 0L, active2, 0L);

        case 101: // 'e'
            if((active0 & 0x10000000L) != 0L)
                return jjStopAtPos(8, 28);
            if((active0 & 0x4000000000L) != 0L)
                return jjStopAtPos(8, 38);
            if((active0 & 0x40000000000L) != 0L)
                return jjStopAtPos(8, 42);
            if((active0 & 0x2000000000000L) != 0L)
                return jjStopAtPos(8, 49);
            if((active0 & 0x200000000000000L) != 0L)
                return jjStopAtPos(8, 57);
            if((active1 & 0x40000000000L) != 0L)
                return jjStartNfaWithStates_0(8, 106, 63);
            break;

        case 102: // 'f'
            return jjMoveStringLiteralDfa9_0(active0, 0x2000000000L, active1, 0L, active2, 0L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa9_0(active0, 0x800000040000000L, active1, 0x400000L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa9_0(active0, 0x400181200000000L, active1, 0x4000000000000000L, active2, 0L);

        case 107: // 'k'
            return jjMoveStringLiteralDfa9_0(active0, 0x600000000000L, active1, 0L, active2, 0L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa9_0(active0, 0x10000000000L, active1, 0x40000020008000L, active2, 0L);

        case 109: // 'm'
            if((active1 & 0x2000000L) != 0L)
                return jjStopAtPos(8, 89);
            else
                return jjMoveStringLiteralDfa9_0(active0, 0L, active1, 0x400000000000L, active2, 0L);

        case 110: // 'n'
            if((active1 & 8L) != 0L)
                return jjStopAtPos(8, 67);
            else
                return jjMoveStringLiteralDfa9_0(active0, 0x1000000000000000L, active1, 0x100000000000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa9_0(active0, 0x8da0000000L, active1, 0x1000002L, active2, 2048L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa9_0(active0, 0L, active1, 0x1000000000000001L, active2, 0L);

        case 115: // 's'
            return jjMoveStringLiteralDfa9_0(active0, 0x800000000000L, active1, 0L, active2, 0L);

        case 116: // 't'
            if((active0 & 0x20000000000L) != 0L)
                return jjStopAtPos(8, 41);
            if((active2 & 16L) != 0L)
                return jjStopAtPos(8, 132);
            else
                return jjMoveStringLiteralDfa9_0(active0, 0x60000000000000L, active1, 0L, active2, 0L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa9_0(active0, 0x4000000000000000L, active1, 0L, active2, 0L);
        }
        return jjStartNfa_0(7, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa9_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(7, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(8, active0, active1, active2);
            return 9;
        }
        switch(curChar)
        {
        case 99: // 'c'
        case 106: // 'j'
        case 107: // 'k'
        case 113: // 'q'
        case 117: // 'u'
        case 119: // 'w'
        case 120: // 'x'
        default:
            break;

        case 98: // 'b'
            return jjMoveStringLiteralDfa10_0(active0, 0x180000000000L, active1, 0L, active2, 0L);

        case 100: // 'd'
            if((active1 & 0x40000000000000L) != 0L)
                return jjStopAtPos(9, 118);
            else
                return jjMoveStringLiteralDfa10_0(active0, 0x1680000000L, active1, 0x100000000600L, active2, 0L);

        case 101: // 'e'
            if((active0 & 0x40000000L) != 0L)
                return jjStopAtPos(9, 30);
            if((active0 & 0x10000000000L) != 0L)
                return jjStopAtPos(9, 40);
            if((active0 & 0x4000000000000000L) != 0L)
                return jjStopAtPos(9, 62);
            if((active1 & 0x400000L) != 0L)
                return jjStopAtPos(9, 86);
            else
                return jjMoveStringLiteralDfa10_0(active0, 0x800000000000L, active1, 32768L, active2, 0L);

        case 102: // 'f'
            return jjMoveStringLiteralDfa10_0(active0, 0x2000000000L, active1, 0L, active2, 0L);

        case 103: // 'g'
            return jjMoveStringLiteralDfa10_0(active0, 0x2000600000000000L, active1, 0x800000000000L, active2, 0L);

        case 104: // 'h'
            return jjMoveStringLiteralDfa10_0(active0, 0L, active1, 2048L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa10_0(active0, 0x1000000000000L, active1, 0x20000001L, active2, 0L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa10_0(active0, 0x900000000L, active1, 0x8000200000070002L, active2, 1L);

        case 109: // 'm'
            if((active1 & 0x1000000L) != 0L)
                return jjStopAtPos(9, 88);
            break;

        case 110: // 'n'
            if((active2 & 2048L) != 0L)
                return jjStartNfaWithStates_0(9, 139, 63);
            else
                return jjMoveStringLiteralDfa10_0(active0, 0xc00000000000000L, active1, 0x4000000000000000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa10_0(active0, 0L, active1, 0x2400000000000L, active2, 0L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa10_0(active0, 0x8000000000000000L, active1, 0L, active2, 0L);

        case 114: // 'r'
            if((active0 & 0x20000000L) != 0L)
                return jjStopAtPos(9, 29);
            if((active0 & 0x8000000000L) != 0L)
                return jjStopAtPos(9, 39);
            else
                return jjMoveStringLiteralDfa10_0(active0, 0L, active1, 4096L, active2, 0L);

        case 115: // 's'
            return jjMoveStringLiteralDfa10_0(active0, 0L, active1, 0x400000000000000L, active2, 2L);

        case 116: // 't'
            if((active0 & 0x1000000000000000L) != 0L)
                return jjStartNfaWithStates_0(9, 60, 63);
            break;

        case 118: // 'v'
            return jjMoveStringLiteralDfa10_0(active0, 0L, active1, 0x1000000000002000L, active2, 0L);

        case 121: // 'y'
            if((active0 & 0x40000000000000L) != 0L)
            {
                jjmatchedKind = 54;
                jjmatchedPos = 9;
            }
            return jjMoveStringLiteralDfa10_0(active0, 0x20000000000000L, active1, 0L, active2, 0L);
        }
        return jjStartNfa_0(8, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa10_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(8, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(9, active0, active1, active2);
            return 10;
        }
        switch(curChar)
        {
        default:
            break;

        case 45: // '-'
            return jjMoveStringLiteralDfa11_0(active0, 0x20000000000000L, active1, 0L, active2, 1L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa11_0(active0, 0L, active1, 4096L, active2, 0L);

        case 99: // 'c'
            if((active1 & 0x20000000L) != 0L)
                return jjStopAtPos(10, 93);
            else
                return jjMoveStringLiteralDfa11_0(active0, 0L, active1, 0x400000000000000L, active2, 0L);

        case 100: // 'd'
            if((active1 & 32768L) != 0L)
                return jjStopAtPos(10, 79);
            break;

        case 101: // 'e'
            if((active0 & 0x80000000L) != 0L)
                return jjStopAtPos(10, 31);
            if((active0 & 0x400000000L) != 0L)
                return jjStopAtPos(10, 34);
            if((active0 & 0x2000000000000000L) != 0L)
                return jjStopAtPos(10, 61);
            if((active0 & 0x8000000000000000L) != 0L)
                return jjStopAtPos(10, 63);
            if((active1 & 0x200000000000L) != 0L)
                return jjStopAtPos(10, 109);
            if((active1 & 0x1000000000000000L) != 0L)
                return jjStopAtPos(10, 124);
            if((active1 & 0x4000000000000000L) != 0L)
                return jjStopAtPos(10, 126);
            else
                return jjMoveStringLiteralDfa11_0(active0, 0L, active1, 0x100000072001L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa11_0(active0, 0x180000000000L, active1, 0x8000000000000600L, active2, 0L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa11_0(active0, 0x800000000000000L, active1, 0L, active2, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa11_0(active0, 0x1000000000000L, active1, 0x400000000000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa11_0(active0, 0x900000000L, active1, 2050L, active2, 0L);

        case 113: // 'q'
            return jjMoveStringLiteralDfa11_0(active0, 0L, active1, 0L, active2, 2L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa11_0(active0, 0x600000000000L, active1, 0x800000000000L, active2, 0L);

        case 115: // 's'
            return jjMoveStringLiteralDfa11_0(active0, 0x2000000000L, active1, 0L, active2, 0L);

        case 116: // 't'
            if((active0 & 0x800000000000L) != 0L)
                return jjStopAtPos(10, 47);
            else
                return jjMoveStringLiteralDfa11_0(active0, 0x400001200000000L, active1, 0L, active2, 0L);

        case 120: // 'x'
            if((active1 & 0x2000000000000L) != 0L)
                return jjStopAtPos(10, 113);
            break;
        }
        return jjStartNfa_0(9, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa11_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(9, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(10, active0, active1, active2);
            return 11;
        }
        switch(curChar)
        {
        case 98: // 'b'
        case 99: // 'c'
        case 102: // 'f'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 112: // 'p'
        case 113: // 'q'
        case 116: // 't'
        default:
            break;

        case 97: // 'a'
            return jjMoveStringLiteralDfa12_0(active0, 0L, active1, 0x400800000000600L, active2, 0L);

        case 100: // 'd'
            if((active1 & 0x10000L) != 0L)
            {
                jjmatchedKind = 80;
                jjmatchedPos = 11;
            } else
            if((active1 & 0x400000000000L) != 0L)
                return jjStopAtPos(11, 110);
            return jjMoveStringLiteralDfa12_0(active0, 0L, active1, 0x100000061000L, active2, 0L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa12_0(active0, 0x800002000000000L, active1, 0L, active2, 0L);

        case 103: // 'g'
            if((active0 & 0x1000000000000L) != 0L)
                return jjStopAtPos(11, 48);
            break;

        case 104: // 'h'
            if((active0 & 0x200000000L) != 0L)
                return jjStopAtPos(11, 33);
            if((active0 & 0x1000000000L) != 0L)
                return jjStopAtPos(11, 36);
            break;

        case 108: // 'l'
            return jjMoveStringLiteralDfa12_0(active0, 0x180000000000L, active1, 0L, active2, 0L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa12_0(active0, 0x20000000000000L, active1, 0L, active2, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa12_0(active0, 0L, active1, 0x8000000000000001L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa12_0(active0, 0x600000000000L, active1, 0L, active2, 0L);

        case 114: // 'r'
            if((active0 & 0x100000000L) != 0L)
                return jjStopAtPos(11, 32);
            if((active0 & 0x800000000L) != 0L)
                return jjStopAtPos(11, 35);
            if((active1 & 2L) != 0L)
                return jjStopAtPos(11, 65);
            else
                return jjMoveStringLiteralDfa12_0(active0, 0L, active1, 10240L, active2, 0L);

        case 115: // 's'
            if((active0 & 0x400000000000000L) != 0L)
                return jjStopAtPos(11, 58);
            else
                return jjMoveStringLiteralDfa12_0(active0, 0L, active1, 0L, active2, 1L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa12_0(active0, 0L, active1, 0L, active2, 2L);
        }
        return jjStartNfa_0(10, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa12_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(10, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(11, active0, active1, active2);
            return 12;
        }
        switch(curChar)
        {
        default:
            break;

        case 45: // '-'
            return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 0x100000060000L, active2, 0L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 0L, active2, 2L);

        case 101: // 'e'
            if((active1 & 0x8000000000000000L) != 0L)
                return jjStopAtPos(12, 127);
            break;

        case 103: // 'g'
            return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 1536L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa13_0(active0, 0x180000000000L, active1, 6144L, active2, 0L);

        case 108: // 'l'
            return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 0x400000000000000L, active2, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa13_0(active0, 0x800000000000000L, active1, 0L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa13_0(active0, 0x20000000000000L, active1, 0L, active2, 0L);

        case 112: // 'p'
            return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 0x800000000000L, active2, 0L);

        case 113: // 'q'
            return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 0L, active2, 1L);

        case 116: // 't'
            if((active0 & 0x2000000000L) != 0L)
                return jjStopAtPos(12, 37);
            else
                return jjMoveStringLiteralDfa13_0(active0, 0L, active1, 8193L, active2, 0L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa13_0(active0, 0x600000000000L, active1, 0L, active2, 0L);
        }
        return jjStartNfa_0(11, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa13_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(11, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(12, active0, active1, active2);
            return 13;
        }
        switch(curChar)
        {
        case 99: // 'c'
        case 102: // 'f'
        case 103: // 'g'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 112: // 'p'
        case 113: // 'q'
        case 115: // 's'
        case 118: // 'v'
        case 119: // 'w'
        case 120: // 'x'
        case 121: // 'y'
        default:
            break;

        case 97: // 'a'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 4097L, active2, 0L);

        case 98: // 'b'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 0x100000000000L, active2, 0L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa14_0(active0, 0x20000000000000L, active1, 0L, active2, 0L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 0x400000000000000L, active2, 0L);

        case 104: // 'h'
            if((active1 & 0x800000000000L) != 0L)
                return jjStopAtPos(13, 111);
            break;

        case 105: // 'i'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 8192L, active2, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa14_0(active0, 0x600000000000L, active1, 0L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 1536L, active2, 0L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 0x60000L, active2, 2L);

        case 116: // 't'
            if((active0 & 0x800000000000000L) != 0L)
                return jjStopAtPos(13, 59);
            else
                return jjMoveStringLiteralDfa14_0(active0, 0x180000000000L, active1, 0L, active2, 0L);

        case 117: // 'u'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 0L, active2, 1L);

        case 122: // 'z'
            return jjMoveStringLiteralDfa14_0(active0, 0L, active1, 2048L, active2, 0L);
        }
        return jjStartNfa_0(12, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa14_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(12, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(13, active0, active1, active2);
            return 14;
        }
        switch(curChar)
        {
        case 98: // 'b'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 109: // 'm'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 120: // 'x'
        default:
            break;

        case 97: // 'a'
            return jjMoveStringLiteralDfa15_0(active0, 0L, active1, 0x60000L, active2, 1L);

        case 99: // 'c'
            return jjMoveStringLiteralDfa15_0(active0, 0L, active1, 8192L, active2, 0L);

        case 100: // 'd'
            if((active1 & 0x400000000000000L) != 0L)
                return jjStopAtPos(14, 122);
            else
                return jjMoveStringLiteralDfa15_0(active0, 0x600000000000L, active1, 0L, active2, 0L);

        case 101: // 'e'
            if((active0 & 0x20000000000000L) != 0L)
                return jjStopAtPos(14, 53);
            else
                return jjMoveStringLiteralDfa15_0(active0, 0L, active1, 0L, active2, 2L);

        case 108: // 'l'
            if((active1 & 4096L) != 0L)
                return jjStopAtPos(14, 76);
            break;

        case 110: // 'n'
            return jjMoveStringLiteralDfa15_0(active0, 0L, active1, 1536L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa15_0(active0, 0L, active1, 0x100000000800L, active2, 0L);

        case 116: // 't'
            return jjMoveStringLiteralDfa15_0(active0, 0L, active1, 1L, active2, 0L);

        case 121: // 'y'
            if((active0 & 0x100000000000L) != 0L)
            {
                jjmatchedKind = 44;
                jjmatchedPos = 14;
            }
            return jjMoveStringLiteralDfa15_0(active0, 0x80000000000L, active1, 0L, active2, 0L);
        }
        return jjStartNfa_0(13, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa15_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(13, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(14, active0, active1, active2);
            return 15;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa16_0(active0, 0x680000000000L, active1, 0L, active2, 2L);

        case 97: // 'a'
            return jjMoveStringLiteralDfa16_0(active0, 0L, active1, 9728L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa16_0(active0, 0L, active1, 1L, active2, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa16_0(active0, 0L, active1, 2048L, active2, 0L);

        case 114: // 'r'
            return jjMoveStringLiteralDfa16_0(active0, 0L, active1, 0L, active2, 1L);

        case 116: // 't'
            return jjMoveStringLiteralDfa16_0(active0, 0L, active1, 0x60000L, active2, 0L);

        case 120: // 'x'
            if((active1 & 0x100000000000L) != 0L)
                return jjStopAtPos(15, 108);
            break;
        }
        return jjStartNfa_0(14, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa16_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(14, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(15, active0, active1, active2);
            return 16;
        }
        switch(curChar)
        {
        case 99: // 'c'
            return jjMoveStringLiteralDfa17_0(active0, 0x400000000000L, active1, 0L, active2, 0L);

        case 101: // 'e'
            return jjMoveStringLiteralDfa17_0(active0, 0L, active1, 0L, active2, 1L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa17_0(active0, 0L, active1, 0x60000L, active2, 0L);

        case 108: // 'l'
            if((active1 & 8192L) != 0L)
                return jjStopAtPos(16, 77);
            else
                return jjMoveStringLiteralDfa17_0(active0, 0L, active1, 1536L, active2, 2L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa17_0(active0, 0x280000000000L, active1, 0L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa17_0(active0, 0L, active1, 1L, active2, 0L);

        case 116: // 't'
            return jjMoveStringLiteralDfa17_0(active0, 0L, active1, 2048L, active2, 0L);

        case 100: // 'd'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 106: // 'j'
        case 107: // 'k'
        case 110: // 'n'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
        default:
            return jjStartNfa_0(15, active0, active1, active2);
        }
    }

    private int jjMoveStringLiteralDfa17_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(15, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(16, active0, active1, active2);
            return 17;
        }
        switch(curChar)
        {
        default:
            break;

        case 45: // '-'
            return jjMoveStringLiteralDfa18_0(active0, 0L, active1, 0L, active2, 1L);

        case 49: // '1'
            if((active1 & 512L) != 0L)
                return jjStopAtPos(17, 73);
            break;

        case 50: // '2'
            if((active1 & 1024L) != 0L)
                return jjStopAtPos(17, 74);
            break;

        case 97: // 'a'
            return jjMoveStringLiteralDfa18_0(active0, 0L, active1, 2048L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa18_0(active0, 0L, active1, 0L, active2, 2L);

        case 110: // 'n'
            if((active1 & 1L) != 0L)
                return jjStopAtPos(17, 64);
            break;

        case 111: // 'o'
            return jjMoveStringLiteralDfa18_0(active0, 0x680000000000L, active1, 0x60000L, active2, 0L);
        }
        return jjStartNfa_0(16, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa18_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(16, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(17, active0, active1, active2);
            return 18;
        }
        switch(curChar)
        {
        case 45: // '-'
            return jjMoveStringLiteralDfa19_0(active0, 0L, active1, 0x60000L, active2, 0L);

        case 100: // 'd'
            return jjMoveStringLiteralDfa19_0(active0, 0x280000000000L, active1, 0L, active2, 0L);

        case 108: // 'l'
            if((active1 & 2048L) != 0L)
                return jjStopAtPos(18, 75);
            else
                return jjMoveStringLiteralDfa19_0(active0, 0x400000000000L, active1, 0L, active2, 1L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa19_0(active0, 0L, active1, 0L, active2, 2L);
        }
        return jjStartNfa_0(17, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa19_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(17, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(18, active0, active1, active2);
            return 19;
        }
        switch(curChar)
        {
        case 101: // 'e'
            if((active0 & 0x80000000000L) != 0L)
                return jjStopAtPos(19, 43);
            if((active0 & 0x200000000000L) != 0L)
                return jjStopAtPos(19, 45);
            if((active2 & 2L) != 0L)
                return jjStopAtPos(19, 129);
            break;

        case 105: // 'i'
            return jjMoveStringLiteralDfa20_0(active0, 0L, active1, 0L, active2, 1L);

        case 109: // 'm'
            return jjMoveStringLiteralDfa20_0(active0, 0L, active1, 0x60000L, active2, 0L);

        case 111: // 'o'
            return jjMoveStringLiteralDfa20_0(active0, 0x400000000000L, active1, 0L, active2, 0L);
        }
        return jjStartNfa_0(18, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa20_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(18, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(19, active0, active1, active2);
            return 20;
        }
        switch(curChar)
        {
        case 97: // 'a'
            return jjMoveStringLiteralDfa21_0(active0, 0L, active1, 0x20000L, active2, 0L);

        case 105: // 'i'
            return jjMoveStringLiteralDfa21_0(active0, 0L, active1, 0x40000L, active2, 0L);

        case 110: // 'n'
            return jjMoveStringLiteralDfa21_0(active0, 0L, active1, 0L, active2, 1L);

        case 114: // 'r'
            if((active0 & 0x400000000000L) != 0L)
                return jjStopAtPos(20, 46);
            break;
        }
        return jjStartNfa_0(19, active0, active1, active2);
    }

    private int jjMoveStringLiteralDfa21_0(long old0, long active0, long old1, long active1, long old2, long active2)
    {
        if(((active0 &= old0) | (active1 &= old1) | (active2 &= old2)) == 0L)
            return jjStartNfa_0(19, old0, old1, old2);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(20, 0L, active1, active2);
            return 21;
        }
        switch(curChar)
        {
        default:
            break;

        case 101: // 'e'
            if((active2 & 1L) != 0L)
                return jjStopAtPos(21, 128);
            break;

        case 110: // 'n'
            if((active1 & 0x40000L) != 0L)
                return jjStopAtPos(21, 82);
            break;

        case 120: // 'x'
            if((active1 & 0x20000L) != 0L)
                return jjStopAtPos(21, 81);
            break;
        }
        return jjStartNfa_0(20, 0L, active1, active2);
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
        jjnewStateCnt = 72;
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
                            if(kind > 21)
                                kind = 21;
                            jjCheckNAddStates(0, 4);
                        } else
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(48);
                        else
                        if(curChar == '/')
                            jjAddStates(5, 6);
                        else
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(60, 61);
                        else
                        if(curChar == '"')
                            jjCheckNAddTwoStates(57, 58);
                        else
                        if(curChar == '#')
                            jjstateSet[jjnewStateCnt++] = 1;
                        break;

                    case 1: // '\001'
                        if((0x3ff000000000000L & l) != 0L)
                            jjAddStates(7, 13);
                        break;

                    case 2: // '\002'
                    case 5: // '\005'
                    case 9: // '\t'
                    case 15: // '\017'
                    case 22: // '\026'
                    case 32: // ' '
                    case 46: // '.'
                        if((0x3ff000000000000L & l) != 0L)
                            jjCheckNAdd(3);
                        break;

                    case 3: // '\003'
                        if((0x3ff000000000000L & l) != 0L && kind > 20)
                            kind = 20;
                        break;

                    case 4: // '\004'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 5;
                        break;

                    case 6: // '\006'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 7;
                        break;

                    case 7: // '\007'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 8;
                        break;

                    case 8: // '\b'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 9;
                        break;

                    case 10: // '\n'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 11;
                        break;

                    case 11: // '\013'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 12;
                        break;

                    case 12: // '\f'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 13;
                        break;

                    case 13: // '\r'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 14;
                        break;

                    case 14: // '\016'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 15;
                        break;

                    case 16: // '\020'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 17;
                        break;

                    case 17: // '\021'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 18;
                        break;

                    case 18: // '\022'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 19;
                        break;

                    case 19: // '\023'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 20;
                        break;

                    case 20: // '\024'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 21;
                        break;

                    case 21: // '\025'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 22;
                        break;

                    case 23: // '\027'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 24;
                        break;

                    case 24: // '\030'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 25;
                        break;

                    case 25: // '\031'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 26;
                        break;

                    case 26: // '\032'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 27;
                        break;

                    case 27: // '\033'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 28;
                        break;

                    case 28: // '\034'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 29;
                        break;

                    case 29: // '\035'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 30;
                        break;

                    case 30: // '\036'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 31;
                        break;

                    case 31: // '\037'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 32;
                        break;

                    case 33: // '!'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 34;
                        break;

                    case 34: // '"'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 35;
                        break;

                    case 35: // '#'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 36;
                        break;

                    case 36: // '$'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 37;
                        break;

                    case 37: // '%'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 38;
                        break;

                    case 38: // '&'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 39;
                        break;

                    case 39: // '\''
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 40;
                        break;

                    case 40: // '('
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 41;
                        break;

                    case 41: // ')'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 42;
                        break;

                    case 42: // '*'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 43;
                        break;

                    case 43: // '+'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 44;
                        break;

                    case 44: // ','
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 45;
                        break;

                    case 45: // '-'
                        if((0x3ff000000000000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 46;
                        break;

                    case 47: // '/'
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAdd(48);
                        break;

                    case 48: // '0'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 21)
                                kind = 21;
                            jjCheckNAddStates(0, 4);
                        }
                        break;

                    case 49: // '1'
                        if(curChar == '.')
                            jjCheckNAdd(50);
                        break;

                    case 50: // '2'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 21)
                                kind = 21;
                            jjCheckNAddStates(14, 17);
                        }
                        break;

                    case 55: // '7'
                        if(curChar == '%' && kind > 21)
                            kind = 21;
                        break;

                    case 56: // '8'
                        if(curChar == '"')
                            jjCheckNAddTwoStates(57, 58);
                        break;

                    case 57: // '9'
                        if((0xfffffffbffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(57, 58);
                        break;

                    case 58: // ':'
                        if(curChar == '"' && kind > 22)
                            kind = 22;
                        break;

                    case 59: // ';'
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(60, 61);
                        break;

                    case 60: // '<'
                        if((0xffffff7fffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(60, 61);
                        break;

                    case 61: // '='
                        if(curChar == '\'' && kind > 22)
                            kind = 22;
                        break;

                    case 63: // '?'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 142)
                                kind = 142;
                            jjstateSet[jjnewStateCnt++] = 63;
                        }
                        break;

                    case 64: // '@'
                        if(curChar == '/')
                            jjAddStates(5, 6);
                        break;

                    case 65: // 'A'
                        if(curChar == '*')
                            jjCheckNAddTwoStates(66, 68);
                        break;

                    case 66: // 'B'
                        if((0xfffffbffffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(66, 68);
                        break;

                    case 67: // 'C'
                        if(curChar == '/' && kind > 143)
                            kind = 143;
                        break;

                    case 68: // 'D'
                        if(curChar == '*')
                            jjstateSet[jjnewStateCnt++] = 67;
                        break;

                    case 69: // 'E'
                        if(curChar == '/')
                            jjCheckNAddTwoStates(70, 71);
                        break;

                    case 70: // 'F'
                        if((-9217L & l) != 0L)
                            jjCheckNAddTwoStates(70, 71);
                        break;

                    case 71: // 'G'
                        if((9216L & l) != 0L && kind > 143)
                            kind = 143;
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
                            if(kind > 142)
                                kind = 142;
                            jjCheckNAdd(63);
                        }
                        break;

                    case 1: // '\001'
                        if((0x7e0000007eL & l) != 0L)
                            jjAddStates(7, 13);
                        break;

                    case 2: // '\002'
                    case 5: // '\005'
                    case 9: // '\t'
                    case 15: // '\017'
                    case 22: // '\026'
                    case 32: // ' '
                    case 46: // '.'
                        if((0x7e0000007eL & l) != 0L)
                            jjCheckNAdd(3);
                        break;

                    case 3: // '\003'
                        if((0x7e0000007eL & l) != 0L && kind > 20)
                            kind = 20;
                        break;

                    case 4: // '\004'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 5;
                        break;

                    case 6: // '\006'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 7;
                        break;

                    case 7: // '\007'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 8;
                        break;

                    case 8: // '\b'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 9;
                        break;

                    case 10: // '\n'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 11;
                        break;

                    case 11: // '\013'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 12;
                        break;

                    case 12: // '\f'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 13;
                        break;

                    case 13: // '\r'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 14;
                        break;

                    case 14: // '\016'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 15;
                        break;

                    case 16: // '\020'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 17;
                        break;

                    case 17: // '\021'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 18;
                        break;

                    case 18: // '\022'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 19;
                        break;

                    case 19: // '\023'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 20;
                        break;

                    case 20: // '\024'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 21;
                        break;

                    case 21: // '\025'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 22;
                        break;

                    case 23: // '\027'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 24;
                        break;

                    case 24: // '\030'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 25;
                        break;

                    case 25: // '\031'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 26;
                        break;

                    case 26: // '\032'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 27;
                        break;

                    case 27: // '\033'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 28;
                        break;

                    case 28: // '\034'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 29;
                        break;

                    case 29: // '\035'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 30;
                        break;

                    case 30: // '\036'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 31;
                        break;

                    case 31: // '\037'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 32;
                        break;

                    case 33: // '!'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 34;
                        break;

                    case 34: // '"'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 35;
                        break;

                    case 35: // '#'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 36;
                        break;

                    case 36: // '$'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 37;
                        break;

                    case 37: // '%'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 38;
                        break;

                    case 38: // '&'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 39;
                        break;

                    case 39: // '\''
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 40;
                        break;

                    case 40: // '('
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 41;
                        break;

                    case 41: // ')'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 42;
                        break;

                    case 42: // '*'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 43;
                        break;

                    case 43: // '+'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 44;
                        break;

                    case 44: // ','
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 45;
                        break;

                    case 45: // '-'
                        if((0x7e0000007eL & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 46;
                        break;

                    case 51: // '3'
                        if(curChar == 'u' && kind > 21)
                            kind = 21;
                        break;

                    case 52: // '4'
                        if(curChar == 'g')
                            jjstateSet[jjnewStateCnt++] = 51;
                        break;

                    case 53: // '5'
                        if(curChar == 'x' && kind > 21)
                            kind = 21;
                        break;

                    case 54: // '6'
                        if(curChar == 'p')
                            jjstateSet[jjnewStateCnt++] = 53;
                        break;

                    case 57: // '9'
                        jjAddStates(18, 19);
                        break;

                    case 60: // '<'
                        jjAddStates(20, 21);
                        break;

                    case 63: // '?'
                        if((0x7fffffe87fffffeL & l) != 0L)
                        {
                            if(kind > 142)
                                kind = 142;
                            jjCheckNAdd(63);
                        }
                        break;

                    case 66: // 'B'
                        jjAddStates(22, 23);
                        break;

                    case 70: // 'F'
                        jjAddStates(24, 25);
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
                    case 57: // '9'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(18, 19);
                        break;

                    case 60: // '<'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(20, 21);
                        break;

                    case 66: // 'B'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(22, 23);
                        break;

                    case 70: // 'F'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(24, 25);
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
            if((i = jjnewStateCnt) == (startsAt = 72 - (jjnewStateCnt = startsAt)))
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

    public StyleSheetParserTokenManager(SimpleCharStream stream)
    {
        jjrounds = new int[72];
        jjstateSet = new int[144];
        curLexState = 0;
        defaultLexState = 0;
        input_stream = stream;
    }

    public StyleSheetParserTokenManager(SimpleCharStream stream, int lexState)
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
        for(int i = 72; i-- > 0;)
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

    static final long jjbitVec0[] = {
        0L, 0L, -1L, -1L
    };
    static final int jjnextStates[] = {
        48, 49, 52, 54, 55, 65, 69, 2, 4, 6, 
        10, 16, 23, 33, 50, 52, 54, 55, 57, 58, 
        60, 61, 66, 68, 70, 71
    };
    public static final String jjstrLiteralImages[] = {
        "", null, null, null, null, null, null, null, null, ".", 
        "{", "}", "(", ")", "#", ":", ";", ",", "rgba", "rgb", 
        null, null, null, "url", "graph", "edge", "node", "sprite", "fill-mode", "fill-color", 
        "fill-image", "stroke-mode", "stroke-color", "stroke-width", "shadow-mode", "shadow-color", "shadow-width", "shadow-offset", "text-mode", "text-color", 
        "text-style", "text-font", "text-size", "text-visibility-mode", "text-visibility", "text-background-mode", "text-background-color", "text-offset", "text-padding", "icon-mode", 
        "icon", "padding", "z-index", "visibility-mode", "visibility", "shape", "size", "size-mode", "shape-points", "text-alignment", 
        "jcomponent", "arrow-image", "arrow-size", "arrow-shape", "sprite-orientation", "canvas-color", "plain", "dyn-plain", "dyn-size", "dyn-icon", 
        "dashes", "dots", "double", "gradient-diagonal1", "gradient-diagonal2", "gradient-horizontal", "gradient-radial", "gradient-vertical", "hidden", "image-tiled", 
        "image-scaled", "image-scaled-ratio-max", "image-scaled-ratio-min", "none", "normal", "truncated", "zoom-range", "at-zoom", "under-zoom", "over-zoom", 
        "zooms", "fit", "bold", "bold-italic", "italic", "along", "at-left", "at-right", "center", "left", 
        "right", "under", "above", "justify", "circle", "triangle", "freeplane", "text-box", "text-rounded-box", "text-circle", 
        "text-diamond", "text-paragraph", "box", "rounded-box", "cross", "diamond", "polygon", "button", "text-field", "panel", 
        "line", "polyline", "polyline-scaled", "angle", "cubic-curve", "blob", "square-line", "L-square-line", "horizontal-square-line", "vertical-square-line", 
        "arrow", "flow", "pie-chart", "image", "images", "from", "node0", "to", "node1", "projection", 
        "clicked", "selected", null, null
    };
    public static final String lexStateNames[] = {
        "DEFAULT"
    };
    static final long jjtoToken[] = {
        -511L, -1L, 65535L
    };
    static final long jjtoSkip[] = {
        30L, 0L, 0L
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
