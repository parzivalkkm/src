// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            CFFFont, RandomAccessFileOrArray

public class CFFFontSubset extends CFFFont
{

    public CFFFontSubset(RandomAccessFileOrArray randomaccessfileorarray, HashMap hashmap)
    {
        super(randomaccessfileorarray);
        FDArrayUsed = new HashMap();
        hGSubrsUsed = new HashMap();
        lGSubrsUsed = new ArrayList();
        hSubrsUsedNonCID = new HashMap();
        lSubrsUsedNonCID = new ArrayList();
        GBias = 0;
        NumOfHints = 0;
        GlyphsUsed = hashmap;
        glyphsInList = new ArrayList(hashmap.keySet());
        for(int i = 0; i < fonts.length; i++)
        {
            seek(fonts[i].charstringsOffset);
            fonts[i].nglyphs = getCard16();
            seek(stringIndexOffset);
            fonts[i].nstrings = getCard16() + standardStrings.length;
            fonts[i].charstringsOffsets = getIndex(fonts[i].charstringsOffset);
            if(fonts[i].fdselectOffset >= 0)
            {
                readFDSelect(i);
                BuildFDArrayUsed(i);
            }
            if(fonts[i].isCID)
                ReadFDArray(i);
            fonts[i].CharsetLength = CountCharset(fonts[i].charsetOffset, fonts[i].nglyphs);
        }

    }

    int CountCharset(int i, int j)
    {
        int k = 0;
        seek(i);
        char c = getCard8();
        switch(c)
        {
        case 0: // '\0'
            k = 1 + 2 * j;
            break;

        case 1: // '\001'
            k = 1 + 3 * CountRange(j, 1);
            break;

        case 2: // '\002'
            k = 1 + 4 * CountRange(j, 2);
            break;
        }
        return k;
    }

    int CountRange(int i, int j)
    {
        int k = 0;
        char c1;
        for(int l = 1; l < i; l += c1 + 1)
        {
            k++;
            char c = getCard16();
            if(j == 1)
                c1 = getCard8();
            else
                c1 = getCard16();
        }

        return k;
    }

    protected void readFDSelect(int i)
    {
        int j = fonts[i].nglyphs;
        int ai[] = new int[j];
        seek(fonts[i].fdselectOffset);
        fonts[i].FDSelectFormat = getCard8();
        switch(fonts[i].FDSelectFormat)
        {
        default:
            break;

        case 0: // '\0'
            for(int k = 0; k < j; k++)
                ai[k] = getCard8();

            fonts[i].FDSelectLength = fonts[i].nglyphs + 1;
            break;

        case 3: // '\003'
            char c = getCard16();
            int l = 0;
            char c1 = getCard16();
            for(int i1 = 0; i1 < c; i1++)
            {
                char c2 = getCard8();
                char c3 = getCard16();
                int j1 = c3 - c1;
                for(int k1 = 0; k1 < j1; k1++)
                {
                    ai[l] = c2;
                    l++;
                }

                c1 = c3;
            }

            fonts[i].FDSelectLength = 3 + c * 3 + 2;
            break;
        }
        fonts[i].FDSelect = ai;
    }

    protected void BuildFDArrayUsed(int i)
    {
        int ai[] = fonts[i].FDSelect;
        for(int j = 0; j < glyphsInList.size(); j++)
        {
            int k = ((Integer)glyphsInList.get(j)).intValue();
            int l = ai[k];
            FDArrayUsed.put(new Integer(l), null);
        }

    }

    protected void ReadFDArray(int i)
    {
        seek(fonts[i].fdarrayOffset);
        fonts[i].FDArrayCount = getCard16();
        fonts[i].FDArrayOffsize = getCard8();
        if(fonts[i].FDArrayOffsize < 4)
            fonts[i].FDArrayOffsize++;
        fonts[i].FDArrayOffsets = getIndex(fonts[i].fdarrayOffset);
    }

    public byte[] Process(String s)
        throws IOException
    {
        int i;
        byte abyte0[];
        buf.reOpen();
        for(i = 0; i < fonts.length && !s.equals(fonts[i].name); i++);
        if(i != fonts.length)
            break MISSING_BLOCK_LABEL_68;
        abyte0 = null;
        try
        {
            buf.close();
        }
        catch(Exception exception) { }
        return abyte0;
        byte abyte2[];
        if(gsubrIndexOffset >= 0)
            GBias = CalcBias(gsubrIndexOffset, i);
        BuildNewCharString(i);
        BuildNewLGSubrs(i);
        byte abyte1[] = BuildNewFile(i);
        abyte2 = abyte1;
        try
        {
            buf.close();
        }
        catch(Exception exception1) { }
        return abyte2;
        Exception exception2;
        exception2;
        try
        {
            buf.close();
        }
        catch(Exception exception3) { }
        throw exception2;
    }

