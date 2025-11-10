// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Utilities;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfChunk, BidiOrder, PdfLine, HyphenationEvent, 
//            IntHashtable, PdfFont, BaseFont, ArabicLigaturizer

public class BidiLine
{

    public BidiLine()
    {
        pieceSize = 256;
        text = new char[pieceSize];
        detailChunks = new PdfChunk[pieceSize];
        totalTextLength = 0;
        orderLevels = new byte[pieceSize];
        indexChars = new int[pieceSize];
        chunks = new ArrayList();
        indexChunk = 0;
        indexChunkChar = 0;
        currentChar = 0;
        storedText = new char[0];
        storedDetailChunks = new PdfChunk[0];
        storedTotalTextLength = 0;
        storedOrderLevels = new byte[0];
        storedIndexChars = new int[0];
        storedIndexChunk = 0;
        storedIndexChunkChar = 0;
        storedCurrentChar = 0;
    }

    public BidiLine(BidiLine bidiline)
    {
        pieceSize = 256;
        text = new char[pieceSize];
        detailChunks = new PdfChunk[pieceSize];
        totalTextLength = 0;
        orderLevels = new byte[pieceSize];
        indexChars = new int[pieceSize];
        chunks = new ArrayList();
        indexChunk = 0;
        indexChunkChar = 0;
        currentChar = 0;
        storedText = new char[0];
        storedDetailChunks = new PdfChunk[0];
        storedTotalTextLength = 0;
        storedOrderLevels = new byte[0];
        storedIndexChars = new int[0];
        storedIndexChunk = 0;
        storedIndexChunkChar = 0;
        storedCurrentChar = 0;
        runDirection = bidiline.runDirection;
        pieceSize = bidiline.pieceSize;
        text = (char[])bidiline.text.clone();
        detailChunks = (PdfChunk[])bidiline.detailChunks.clone();
        totalTextLength = bidiline.totalTextLength;
        orderLevels = (byte[])bidiline.orderLevels.clone();
        indexChars = (int[])bidiline.indexChars.clone();
        chunks = new ArrayList(bidiline.chunks);
        indexChunk = bidiline.indexChunk;
        indexChunkChar = bidiline.indexChunkChar;
        currentChar = bidiline.currentChar;
        storedRunDirection = bidiline.storedRunDirection;
        storedText = (char[])bidiline.storedText.clone();
        storedDetailChunks = (PdfChunk[])bidiline.storedDetailChunks.clone();
        storedTotalTextLength = bidiline.storedTotalTextLength;
        storedOrderLevels = (byte[])bidiline.storedOrderLevels.clone();
        storedIndexChars = (int[])bidiline.storedIndexChars.clone();
        storedIndexChunk = bidiline.storedIndexChunk;
        storedIndexChunkChar = bidiline.storedIndexChunkChar;
        storedCurrentChar = bidiline.storedCurrentChar;
        shortStore = bidiline.shortStore;
        arabicOptions = bidiline.arabicOptions;
    }

    public boolean isEmpty()
    {
        return currentChar >= totalTextLength && indexChunk >= chunks.size();
    }

    public void clearChunks()
    {
        chunks.clear();
        totalTextLength = 0;
        currentChar = 0;
    }

    public boolean getParagraph(int i)
    {
        runDirection = i;
        currentChar = 0;
        totalTextLength = 0;
        boolean flag = false;
        do
        {
            if(indexChunk >= chunks.size())
                break;
            PdfChunk pdfchunk = (PdfChunk)chunks.get(indexChunk);
            BaseFont basefont = pdfchunk.font().getFont();
            String s = pdfchunk.toString();
            int j = s.length();
            do
            {
                if(indexChunkChar >= j)
                    break;
                char c = s.charAt(indexChunkChar);
                char c1 = (char)basefont.getUnicodeEquivalent(c);
                if(c1 == '\r' || c1 == '\n')
                {
                    if(c1 == '\r' && indexChunkChar + 1 < j && s.charAt(indexChunkChar + 1) == '\n')
                        indexChunkChar++;
                    indexChunkChar++;
                    if(indexChunkChar >= j)
                    {
                        indexChunkChar = 0;
                        indexChunk++;
                    }
                    flag = true;
                    if(totalTextLength == 0)
                        detailChunks[0] = pdfchunk;
                    break;
                }
                addPiece(c, pdfchunk);
                indexChunkChar++;
            } while(true);
            if(flag)
                break;
            indexChunkChar = 0;
            indexChunk++;
        } while(true);
        if(totalTextLength == 0)
            return flag;
        totalTextLength = trimRight(0, totalTextLength - 1) + 1;
        if(totalTextLength == 0)
            return true;
        if(i == 2 || i == 3)
        {
            if(orderLevels.length < totalTextLength)
            {
                orderLevels = new byte[pieceSize];
                indexChars = new int[pieceSize];
            }
            ArabicLigaturizer.processNumbers(text, 0, totalTextLength, arabicOptions);
            BidiOrder bidiorder = new BidiOrder(text, 0, totalTextLength, (byte)(i != 3 ? 0 : 1));
            byte abyte0[] = bidiorder.getLevels();
            for(int k = 0; k < totalTextLength; k++)
            {
                orderLevels[k] = abyte0[k];
                indexChars[k] = k;
            }

            doArabicShapping();
            mirrorGlyphs();
        }
        totalTextLength = trimRightEx(0, totalTextLength - 1) + 1;
        return true;
    }

    public void addChunk(PdfChunk pdfchunk)
    {
        chunks.add(pdfchunk);
    }

    public void addChunks(ArrayList arraylist)
    {
        chunks.addAll(arraylist);
    }

    public void addPiece(char c, PdfChunk pdfchunk)
    {
        if(totalTextLength >= pieceSize)
        {
            char ac[] = text;
            PdfChunk apdfchunk[] = detailChunks;
            pieceSize *= 2;
            text = new char[pieceSize];
            detailChunks = new PdfChunk[pieceSize];
            System.arraycopy(ac, 0, text, 0, totalTextLength);
            System.arraycopy(apdfchunk, 0, detailChunks, 0, totalTextLength);
        }
        text[totalTextLength] = c;
        detailChunks[totalTextLength++] = pdfchunk;
    }

    public void save()
    {
        if(indexChunk > 0)
        {
            if(indexChunk >= chunks.size())
                chunks.clear();
            else
                for(indexChunk--; indexChunk >= 0; indexChunk--)
                    chunks.remove(indexChunk);

            indexChunk = 0;
        }
        storedRunDirection = runDirection;
        storedTotalTextLength = totalTextLength;
        storedIndexChunk = indexChunk;
        storedIndexChunkChar = indexChunkChar;
        storedCurrentChar = currentChar;
        shortStore = currentChar < totalTextLength;
        if(!shortStore)
        {
            if(storedText.length < totalTextLength)
            {
                storedText = new char[totalTextLength];
                storedDetailChunks = new PdfChunk[totalTextLength];
            }
            System.arraycopy(text, 0, storedText, 0, totalTextLength);
            System.arraycopy(detailChunks, 0, storedDetailChunks, 0, totalTextLength);
        }
        if(runDirection == 2 || runDirection == 3)
        {
            if(storedOrderLevels.length < totalTextLength)
            {
                storedOrderLevels = new byte[totalTextLength];
                storedIndexChars = new int[totalTextLength];
            }
            System.arraycopy(orderLevels, currentChar, storedOrderLevels, currentChar, totalTextLength - currentChar);
            System.arraycopy(indexChars, currentChar, storedIndexChars, currentChar, totalTextLength - currentChar);
        }
    }

    public void restore()
    {
        runDirection = storedRunDirection;
        totalTextLength = storedTotalTextLength;
        indexChunk = storedIndexChunk;
        indexChunkChar = storedIndexChunkChar;
        currentChar = storedCurrentChar;
        if(!shortStore)
        {
            System.arraycopy(storedText, 0, text, 0, totalTextLength);
            System.arraycopy(storedDetailChunks, 0, detailChunks, 0, totalTextLength);
        }
        if(runDirection == 2 || runDirection == 3)
        {
            System.arraycopy(storedOrderLevels, currentChar, orderLevels, currentChar, totalTextLength - currentChar);
            System.arraycopy(storedIndexChars, currentChar, indexChars, currentChar, totalTextLength - currentChar);
        }
    }

    public void mirrorGlyphs()
    {
        for(int i = 0; i < totalTextLength; i++)
        {
            if((orderLevels[i] & 1) != 1)
                continue;
            int j = mirrorChars.get(text[i]);
            if(j != 0)
                text[i] = (char)j;
        }

    }