    protected int CalcBias(int i, int j)
    {
        seek(i);
        char c = getCard16();
        if(fonts[j].CharstringType == 1)
            return 0;
        if(c < '\u04D8')
            return 107;
        return c >= '\u846C' ? 32768 : 1131;
    }

    protected void BuildNewCharString(int i)
        throws IOException
    {
        NewCharStringsIndex = BuildNewIndex(fonts[i].charstringsOffsets, GlyphsUsed, (byte)14);
    }

    protected void BuildNewLGSubrs(int i)
        throws IOException
    {
        if(fonts[i].isCID)
        {
            hSubrsUsed = new HashMap[fonts[i].fdprivateOffsets.length];
            lSubrsUsed = new ArrayList[fonts[i].fdprivateOffsets.length];
            NewLSubrsIndex = new byte[fonts[i].fdprivateOffsets.length][];
            fonts[i].PrivateSubrsOffset = new int[fonts[i].fdprivateOffsets.length];
            fonts[i].PrivateSubrsOffsetsArray = new int[fonts[i].fdprivateOffsets.length][];
            ArrayList arraylist = new ArrayList(FDArrayUsed.keySet());
            for(int j = 0; j < arraylist.size(); j++)
            {
                int k = ((Integer)arraylist.get(j)).intValue();
                hSubrsUsed[k] = new HashMap();
                lSubrsUsed[k] = new ArrayList();
                BuildFDSubrsOffsets(i, k);
                if(fonts[i].PrivateSubrsOffset[k] >= 0)
                {
                    BuildSubrUsed(i, k, fonts[i].PrivateSubrsOffset[k], fonts[i].PrivateSubrsOffsetsArray[k], hSubrsUsed[k], lSubrsUsed[k]);
                    NewLSubrsIndex[k] = BuildNewIndex(fonts[i].PrivateSubrsOffsetsArray[k], hSubrsUsed[k], (byte)11);
                }
            }

        } else
        if(fonts[i].privateSubrs >= 0)
        {
            fonts[i].SubrsOffsets = getIndex(fonts[i].privateSubrs);
            BuildSubrUsed(i, -1, fonts[i].privateSubrs, fonts[i].SubrsOffsets, hSubrsUsedNonCID, lSubrsUsedNonCID);
        }
        BuildGSubrsUsed(i);
        if(fonts[i].privateSubrs >= 0)
            NewSubrsIndexNonCID = BuildNewIndex(fonts[i].SubrsOffsets, hSubrsUsedNonCID, (byte)11);
        NewGSubrsIndex = BuildNewIndex(gsubrOffsets, hGSubrsUsed, (byte)11);
    }

    protected void BuildFDSubrsOffsets(int i, int j)
    {
        fonts[i].PrivateSubrsOffset[j] = -1;
        seek(fonts[i].fdprivateOffsets[j]);
        do
        {
            if(getPosition() >= fonts[i].fdprivateOffsets[j] + fonts[i].fdprivateLengths[j])
                break;
            getDictItem();
            if(key == "Subrs")
                fonts[i].PrivateSubrsOffset[j] = ((Integer)args[0]).intValue() + fonts[i].fdprivateOffsets[j];
        } while(true);
        if(fonts[i].PrivateSubrsOffset[j] >= 0)
            fonts[i].PrivateSubrsOffsetsArray[j] = getIndex(fonts[i].PrivateSubrsOffset[j]);
    }

    protected void BuildSubrUsed(int i, int j, int k, int ai[], HashMap hashmap, ArrayList arraylist)
    {
        int l = CalcBias(k, i);
        for(int i1 = 0; i1 < glyphsInList.size(); i1++)
        {
            int k1 = ((Integer)glyphsInList.get(i1)).intValue();
            int i2 = fonts[i].charstringsOffsets[k1];
            int k2 = fonts[i].charstringsOffsets[k1 + 1];
            if(j >= 0)
            {
                EmptyStack();
                NumOfHints = 0;
                int i3 = fonts[i].FDSelect[k1];
                if(i3 == j)
                    ReadASubr(i2, k2, GBias, l, hashmap, arraylist, ai);
            } else
            {
                ReadASubr(i2, k2, GBias, l, hashmap, arraylist, ai);
            }
        }

        for(int j1 = 0; j1 < arraylist.size(); j1++)
        {
            int l1 = ((Integer)arraylist.get(j1)).intValue();
            if(l1 < ai.length - 1 && l1 >= 0)
            {
                int j2 = ai[l1];
                int l2 = ai[l1 + 1];
                ReadASubr(j2, l2, GBias, l, hashmap, arraylist, ai);
            }
        }

    }