    public void doArabicShapping()
    {
        int i = 0;
        int j = 0;
        do
        {
            if(i < totalTextLength)
            {
                char c = text[i];
                if(c < '\u0600' || c > '\u06FF')
                {
                    if(i != j)
                    {
                        text[j] = text[i];
                        detailChunks[j] = detailChunks[i];
                        orderLevels[j] = orderLevels[i];
                    }
                    i++;
                    j++;
                    continue;
                }
            }
            if(i >= totalTextLength)
            {
                totalTextLength = j;
                return;
            }
            int k = i;
            i++;
            do
            {
                if(i >= totalTextLength)
                    break;
                char c1 = text[i];
                if(c1 < '\u0600' || c1 > '\u06FF')
                    break;
                i++;
            } while(true);
            int l = i - k;
            int i1 = ArabicLigaturizer.arabic_shape(text, k, l, text, j, l, arabicOptions);
            if(k != j)
            {
                int j1 = 0;
                while(j1 < i1) 
                {
                    detailChunks[j] = detailChunks[k];
                    orderLevels[j++] = orderLevels[k++];
                    j1++;
                }
            } else
            {
                j += i1;
            }
        } while(true);
    }

    public PdfLine processLine(float f, float f1, int i, int j, int k)
    {
        arabicOptions = k;
        save();
        boolean flag = j == 3;
        if(currentChar >= totalTextLength)
        {
            boolean flag1 = getParagraph(j);
            if(!flag1)
                return null;
            if(totalTextLength == 0)
            {
                ArrayList arraylist = new ArrayList();
                PdfChunk pdfchunk = new PdfChunk("", detailChunks[0]);
                arraylist.add(pdfchunk);
                return new PdfLine(0.0F, 0.0F, 0.0F, i, true, arraylist, flag);
            }
        }
        float f2 = f1;
        int l = -1;
        if(currentChar != 0)
            currentChar = trimLeftEx(currentChar, totalTextLength - 1);
        int i1 = currentChar;
        boolean flag2 = false;
        Object obj = null;
        float f3 = 0.0F;
        PdfChunk pdfchunk2 = null;
        boolean flag3 = false;
        boolean flag5 = false;
        for(; currentChar < totalTextLength; currentChar++)
        {
            PdfChunk pdfchunk1 = detailChunks[currentChar];
            flag5 = Utilities.isSurrogatePair(text, currentChar);
            int j1;
            if(flag5)
                j1 = pdfchunk1.getUnicodeEquivalent(Utilities.convertToUtf32(text, currentChar));
            else
                j1 = pdfchunk1.getUnicodeEquivalent(text[currentChar]);
            if(PdfChunk.noPrint(j1))
                continue;
            float f4;
            if(flag5)
                f4 = pdfchunk1.getCharWidth(j1);
            else
                f4 = pdfchunk1.getCharWidth(text[currentChar]);
            boolean flag4 = pdfchunk1.isExtSplitCharacter(i1, currentChar, totalTextLength, text, detailChunks);
            if(flag4 && Character.isWhitespace((char)j1))
                l = currentChar;
            if(f1 - f4 < 0.0F)
                break;
            if(flag4)
                l = currentChar;
            f1 -= f4;
            pdfchunk2 = pdfchunk1;
            if(pdfchunk1.isTab())
            {
                Object aobj[] = (Object[])pdfchunk1.getAttribute("TAB");
                float f5 = ((Float)aobj[1]).floatValue();
                boolean flag6 = ((Boolean)aobj[2]).booleanValue();
                if(flag6 && f5 < f2 - f1)
                    return new PdfLine(0.0F, f2, f1, i, true, createArrayOfPdfChunks(i1, currentChar - 1), flag);
                detailChunks[currentChar].adjustLeft(f);
                f1 = f2 - f5;
            }
            if(flag5)
                currentChar++;
        }

        if(pdfchunk2 == null)
        {
            currentChar++;
            if(flag5)
                currentChar++;
            return new PdfLine(0.0F, f2, 0.0F, i, false, createArrayOfPdfChunks(currentChar - 1, currentChar - 1), flag);
        }
        if(currentChar >= totalTextLength)
            return new PdfLine(0.0F, f2, f1, i, true, createArrayOfPdfChunks(i1, totalTextLength - 1), flag);
        int k1 = trimRightEx(i1, currentChar - 1);
        if(k1 < i1)
            return new PdfLine(0.0F, f2, f1, i, false, createArrayOfPdfChunks(i1, currentChar - 1), flag);
        if(k1 == currentChar - 1)
        {
            HyphenationEvent hyphenationevent = (HyphenationEvent)pdfchunk2.getAttribute("HYPHENATION");
            if(hyphenationevent != null)
            {
                int ai[] = getWord(i1, k1);
                if(ai != null)
                {
                    float f6 = f1 + getWidth(ai[0], currentChar - 1);
                    String s = hyphenationevent.getHyphenatedWordPre(new String(text, ai[0], ai[1] - ai[0]), pdfchunk2.font().getFont(), pdfchunk2.font().size(), f6);
                    String s1 = hyphenationevent.getHyphenatedWordPost();
                    if(s.length() > 0)
                    {
                        PdfChunk pdfchunk3 = new PdfChunk(s, pdfchunk2);
                        currentChar = ai[1] - s1.length();
                        return new PdfLine(0.0F, f2, f6 - pdfchunk2.font().width(s), i, false, createArrayOfPdfChunks(i1, ai[0] - 1, pdfchunk3), flag);
                    }
                }
            }
        }
        if(l == -1 || l >= k1)
            return new PdfLine(0.0F, f2, f1 + getWidth(k1 + 1, currentChar - 1), i, false, createArrayOfPdfChunks(i1, k1), flag);
        currentChar = l + 1;
        k1 = trimRightEx(i1, l);
        if(k1 < i1)
            k1 = currentChar - 1;
        return new PdfLine(0.0F, f2, f2 - getWidth(i1, k1), i, false, createArrayOfPdfChunks(i1, k1), flag);
    }