    protected void BuildGSubrsUsed(int i)
    {
        int j = 0;
        int k = 0;
        if(fonts[i].privateSubrs >= 0)
        {
            j = CalcBias(fonts[i].privateSubrs, i);
            k = lSubrsUsedNonCID.size();
        }
        for(int l = 0; l < lGSubrsUsed.size(); l++)
        {
            int i1 = ((Integer)lGSubrsUsed.get(l)).intValue();
            if(i1 >= gsubrOffsets.length - 1 || i1 < 0)
                continue;
            int j1 = gsubrOffsets[i1];
            int k1 = gsubrOffsets[i1 + 1];
            if(fonts[i].isCID)
            {
                ReadASubr(j1, k1, GBias, 0, hGSubrsUsed, lGSubrsUsed, null);
                continue;
            }
            ReadASubr(j1, k1, GBias, j, hSubrsUsedNonCID, lSubrsUsedNonCID, fonts[i].SubrsOffsets);
            if(k >= lSubrsUsedNonCID.size())
                continue;
            for(int l1 = k; l1 < lSubrsUsedNonCID.size(); l1++)
            {
                int i2 = ((Integer)lSubrsUsedNonCID.get(l1)).intValue();
                if(i2 < fonts[i].SubrsOffsets.length - 1 && i2 >= 0)
                {
                    int j2 = fonts[i].SubrsOffsets[i2];
                    int k2 = fonts[i].SubrsOffsets[i2 + 1];
                    ReadASubr(j2, k2, GBias, j, hSubrsUsedNonCID, lSubrsUsedNonCID, fonts[i].SubrsOffsets);
                }
            }

            k = lSubrsUsedNonCID.size();
        }

    }

    protected void ReadASubr(int i, int j, int k, int l, HashMap hashmap, ArrayList arraylist, int ai[])
    {
        EmptyStack();
        NumOfHints = 0;
        seek(i);
label0:
        do
        {
            do
            {
                if(getPosition() >= j)
                    break label0;
                ReadCommand();
                int i1 = getPosition();
                Object obj = null;
                if(arg_count > 0)
                    obj = args[arg_count - 1];
                int j1 = arg_count;
                HandelStack();
                if(key == "callsubr")
                {
                    if(j1 > 0)
                    {
                        int k1 = ((Integer)obj).intValue() + l;
                        if(!hashmap.containsKey(new Integer(k1)))
                        {
                            hashmap.put(new Integer(k1), null);
                            arraylist.add(new Integer(k1));
                        }
                        CalcHints(ai[k1], ai[k1 + 1], l, k, ai);
                        seek(i1);
                    }
                } else
                if(key == "callgsubr")
                {
                    if(j1 > 0)
                    {
                        int l1 = ((Integer)obj).intValue() + k;
                        if(!hGSubrsUsed.containsKey(new Integer(l1)))
                        {
                            hGSubrsUsed.put(new Integer(l1), null);
                            lGSubrsUsed.add(new Integer(l1));
                        }
                        CalcHints(gsubrOffsets[l1], gsubrOffsets[l1 + 1], l, k, ai);
                        seek(i1);
                    }
                } else
                {
                    if(key != "hstem" && key != "vstem" && key != "hstemhm" && key != "vstemhm")
                        continue;
                    NumOfHints += j1 / 2;
                }
                continue label0;
            } while(key != "hintmask" && key != "cntrmask");
            int i2 = NumOfHints / 8;
            if(NumOfHints % 8 != 0 || i2 == 0)
                i2++;
            int j2 = 0;
            while(j2 < i2) 
            {
                getCard8();
                j2++;
            }
        } while(true);
    }

    protected void HandelStack()
    {
        int i = StackOpp();
        if(i < 2)
        {
            if(i == 1)
            {
                PushStack();
            } else
            {
                i *= -1;
                for(int j = 0; j < i; j++)
                    PopStack();

            }
        } else
        {
            EmptyStack();
        }
    }

    protected int StackOpp()
    {
        if(key == "ifelse")
            return -3;
        if(key == "roll" || key == "put")
            return -2;
        if(key == "callsubr" || key == "callgsubr" || key == "add" || key == "sub" || key == "div" || key == "mul" || key == "drop" || key == "and" || key == "or" || key == "eq")
            return -1;
        if(key == "abs" || key == "neg" || key == "sqrt" || key == "exch" || key == "index" || key == "get" || key == "not" || key == "return")
            return 0;
        return key != "random" && key != "dup" ? 2 : 1;
    }

    protected void EmptyStack()
    {
        for(int i = 0; i < arg_count; i++)
            args[i] = null;

        arg_count = 0;
    }

    protected void PopStack()
    {
        if(arg_count > 0)
        {
            args[arg_count - 1] = null;
            arg_count--;
        }
    }

    protected void PushStack()
    {
        arg_count++;
    }