    public float getWidth(int i, int j)
    {
        boolean flag = false;
        Object obj = null;
        float f = 0.0F;
        for(; i <= j; i++)
        {
            boolean flag1 = Utilities.isSurrogatePair(text, i);
            if(flag1)
            {
                f += detailChunks[i].getCharWidth(Utilities.convertToUtf32(text, i));
                i++;
                continue;
            }
            char c = text[i];
            PdfChunk pdfchunk = detailChunks[i];
            if(!PdfChunk.noPrint(pdfchunk.getUnicodeEquivalent(c)))
                f += detailChunks[i].getCharWidth(c);
        }

        return f;
    }

    public ArrayList createArrayOfPdfChunks(int i, int j)
    {
        return createArrayOfPdfChunks(i, j, null);
    }

    public ArrayList createArrayOfPdfChunks(int i, int j, PdfChunk pdfchunk)
    {
        boolean flag = runDirection == 2 || runDirection == 3;
        if(flag)
            reorder(i, j);
        ArrayList arraylist = new ArrayList();
        PdfChunk pdfchunk1 = detailChunks[i];
        Object obj = null;
        StringBuffer stringbuffer = new StringBuffer();
        boolean flag1 = false;
        for(; i <= j; i++)
        {
            int k = flag ? indexChars[i] : i;
            char c = text[k];
            PdfChunk pdfchunk2 = detailChunks[k];
            if(PdfChunk.noPrint(pdfchunk2.getUnicodeEquivalent(c)))
                continue;
            if(pdfchunk2.isImage() || pdfchunk2.isSeparator() || pdfchunk2.isTab())
            {
                if(stringbuffer.length() > 0)
                {
                    arraylist.add(new PdfChunk(stringbuffer.toString(), pdfchunk1));
                    stringbuffer = new StringBuffer();
                }
                arraylist.add(pdfchunk2);
                continue;
            }
            if(pdfchunk2 == pdfchunk1)
            {
                stringbuffer.append(c);
                continue;
            }
            if(stringbuffer.length() > 0)
            {
                arraylist.add(new PdfChunk(stringbuffer.toString(), pdfchunk1));
                stringbuffer = new StringBuffer();
            }
            if(!pdfchunk2.isImage() && !pdfchunk2.isSeparator() && !pdfchunk2.isTab())
                stringbuffer.append(c);
            pdfchunk1 = pdfchunk2;
        }

        if(stringbuffer.length() > 0)
            arraylist.add(new PdfChunk(stringbuffer.toString(), pdfchunk1));
        if(pdfchunk != null)
            arraylist.add(pdfchunk);
        return arraylist;
    }

    public int[] getWord(int i, int j)
    {
        int k = j;
        int l = j;
        for(; k < totalTextLength && Character.isLetter(text[k]); k++);
        if(k == j)
            return null;
        for(; l >= i && Character.isLetter(text[l]); l--);
        l++;
        return (new int[] {
            l, k
        });
    }