    protected void ReadCommand()
    {
        key = null;
        boolean flag = false;
        do
        {
            if(flag)
                break;
            char c = getCard8();
            if(c == '\034')
            {
                char c1 = getCard8();
                char c5 = getCard8();
                args[arg_count] = new Integer(c1 << 8 | c5);
                arg_count++;
            } else
            if(c >= ' ' && c <= '\366')
            {
                args[arg_count] = new Integer(c - 139);
                arg_count++;
            } else
            if(c >= '\367' && c <= '\372')
            {
                char c2 = getCard8();
                args[arg_count] = new Integer((c - 247) * 256 + c2 + 108);
                arg_count++;
            } else
            if(c >= '\373' && c <= '\376')
            {
                char c3 = getCard8();
                args[arg_count] = new Integer(-(c - 251) * 256 - c3 - 108);
                arg_count++;
            } else
            if(c == '\377')
            {
                char c4 = getCard8();
                char c6 = getCard8();
                char c7 = getCard8();
                char c8 = getCard8();
                args[arg_count] = new Integer(c4 << 24 | c6 << 16 | c7 << 8 | c8);
                arg_count++;
            } else
            if(c <= '\037' && c != '\034')
            {
                flag = true;
                if(c == '\f')
                {
                    int i = getCard8();
                    if(i > SubrsEscapeFuncs.length - 1)
                        i = SubrsEscapeFuncs.length - 1;
                    key = SubrsEscapeFuncs[i];
                } else
                {
                    key = SubrsFunctions[c];
                }
            }
        } while(true);
    }

    protected int CalcHints(int i, int j, int k, int l, int ai[])
    {
        seek(i);
label0:
        do
        {
            do
            {
                if(getPosition() >= j)
                    break label0;
                ReadCommand();
                int i1 = getPosition();
                Object obj = null;
                if(arg_count > 0)
                    obj = args[arg_count - 1];
                int j1 = arg_count;
                HandelStack();
                if(key == "callsubr")
                {
                    if(j1 > 0)
                    {
                        int k1 = ((Integer)obj).intValue() + k;
                        CalcHints(ai[k1], ai[k1 + 1], k, l, ai);
                        seek(i1);
                    }
                } else
                if(key == "callgsubr")
                {
                    if(j1 > 0)
                    {
                        int l1 = ((Integer)obj).intValue() + l;
                        CalcHints(gsubrOffsets[l1], gsubrOffsets[l1 + 1], k, l, ai);
                        seek(i1);
                    }
                } else
                {
                    if(key != "hstem" && key != "vstem" && key != "hstemhm" && key != "vstemhm")
                        continue;
                    NumOfHints += j1 / 2;
                }
                continue label0;
            } while(key != "hintmask" && key != "cntrmask");
            int i2 = NumOfHints / 8;
            if(NumOfHints % 8 != 0 || i2 == 0)
                i2++;
            int j2 = 0;
            while(j2 < i2) 
            {
                getCard8();
                j2++;
            }
        } while(true);
        return NumOfHints;
    }

    protected byte[] BuildNewIndex(int ai[], HashMap hashmap, byte byte0)
        throws IOException
    {
        int i = 0;
        int j = 0;
        int ai1[] = new int[ai.length];
        for(int k = 0; k < ai.length; k++)
        {
            ai1[k] = j;
            if(hashmap.containsKey(new Integer(k)))
                j += ai[k + 1] - ai[k];
            else
                i++;
        }

        byte abyte0[] = new byte[j + i];
        int l = 0;
        for(int i1 = 0; i1 < ai.length - 1; i1++)
        {
            int j1 = ai1[i1];
            int k1 = ai1[i1 + 1];
            ai1[i1] = j1 + l;
            if(j1 != k1)
            {
                buf.seek(ai[i1]);
                buf.readFully(abyte0, j1 + l, k1 - j1);
            } else
            {
                abyte0[j1 + l] = byte0;
                l++;
            }
        }

        ai1[ai.length - 1] += l;
        return AssembleIndex(ai1, abyte0);
    }

    protected byte[] AssembleIndex(int ai[], byte abyte0[])
    {
        char c = (char)(ai.length - 1);
        int i = ai[ai.length - 1];
        byte byte0;
        if(i <= 255)
            byte0 = 1;
        else
        if(i <= 65535)
            byte0 = 2;
        else
        if(i <= 0xffffff)
            byte0 = 3;
        else
            byte0 = 4;
        byte abyte1[] = new byte[3 + byte0 * (c + 1) + abyte0.length];
        int j = 0;
        abyte1[j++] = (byte)(c >>> 8 & 0xff);
        abyte1[j++] = (byte)(c >>> 0 & 0xff);
        abyte1[j++] = byte0;
        int k = 0;
        do
        {
            if(k >= ai.length)
                break;
            int i1 = (ai[k] - ai[0]) + 1;
            switch(byte0)
            {
            case 4: // '\004'
                abyte1[j++] = (byte)(i1 >>> 24 & 0xff);
                // fall through

            case 3: // '\003'
                abyte1[j++] = (byte)(i1 >>> 16 & 0xff);
                // fall through

            case 2: // '\002'
                abyte1[j++] = (byte)(i1 >>> 8 & 0xff);
                // fall through

            case 1: // '\001'
                abyte1[j++] = (byte)(i1 >>> 0 & 0xff);
                // fall through

            default:
                k++;
                break;
            }
        } while(true);
        for(int l = 0; l < abyte0.length; l++)
            abyte1[j++] = abyte0[l];

        return abyte1;
    }

    protected byte[] BuildNewFile(int i)
    {
        OutputList = new LinkedList();
        CopyHeader();
        BuildIndexHeader(1, 1, 1);
        OutputList.addLast(new CFFFont.UInt8Item((char)(1 + fonts[i].name.length())));
        OutputList.addLast(new CFFFont.StringItem(fonts[i].name));
        BuildIndexHeader(1, 2, 1);
        CFFFont.IndexOffsetItem indexoffsetitem = new CFFFont.IndexOffsetItem(2);
        OutputList.addLast(indexoffsetitem);
        CFFFont.IndexBaseItem indexbaseitem = new CFFFont.IndexBaseItem();
        OutputList.addLast(indexbaseitem);
        CFFFont.DictOffsetItem dictoffsetitem = new CFFFont.DictOffsetItem();
        CFFFont.DictOffsetItem dictoffsetitem1 = new CFFFont.DictOffsetItem();
        CFFFont.DictOffsetItem dictoffsetitem2 = new CFFFont.DictOffsetItem();
        CFFFont.DictOffsetItem dictoffsetitem3 = new CFFFont.DictOffsetItem();
        CFFFont.DictOffsetItem dictoffsetitem4 = new CFFFont.DictOffsetItem();
        if(!fonts[i].isCID)
        {
            OutputList.addLast(new CFFFont.DictNumberItem(fonts[i].nstrings));
            OutputList.addLast(new CFFFont.DictNumberItem(fonts[i].nstrings + 1));
            OutputList.addLast(new CFFFont.DictNumberItem(0));
            OutputList.addLast(new CFFFont.UInt8Item('\f'));
            OutputList.addLast(new CFFFont.UInt8Item('\036'));
            OutputList.addLast(new CFFFont.DictNumberItem(fonts[i].nglyphs));
            OutputList.addLast(new CFFFont.UInt8Item('\f'));
            OutputList.addLast(new CFFFont.UInt8Item('"'));
        }
        seek(topdictOffsets[i]);
        do
        {
            if(getPosition() >= topdictOffsets[i + 1])
                break;
            int j = getPosition();
            getDictItem();
            int k = getPosition();
            if(key != "Encoding" && key != "Private" && key != "FDSelect" && key != "FDArray" && key != "charset" && key != "CharStrings")
                OutputList.add(new CFFFont.RangeItem(buf, j, k - j));
        } while(true);
        CreateKeys(dictoffsetitem2, dictoffsetitem3, dictoffsetitem, dictoffsetitem1);
        OutputList.addLast(new CFFFont.IndexMarkerItem(indexoffsetitem, indexbaseitem));
        if(fonts[i].isCID)
            OutputList.addLast(getEntireIndexRange(stringIndexOffset));
        else
            CreateNewStringIndex(i);
        OutputList.addLast(new CFFFont.RangeItem(new RandomAccessFileOrArray(NewGSubrsIndex), 0, NewGSubrsIndex.length));
        if(fonts[i].isCID)
        {
            OutputList.addLast(new CFFFont.MarkerItem(dictoffsetitem3));
            if(fonts[i].fdselectOffset >= 0)
                OutputList.addLast(new CFFFont.RangeItem(buf, fonts[i].fdselectOffset, fonts[i].FDSelectLength));
            else
                CreateFDSelect(dictoffsetitem3, fonts[i].nglyphs);
            OutputList.addLast(new CFFFont.MarkerItem(dictoffsetitem));
            OutputList.addLast(new CFFFont.RangeItem(buf, fonts[i].charsetOffset, fonts[i].CharsetLength));
            if(fonts[i].fdarrayOffset >= 0)
            {
                OutputList.addLast(new CFFFont.MarkerItem(dictoffsetitem2));
                Reconstruct(i);
            } else
            {
                CreateFDArray(dictoffsetitem2, dictoffsetitem4, i);
            }
        } else
        {
            CreateFDSelect(dictoffsetitem3, fonts[i].nglyphs);
            CreateCharset(dictoffsetitem, fonts[i].nglyphs);
            CreateFDArray(dictoffsetitem2, dictoffsetitem4, i);
        }
        if(fonts[i].privateOffset >= 0)
        {
            CFFFont.IndexBaseItem indexbaseitem1 = new CFFFont.IndexBaseItem();
            OutputList.addLast(indexbaseitem1);
            OutputList.addLast(new CFFFont.MarkerItem(dictoffsetitem4));
            CFFFont.DictOffsetItem dictoffsetitem5 = new CFFFont.DictOffsetItem();
            CreateNonCIDPrivate(i, dictoffsetitem5);
            CreateNonCIDSubrs(i, indexbaseitem1, dictoffsetitem5);
        }
        OutputList.addLast(new CFFFont.MarkerItem(dictoffsetitem1));
        OutputList.addLast(new CFFFont.RangeItem(new RandomAccessFileOrArray(NewCharStringsIndex), 0, NewCharStringsIndex.length));
        int ai[] = new int[1];
        ai[0] = 0;
        CFFFont.Item item;
        for(Iterator iterator = OutputList.iterator(); iterator.hasNext(); item.increment(ai))
            item = (CFFFont.Item)iterator.next();

        CFFFont.Item item1;
        for(Iterator iterator1 = OutputList.iterator(); iterator1.hasNext(); item1.xref())
            item1 = (CFFFont.Item)iterator1.next();

        int l = ai[0];
        byte abyte0[] = new byte[l];
        CFFFont.Item item2;
        for(Iterator iterator2 = OutputList.iterator(); iterator2.hasNext(); item2.emit(abyte0))
            item2 = (CFFFont.Item)iterator2.next();

        return abyte0;
    }