    public int trimRight(int i, int j)
    {
        int k = j;
        do
        {
            if(k < i)
                break;
            char c = (char)detailChunks[k].getUnicodeEquivalent(text[k]);
            if(!isWS(c))
                break;
            k--;
        } while(true);
        return k;
    }

    public int trimLeft(int i, int j)
    {
        int k = i;
        do
        {
            if(k > j)
                break;
            char c = (char)detailChunks[k].getUnicodeEquivalent(text[k]);
            if(!isWS(c))
                break;
            k++;
        } while(true);
        return k;
    }

    public int trimRightEx(int i, int j)
    {
        int k = j;
        boolean flag = false;
        do
        {
            if(k < i)
                break;
            char c = (char)detailChunks[k].getUnicodeEquivalent(text[k]);
            if(!isWS(c) && !PdfChunk.noPrint(c))
                break;
            k--;
        } while(true);
        return k;
    }

    public int trimLeftEx(int i, int j)
    {
        int k = i;
        boolean flag = false;
        do
        {
            if(k > j)
                break;
            char c = (char)detailChunks[k].getUnicodeEquivalent(text[k]);
            if(!isWS(c) && !PdfChunk.noPrint(c))
                break;
            k++;
        } while(true);
        return k;
    }

    public void reorder(int i, int j)
    {
        byte byte0 = orderLevels[i];
        byte byte1 = byte0;
        byte byte2 = byte0;
        byte byte3 = byte0;
        for(int k = i + 1; k <= j; k++)
        {
            byte byte4 = orderLevels[k];
            if(byte4 > byte0)
                byte0 = byte4;
            else
            if(byte4 < byte1)
                byte1 = byte4;
            byte2 &= byte4;
            byte3 |= byte4;
        }

        if((byte3 & 1) == 0)
            return;
        if((byte2 & 1) == 1)
        {
            flip(i, j + 1);
            return;
        }
label0:
        for(byte1 |= 1; byte0 >= byte1; byte0--)
            do
            {
                int l;
                for(l = i; l <= j && orderLevels[l] < byte0; l++);
                if(l > j)
                    continue label0;
                int i1;
                for(i1 = l + 1; i1 <= j && orderLevels[i1] >= byte0; i1++);
                flip(l, i1);
                l = i1 + 1;
            } while(true);

    }

    public void flip(int i, int j)
    {
        int k = (i + j) / 2;
        for(j--; i < k; j--)
        {
            int l = indexChars[i];
            indexChars[i] = indexChars[j];
            indexChars[j] = l;
            i++;
        }

    }

    public static boolean isWS(char c)
    {
        return c <= ' ';
    }

    protected int runDirection;
    protected int pieceSize;
    protected char text[];
    protected PdfChunk detailChunks[];
    protected int totalTextLength;
    protected byte orderLevels[];
    protected int indexChars[];
    protected ArrayList chunks;
    protected int indexChunk;
    protected int indexChunkChar;
    protected int currentChar;
    protected int storedRunDirection;
    protected char storedText[];
    protected PdfChunk storedDetailChunks[];
    protected int storedTotalTextLength;
    protected byte storedOrderLevels[];
    protected int storedIndexChars[];
    protected int storedIndexChunk;
    protected int storedIndexChunkChar;
    protected int storedCurrentChar;
    protected boolean shortStore;
    protected static final IntHashtable mirrorChars;
    protected int arabicOptions;