    protected void CopyHeader()
    {
        seek(0);
        char c = getCard8();
        char c1 = getCard8();
        int i = getCard8();
        char c2 = getCard8();
        nextIndexOffset = i;
        OutputList.addLast(new CFFFont.RangeItem(buf, 0, i));
    }

    protected void BuildIndexHeader(int i, int j, int k)
    {
        OutputList.addLast(new CFFFont.UInt16Item((char)i));
        OutputList.addLast(new CFFFont.UInt8Item((char)j));
        switch(j)
        {
        case 1: // '\001'
            OutputList.addLast(new CFFFont.UInt8Item((char)k));
            break;

        case 2: // '\002'
            OutputList.addLast(new CFFFont.UInt16Item((char)k));
            break;

        case 3: // '\003'
            OutputList.addLast(new CFFFont.UInt24Item((char)k));
            break;

        case 4: // '\004'
            OutputList.addLast(new CFFFont.UInt32Item((char)k));
            break;
        }
    }

    protected void CreateKeys(CFFFont.OffsetItem offsetitem, CFFFont.OffsetItem offsetitem1, CFFFont.OffsetItem offsetitem2, CFFFont.OffsetItem offsetitem3)
    {
        OutputList.addLast(offsetitem);
        OutputList.addLast(new CFFFont.UInt8Item('\f'));
        OutputList.addLast(new CFFFont.UInt8Item('$'));
        OutputList.addLast(offsetitem1);
        OutputList.addLast(new CFFFont.UInt8Item('\f'));
        OutputList.addLast(new CFFFont.UInt8Item('%'));
        OutputList.addLast(offsetitem2);
        OutputList.addLast(new CFFFont.UInt8Item('\017'));
        OutputList.addLast(offsetitem3);
        OutputList.addLast(new CFFFont.UInt8Item('\021'));
    }

    protected void CreateNewStringIndex(int i)
    {
        String s = fonts[i].name + "-OneRange";
        if(s.length() > 127)
            s = s.substring(0, 127);
        String s1 = "AdobeIdentity" + s;
        int j = stringOffsets[stringOffsets.length - 1] - stringOffsets[0];
        int k = stringOffsets[0] - 1;
        byte byte0;
        if(j + s1.length() <= 255)
            byte0 = 1;
        else
        if(j + s1.length() <= 65535)
            byte0 = 2;
        else
        if(j + s1.length() <= 0xffffff)
            byte0 = 3;
        else
            byte0 = 4;
        OutputList.addLast(new CFFFont.UInt16Item((char)((stringOffsets.length - 1) + 3)));
        OutputList.addLast(new CFFFont.UInt8Item((char)byte0));
        for(int l = 0; l < stringOffsets.length; l++)
            OutputList.addLast(new CFFFont.IndexOffsetItem(byte0, stringOffsets[l] - k));

        int i1 = stringOffsets[stringOffsets.length - 1] - k;
        i1 += "Adobe".length();
        OutputList.addLast(new CFFFont.IndexOffsetItem(byte0, i1));
        i1 += "Identity".length();
        OutputList.addLast(new CFFFont.IndexOffsetItem(byte0, i1));
        i1 += s.length();
        OutputList.addLast(new CFFFont.IndexOffsetItem(byte0, i1));
        OutputList.addLast(new CFFFont.RangeItem(buf, stringOffsets[0], j));
        OutputList.addLast(new CFFFont.StringItem(s1));
    }

    protected void CreateFDSelect(CFFFont.OffsetItem offsetitem, int i)
    {
        OutputList.addLast(new CFFFont.MarkerItem(offsetitem));
        OutputList.addLast(new CFFFont.UInt8Item('\003'));
        OutputList.addLast(new CFFFont.UInt16Item('\001'));
        OutputList.addLast(new CFFFont.UInt16Item('\0'));
        OutputList.addLast(new CFFFont.UInt8Item('\0'));
        OutputList.addLast(new CFFFont.UInt16Item((char)i));
    }