    static 
    {
        mirrorChars = new IntHashtable();
        mirrorChars.put(40, 41);
        mirrorChars.put(41, 40);
        mirrorChars.put(60, 62);
        mirrorChars.put(62, 60);
        mirrorChars.put(91, 93);
        mirrorChars.put(93, 91);
        mirrorChars.put(123, 125);
        mirrorChars.put(125, 123);
        mirrorChars.put(171, 187);
        mirrorChars.put(187, 171);
        mirrorChars.put(8249, 8250);
        mirrorChars.put(8250, 8249);
        mirrorChars.put(8261, 8262);
        mirrorChars.put(8262, 8261);
        mirrorChars.put(8317, 8318);
        mirrorChars.put(8318, 8317);
        mirrorChars.put(8333, 8334);
        mirrorChars.put(8334, 8333);
        mirrorChars.put(8712, 8715);
        mirrorChars.put(8713, 8716);
        mirrorChars.put(8714, 8717);
        mirrorChars.put(8715, 8712);
        mirrorChars.put(8716, 8713);
        mirrorChars.put(8717, 8714);
        mirrorChars.put(8725, 10741);
        mirrorChars.put(8764, 8765);
        mirrorChars.put(8765, 8764);
        mirrorChars.put(8771, 8909);
        mirrorChars.put(8786, 8787);
        mirrorChars.put(8787, 8786);
        mirrorChars.put(8788, 8789);
        mirrorChars.put(8789, 8788);
        mirrorChars.put(8804, 8805);
        mirrorChars.put(8805, 8804);
        mirrorChars.put(8806, 8807);
        mirrorChars.put(8807, 8806);
        mirrorChars.put(8808, 8809);
        mirrorChars.put(8809, 8808);
        mirrorChars.put(8810, 8811);
        mirrorChars.put(8811, 8810);
        mirrorChars.put(8814, 8815);
        mirrorChars.put(8815, 8814);
        mirrorChars.put(8816, 8817);
        mirrorChars.put(8817, 8816);
        mirrorChars.put(8818, 8819);
        mirrorChars.put(8819, 8818);
        mirrorChars.put(8820, 8821);
        mirrorChars.put(8821, 8820);
        mirrorChars.put(8822, 8823);
        mirrorChars.put(8823, 8822);
        mirrorChars.put(8824, 8825);
        mirrorChars.put(8825, 8824);
        mirrorChars.put(8826, 8827);
        mirrorChars.put(8827, 8826);
        mirrorChars.put(8828, 8829);
        mirrorChars.put(8829, 8828);
        mirrorChars.put(8830, 8831);
        mirrorChars.put(8831, 8830);
        mirrorChars.put(8832, 8833);
        mirrorChars.put(8833, 8832);
        mirrorChars.put(8834, 8835);
        mirrorChars.put(8835, 8834);
        mirrorChars.put(8836, 8837);
        mirrorChars.put(8837, 8836);
        mirrorChars.put(8838, 8839);
        mirrorChars.put(8839, 8838);
        mirrorChars.put(8840, 8841);
        mirrorChars.put(8841, 8840);
        mirrorChars.put(8842, 8843);
        mirrorChars.put(8843, 8842);
        mirrorChars.put(8847, 8848);
        mirrorChars.put(8848, 8847);
        mirrorChars.put(8849, 8850);
        mirrorChars.put(8850, 8849);
        mirrorChars.put(8856, 10680);
        mirrorChars.put(8866, 8867);
        mirrorChars.put(8867, 8866);
        mirrorChars.put(8870, 10974);
        mirrorChars.put(8872, 10980);
        mirrorChars.put(8873, 10979);
        mirrorChars.put(8875, 10981);
        mirrorChars.put(8880, 8881);
        mirrorChars.put(8881, 8880);
        mirrorChars.put(8882, 8883);
        mirrorChars.put(8883, 8882);
        mirrorChars.put(8884, 8885);
        mirrorChars.put(8885, 8884);
        mirrorChars.put(8886, 8887);
        mirrorChars.put(8887, 8886);
        mirrorChars.put(8905, 8906);
        mirrorChars.put(8906, 8905);
        mirrorChars.put(8907, 8908);
        mirrorChars.put(8908, 8907);
        mirrorChars.put(8909, 8771);
        mirrorChars.put(8912, 8913);
        mirrorChars.put(8913, 8912);
        mirrorChars.put(8918, 8919);
        mirrorChars.put(8919, 8918);
        mirrorChars.put(8920, 8921);
        mirrorChars.put(8921, 8920);
        mirrorChars.put(8922, 8923);
        mirrorChars.put(8923, 8922);
        mirrorChars.put(8924, 8925);
        mirrorChars.put(8925, 8924);
        mirrorChars.put(8926, 8927);
        mirrorChars.put(8927, 8926);
        mirrorChars.put(8928, 8929);
        mirrorChars.put(8929, 8928);
        mirrorChars.put(8930, 8931);
        mirrorChars.put(8931, 8930);
        mirrorChars.put(8932, 8933);
        mirrorChars.put(8933, 8932);
        mirrorChars.put(8934, 8935);
        mirrorChars.put(8935, 8934);
        mirrorChars.put(8936, 8937);
        mirrorChars.put(8937, 8936);
        mirrorChars.put(8938, 8939);
        mirrorChars.put(8939, 8938);
        mirrorChars.put(8940, 8941);
        mirrorChars.put(8941, 8940);
        mirrorChars.put(8944, 8945);
        mirrorChars.put(8945, 8944);
        mirrorChars.put(8946, 8954);
        mirrorChars.put(8947, 8955);
        mirrorChars.put(8948, 8956);
        mirrorChars.put(8950, 8957);
        mirrorChars.put(8951, 8958);
        mirrorChars.put(8954, 8946);
        mirrorChars.put(8955, 8947);
        mirrorChars.put(8956, 8948);
        mirrorChars.put(8957, 8950);
        mirrorChars.put(8958, 8951);
        mirrorChars.put(8968, 8969);
        mirrorChars.put(8969, 8968);
        mirrorChars.put(8970, 8971);
        mirrorChars.put(8971, 8970);
        mirrorChars.put(9001, 9002);
        mirrorChars.put(9002, 9001);
        mirrorChars.put(10088, 10089);
        mirrorChars.put(10089, 10088);
        mirrorChars.put(10090, 10091);
        mirrorChars.put(10091, 10090);
        mirrorChars.put(10092, 10093);
        mirrorChars.put(10093, 10092);
        mirrorChars.put(10094, 10095);
        mirrorChars.put(10095, 10094);
        mirrorChars.put(10096, 10097);
        mirrorChars.put(10097, 10096);
        mirrorChars.put(10098, 10099);
        mirrorChars.put(10099, 10098);
        mirrorChars.put(10100, 10101);
        mirrorChars.put(10101, 10100);
        mirrorChars.put(10197, 10198);
        mirrorChars.put(10198, 10197);
        mirrorChars.put(10205, 10206);
        mirrorChars.put(10206, 10205);
        mirrorChars.put(10210, 10211);
        mirrorChars.put(10211, 10210);
        mirrorChars.put(10212, 10213);
        mirrorChars.put(10213, 10212);
        mirrorChars.put(10214, 10215);
        mirrorChars.put(10215, 10214);
        mirrorChars.put(10216, 10217);
        mirrorChars.put(10217, 10216);
        mirrorChars.put(10218, 10219);
        mirrorChars.put(10219, 10218);
        mirrorChars.put(10627, 10628);
        mirrorChars.put(10628, 10627);
        mirrorChars.put(10629, 10630);
        mirrorChars.put(10630, 10629);
        mirrorChars.put(10631, 10632);
        mirrorChars.put(10632, 10631);
        mirrorChars.put(10633, 10634);
        mirrorChars.put(10634, 10633);
        mirrorChars.put(10635, 10636);
        mirrorChars.put(10636, 10635);
        mirrorChars.put(10637, 10640);
        mirrorChars.put(10638, 10639);
        mirrorChars.put(10639, 10638);
        mirrorChars.put(10640, 10637);
        mirrorChars.put(10641, 10642);
        mirrorChars.put(10642, 10641);
        mirrorChars.put(10643, 10644);
        mirrorChars.put(10644, 10643);
        mirrorChars.put(10645, 10646);
        mirrorChars.put(10646, 10645);
        mirrorChars.put(10647, 10648);
        mirrorChars.put(10648, 10647);
        mirrorChars.put(10680, 8856);
        mirrorChars.put(10688, 10689);
        mirrorChars.put(10689, 10688);
        mirrorChars.put(10692, 10693);
        mirrorChars.put(10693, 10692);
        mirrorChars.put(10703, 10704);
        mirrorChars.put(10704, 10703);
        mirrorChars.put(10705, 10706);
        mirrorChars.put(10706, 10705);
        mirrorChars.put(10708, 10709);
        mirrorChars.put(10709, 10708);
        mirrorChars.put(10712, 10713);
        mirrorChars.put(10713, 10712);
        mirrorChars.put(10714, 10715);
        mirrorChars.put(10715, 10714);
        mirrorChars.put(10741, 8725);
        mirrorChars.put(10744, 10745);
        mirrorChars.put(10745, 10744);
        mirrorChars.put(10748, 10749);
        mirrorChars.put(10749, 10748);
        mirrorChars.put(10795, 10796);
        mirrorChars.put(10796, 10795);
        mirrorChars.put(10797, 10796);
        mirrorChars.put(10798, 10797);
        mirrorChars.put(10804, 10805);
        mirrorChars.put(10805, 10804);
        mirrorChars.put(10812, 10813);
        mirrorChars.put(10813, 10812);
        mirrorChars.put(10852, 10853);
        mirrorChars.put(10853, 10852);
        mirrorChars.put(10873, 10874);
        mirrorChars.put(10874, 10873);
        mirrorChars.put(10877, 10878);
        mirrorChars.put(10878, 10877);
        mirrorChars.put(10879, 10880);
        mirrorChars.put(10880, 10879);
        mirrorChars.put(10881, 10882);
        mirrorChars.put(10882, 10881);
        mirrorChars.put(10883, 10884);
        mirrorChars.put(10884, 10883);
        mirrorChars.put(10891, 10892);
        mirrorChars.put(10892, 10891);
        mirrorChars.put(10897, 10898);
        mirrorChars.put(10898, 10897);
        mirrorChars.put(10899, 10900);
        mirrorChars.put(10900, 10899);
        mirrorChars.put(10901, 10902);
        mirrorChars.put(10902, 10901);
        mirrorChars.put(10903, 10904);
        mirrorChars.put(10904, 10903);
        mirrorChars.put(10905, 10906);
        mirrorChars.put(10906, 10905);
        mirrorChars.put(10907, 10908);
        mirrorChars.put(10908, 10907);
        mirrorChars.put(10913, 10914);
        mirrorChars.put(10914, 10913);
        mirrorChars.put(10918, 10919);
        mirrorChars.put(10919, 10918);
        mirrorChars.put(10920, 10921);
        mirrorChars.put(10921, 10920);
        mirrorChars.put(10922, 10923);
        mirrorChars.put(10923, 10922);
        mirrorChars.put(10924, 10925);
        mirrorChars.put(10925, 10924);
        mirrorChars.put(10927, 10928);
        mirrorChars.put(10928, 10927);
        mirrorChars.put(10931, 10932);
        mirrorChars.put(10932, 10931);
        mirrorChars.put(10939, 10940);
        mirrorChars.put(10940, 10939);
        mirrorChars.put(10941, 10942);
        mirrorChars.put(10942, 10941);
        mirrorChars.put(10943, 10944);
        mirrorChars.put(10944, 10943);
        mirrorChars.put(10945, 10946);
        mirrorChars.put(10946, 10945);
        mirrorChars.put(10947, 10948);
        mirrorChars.put(10948, 10947);
        mirrorChars.put(10949, 10950);
        mirrorChars.put(10950, 10949);
        mirrorChars.put(10957, 10958);
        mirrorChars.put(10958, 10957);
        mirrorChars.put(10959, 10960);
        mirrorChars.put(10960, 10959);
        mirrorChars.put(10961, 10962);
        mirrorChars.put(10962, 10961);
        mirrorChars.put(10963, 10964);
        mirrorChars.put(10964, 10963);
        mirrorChars.put(10965, 10966);
        mirrorChars.put(10966, 10965);
        mirrorChars.put(10974, 8870);
        mirrorChars.put(10979, 8873);
        mirrorChars.put(10980, 8872);
        mirrorChars.put(10981, 8875);
        mirrorChars.put(10988, 10989);
        mirrorChars.put(10989, 10988);
        mirrorChars.put(10999, 11000);
        mirrorChars.put(11000, 10999);
        mirrorChars.put(11001, 11002);
        mirrorChars.put(11002, 11001);
        mirrorChars.put(12296, 12297);
        mirrorChars.put(12297, 12296);
        mirrorChars.put(12298, 12299);
        mirrorChars.put(12299, 12298);
        mirrorChars.put(12300, 12301);
        mirrorChars.put(12301, 12300);
        mirrorChars.put(12302, 12303);
        mirrorChars.put(12303, 12302);
        mirrorChars.put(12304, 12305);
        mirrorChars.put(12305, 12304);
        mirrorChars.put(12308, 12309);
        mirrorChars.put(12309, 12308);
        mirrorChars.put(12310, 12311);
        mirrorChars.put(12311, 12310);
        mirrorChars.put(12312, 12313);
        mirrorChars.put(12313, 12312);
        mirrorChars.put(12314, 12315);
        mirrorChars.put(12315, 12314);
        mirrorChars.put(65288, 65289);
        mirrorChars.put(65289, 65288);
        mirrorChars.put(65308, 65310);
        mirrorChars.put(65310, 65308);
        mirrorChars.put(65339, 65341);
        mirrorChars.put(65341, 65339);
        mirrorChars.put(65371, 65373);
        mirrorChars.put(65373, 65371);
        mirrorChars.put(65375, 65376);
        mirrorChars.put(65376, 65375);
        mirrorChars.put(65378, 65379);
        mirrorChars.put(65379, 65378);
    }
}