    protected void CreateCharset(CFFFont.OffsetItem offsetitem, int i)
    {
        OutputList.addLast(new CFFFont.MarkerItem(offsetitem));
        OutputList.addLast(new CFFFont.UInt8Item('\002'));
        OutputList.addLast(new CFFFont.UInt16Item('\001'));
        OutputList.addLast(new CFFFont.UInt16Item((char)(i - 1)));
    }

    protected void CreateFDArray(CFFFont.OffsetItem offsetitem, CFFFont.OffsetItem offsetitem1, int i)
    {
        OutputList.addLast(new CFFFont.MarkerItem(offsetitem));
        BuildIndexHeader(1, 1, 1);
        CFFFont.IndexOffsetItem indexoffsetitem = new CFFFont.IndexOffsetItem(1);
        OutputList.addLast(indexoffsetitem);
        CFFFont.IndexBaseItem indexbaseitem = new CFFFont.IndexBaseItem();
        OutputList.addLast(indexbaseitem);
        int j = fonts[i].privateLength;
        int k = CalcSubrOffsetSize(fonts[i].privateOffset, fonts[i].privateLength);
        if(k != 0)
            j += 5 - k;
        OutputList.addLast(new CFFFont.DictNumberItem(j));
        OutputList.addLast(offsetitem1);
        OutputList.addLast(new CFFFont.UInt8Item('\022'));
        OutputList.addLast(new CFFFont.IndexMarkerItem(indexoffsetitem, indexbaseitem));
    }

    void Reconstruct(int i)
    {
        CFFFont.DictOffsetItem adictoffsetitem[] = new CFFFont.DictOffsetItem[fonts[i].FDArrayOffsets.length - 1];
        CFFFont.IndexBaseItem aindexbaseitem[] = new CFFFont.IndexBaseItem[fonts[i].fdprivateOffsets.length];
        CFFFont.DictOffsetItem adictoffsetitem1[] = new CFFFont.DictOffsetItem[fonts[i].fdprivateOffsets.length];
        ReconstructFDArray(i, adictoffsetitem);
        ReconstructPrivateDict(i, adictoffsetitem, aindexbaseitem, adictoffsetitem1);
        ReconstructPrivateSubrs(i, aindexbaseitem, adictoffsetitem1);
    }

    void ReconstructFDArray(int i, CFFFont.OffsetItem aoffsetitem[])
    {
        BuildIndexHeader(fonts[i].FDArrayCount, fonts[i].FDArrayOffsize, 1);
        CFFFont.IndexOffsetItem aindexoffsetitem[] = new CFFFont.IndexOffsetItem[fonts[i].FDArrayOffsets.length - 1];
        for(int j = 0; j < fonts[i].FDArrayOffsets.length - 1; j++)
        {
            aindexoffsetitem[j] = new CFFFont.IndexOffsetItem(fonts[i].FDArrayOffsize);
            OutputList.addLast(aindexoffsetitem[j]);
        }

        CFFFont.IndexBaseItem indexbaseitem = new CFFFont.IndexBaseItem();
        OutputList.addLast(indexbaseitem);
        for(int k = 0; k < fonts[i].FDArrayOffsets.length - 1; k++)
        {
            if(FDArrayUsed.containsKey(new Integer(k)))
            {
                seek(fonts[i].FDArrayOffsets[k]);
                while(getPosition() < fonts[i].FDArrayOffsets[k + 1]) 
                {
                    int l = getPosition();
                    getDictItem();
                    int i1 = getPosition();
                    if(key == "Private")
                    {
                        int j1 = ((Integer)args[0]).intValue();
                        int k1 = CalcSubrOffsetSize(fonts[i].fdprivateOffsets[k], fonts[i].fdprivateLengths[k]);
                        if(k1 != 0)
                            j1 += 5 - k1;
                        OutputList.addLast(new CFFFont.DictNumberItem(j1));
                        aoffsetitem[k] = new CFFFont.DictOffsetItem();
                        OutputList.addLast(aoffsetitem[k]);
                        OutputList.addLast(new CFFFont.UInt8Item('\022'));
                        seek(i1);
                    } else
                    {
                        OutputList.addLast(new CFFFont.RangeItem(buf, l, i1 - l));
                    }
                }
            }
            OutputList.addLast(new CFFFont.IndexMarkerItem(aindexoffsetitem[k], indexbaseitem));
        }

    }

    void ReconstructPrivateDict(int i, CFFFont.OffsetItem aoffsetitem[], CFFFont.IndexBaseItem aindexbaseitem[], CFFFont.OffsetItem aoffsetitem1[])
    {
label0:
        for(int j = 0; j < fonts[i].fdprivateOffsets.length; j++)
        {
            if(!FDArrayUsed.containsKey(new Integer(j)))
                continue;
            OutputList.addLast(new CFFFont.MarkerItem(aoffsetitem[j]));
            aindexbaseitem[j] = new CFFFont.IndexBaseItem();
            OutputList.addLast(aindexbaseitem[j]);
            seek(fonts[i].fdprivateOffsets[j]);
            do
            {
                if(getPosition() >= fonts[i].fdprivateOffsets[j] + fonts[i].fdprivateLengths[j])
                    continue label0;
                int k = getPosition();
                getDictItem();
                int l = getPosition();
                if(key == "Subrs")
                {
                    aoffsetitem1[j] = new CFFFont.DictOffsetItem();
                    OutputList.addLast(aoffsetitem1[j]);
                    OutputList.addLast(new CFFFont.UInt8Item('\023'));
                } else
                {
                    OutputList.addLast(new CFFFont.RangeItem(buf, k, l - k));
                }
            } while(true);
        }

    }

    void ReconstructPrivateSubrs(int i, CFFFont.IndexBaseItem aindexbaseitem[], CFFFont.OffsetItem aoffsetitem[])
    {
        for(int j = 0; j < fonts[i].fdprivateLengths.length; j++)
            if(aoffsetitem[j] != null && fonts[i].PrivateSubrsOffset[j] >= 0)
            {
                OutputList.addLast(new CFFFont.SubrMarkerItem(aoffsetitem[j], aindexbaseitem[j]));
                OutputList.addLast(new CFFFont.RangeItem(new RandomAccessFileOrArray(NewLSubrsIndex[j]), 0, NewLSubrsIndex[j].length));
            }

    }

    int CalcSubrOffsetSize(int i, int j)
    {
        int k = 0;
        seek(i);
        do
        {
            if(getPosition() >= i + j)
                break;
            int l = getPosition();
            getDictItem();
            int i1 = getPosition();
            if(key == "Subrs")
                k = i1 - l - 1;
        } while(true);
        return k;
    }

    protected int countEntireIndexRange(int i)
    {
        seek(i);
        char c = getCard16();
        if(c == 0)
        {
            return 2;
        } else
        {
            char c1 = getCard8();
            seek(i + 2 + 1 + c * c1);
            int j = getOffset(c1) - 1;
            return 3 + (c + 1) * c1 + j;
        }
    }

    void CreateNonCIDPrivate(int i, CFFFont.OffsetItem offsetitem)
    {
        seek(fonts[i].privateOffset);
        while(getPosition() < fonts[i].privateOffset + fonts[i].privateLength) 
        {
            int j = getPosition();
            getDictItem();
            int k = getPosition();
            if(key == "Subrs")
            {
                OutputList.addLast(offsetitem);
                OutputList.addLast(new CFFFont.UInt8Item('\023'));
            } else
            {
                OutputList.addLast(new CFFFont.RangeItem(buf, j, k - j));
            }
        }
    }

    void CreateNonCIDSubrs(int i, CFFFont.IndexBaseItem indexbaseitem, CFFFont.OffsetItem offsetitem)
    {
        OutputList.addLast(new CFFFont.SubrMarkerItem(offsetitem, indexbaseitem));
        OutputList.addLast(new CFFFont.RangeItem(new RandomAccessFileOrArray(NewSubrsIndexNonCID), 0, NewSubrsIndexNonCID.length));
    }

    static final String SubrsFunctions[] = {
        "RESERVED_0", "hstem", "RESERVED_2", "vstem", "vmoveto", "rlineto", "hlineto", "vlineto", "rrcurveto", "RESERVED_9", 
        "callsubr", "return", "escape", "RESERVED_13", "endchar", "RESERVED_15", "RESERVED_16", "RESERVED_17", "hstemhm", "hintmask", 
        "cntrmask", "rmoveto", "hmoveto", "vstemhm", "rcurveline", "rlinecurve", "vvcurveto", "hhcurveto", "shortint", "callgsubr", 
        "vhcurveto", "hvcurveto"
    };
    static final String SubrsEscapeFuncs[] = {
        "RESERVED_0", "RESERVED_1", "RESERVED_2", "and", "or", "not", "RESERVED_6", "RESERVED_7", "RESERVED_8", "abs", 
        "add", "sub", "div", "RESERVED_13", "neg", "eq", "RESERVED_16", "RESERVED_17", "drop", "RESERVED_19", 
        "put", "get", "ifelse", "random", "mul", "RESERVED_25", "sqrt", "dup", "exch", "index", 
        "roll", "RESERVED_31", "RESERVED_32", "RESERVED_33", "hflex", "flex", "hflex1", "flex1", "RESERVED_REST"
    };
    static final byte ENDCHAR_OP = 14;
    static final byte RETURN_OP = 11;
    HashMap GlyphsUsed;
    ArrayList glyphsInList;
    HashMap FDArrayUsed;
    HashMap hSubrsUsed[];
    ArrayList lSubrsUsed[];
    HashMap hGSubrsUsed;
    ArrayList lGSubrsUsed;
    HashMap hSubrsUsedNonCID;
    ArrayList lSubrsUsedNonCID;
    byte NewLSubrsIndex[][];
    byte NewSubrsIndexNonCID[];
    byte NewGSubrsIndex[];
    byte NewCharStringsIndex[];
    int GBias;
    LinkedList OutputList;
    int NumOfHints;

}
