// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.pdf.draw.DrawInterface;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            BidiLine, PdfPTable, PdfChunk, PdfPCell, 
//            PdfFont, PdfPRow, PdfContentByte, PdfWriter, 
//            PdfLine, PdfDocument

public class ColumnText
{

    public ColumnText(PdfContentByte pdfcontentbyte)
    {
        runDirection = 0;
        alignment = 0;
        currentLeading = 16F;
        fixedLeading = 16F;
        multipliedLeading = 0.0F;
        indent = 0.0F;
        followingIndent = 0.0F;
        rightIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        rectangularWidth = -1F;
        rectangularMode = false;
        spaceCharRatio = 0.0F;
        lastWasNewline = true;
        firstLineYDone = false;
        arabicOptions = 0;
        composite = false;
        listIdx = 0;
        useAscender = false;
        adjustFirstLine = true;
        canvas = pdfcontentbyte;
    }

    public static ColumnText duplicate(ColumnText columntext)
    {
        ColumnText columntext1 = new ColumnText(null);
        columntext1.setACopy(columntext);
        return columntext1;
    }

    public ColumnText setACopy(ColumnText columntext)
    {
        setSimpleVars(columntext);
        if(columntext.bidiLine != null)
            bidiLine = new BidiLine(columntext.bidiLine);
        return this;
    }

    protected void setSimpleVars(ColumnText columntext)
    {
        maxY = columntext.maxY;
        minY = columntext.minY;
        alignment = columntext.alignment;
        leftWall = null;
        if(columntext.leftWall != null)
            leftWall = new ArrayList(columntext.leftWall);
        rightWall = null;
        if(columntext.rightWall != null)
            rightWall = new ArrayList(columntext.rightWall);
        yLine = columntext.yLine;
        currentLeading = columntext.currentLeading;
        fixedLeading = columntext.fixedLeading;
        multipliedLeading = columntext.multipliedLeading;
        canvas = columntext.canvas;
        canvases = columntext.canvases;
        lineStatus = columntext.lineStatus;
        indent = columntext.indent;
        followingIndent = columntext.followingIndent;
        rightIndent = columntext.rightIndent;
        extraParagraphSpace = columntext.extraParagraphSpace;
        rectangularWidth = columntext.rectangularWidth;
        rectangularMode = columntext.rectangularMode;
        spaceCharRatio = columntext.spaceCharRatio;
        lastWasNewline = columntext.lastWasNewline;
        linesWritten = columntext.linesWritten;
        arabicOptions = columntext.arabicOptions;
        runDirection = columntext.runDirection;
        descender = columntext.descender;
        composite = columntext.composite;
        splittedRow = columntext.splittedRow;
        if(columntext.composite)
        {
            compositeElements = new LinkedList(columntext.compositeElements);
            if(splittedRow)
            {
                PdfPTable pdfptable = (PdfPTable)compositeElements.getFirst();
                compositeElements.set(0, new PdfPTable(pdfptable));
            }
            if(columntext.compositeColumn != null)
                compositeColumn = duplicate(columntext.compositeColumn);
        }
        listIdx = columntext.listIdx;
        firstLineY = columntext.firstLineY;
        leftX = columntext.leftX;
        rightX = columntext.rightX;
        firstLineYDone = columntext.firstLineYDone;
        waitPhrase = columntext.waitPhrase;
        useAscender = columntext.useAscender;
        filledWidth = columntext.filledWidth;
        adjustFirstLine = columntext.adjustFirstLine;
    }

    private void addWaitingPhrase()
    {
        if(bidiLine == null && waitPhrase != null)
        {
            bidiLine = new BidiLine();
            for(Iterator iterator = waitPhrase.getChunks().iterator(); iterator.hasNext(); bidiLine.addChunk(new PdfChunk((Chunk)iterator.next(), null)));
            waitPhrase = null;
        }
    }

    public void addText(Phrase phrase)
    {
        if(phrase == null || composite)
            return;
        addWaitingPhrase();
        if(bidiLine == null)
        {
            waitPhrase = phrase;
            return;
        }
        for(Iterator iterator = phrase.getChunks().iterator(); iterator.hasNext(); bidiLine.addChunk(new PdfChunk((Chunk)iterator.next(), null)));
    }

    public void setText(Phrase phrase)
    {
        bidiLine = null;
        composite = false;
        compositeColumn = null;
        compositeElements = null;
        listIdx = 0;
        splittedRow = false;
        waitPhrase = phrase;
    }

    public void addText(Chunk chunk)
    {
        if(chunk == null || composite)
        {
            return;
        } else
        {
            addText(new Phrase(chunk));
            return;
        }
    }

    public void addElement(Element element)
    {
        if(element == null)
            return;
        if(element instanceof Image)
        {
            Image image = (Image)element;
            PdfPTable pdfptable = new PdfPTable(1);
            float f = image.getWidthPercentage();
            if(f == 0.0F)
            {
                pdfptable.setTotalWidth(image.getScaledWidth());
                pdfptable.setLockedWidth(true);
            } else
            {
                pdfptable.setWidthPercentage(f);
            }
            pdfptable.setSpacingAfter(image.getSpacingAfter());
            pdfptable.setSpacingBefore(image.getSpacingBefore());
            switch(image.getAlignment())
            {
            case 0: // '\0'
                pdfptable.setHorizontalAlignment(0);
                break;

            case 2: // '\002'
                pdfptable.setHorizontalAlignment(2);
                break;

            default:
                pdfptable.setHorizontalAlignment(1);
                break;
            }
            PdfPCell pdfpcell = new PdfPCell(image, true);
            pdfpcell.setPadding(0.0F);
            pdfpcell.setBorder(image.getBorder());
            pdfpcell.setBorderColor(image.getBorderColor());
            pdfpcell.setBorderWidth(image.getBorderWidth());
            pdfpcell.setBackgroundColor(image.getBackgroundColor());
            pdfptable.addCell(pdfpcell);
            element = pdfptable;
        }
        if(element.type() == 10)
            element = new Paragraph((Chunk)element);
        else
        if(element.type() == 11)
            element = new Paragraph((Phrase)element);
        if(element instanceof SimpleTable)
            try
            {
                element = ((SimpleTable)element).createPdfPTable();
            }
            catch(DocumentException documentexception)
            {
                throw new IllegalArgumentException("Element not allowed.");
            }
        else
        if(element.type() != 12 && element.type() != 14 && element.type() != 23 && element.type() != 55)
            throw new IllegalArgumentException("Element not allowed.");
        if(!composite)
        {
            composite = true;
            compositeElements = new LinkedList();
            bidiLine = null;
            waitPhrase = null;
        }
        compositeElements.add(element);
    }

    protected ArrayList convertColumn(float af[])
    {
        if(af.length < 4)
            throw new RuntimeException("No valid column line found.");
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i < af.length - 2; i += 2)
        {
            float f = af[i];
            float f1 = af[i + 1];
            float f2 = af[i + 2];
            float f3 = af[i + 3];
            if(f1 != f3)
            {
                float f4 = (f - f2) / (f1 - f3);
                float f5 = f - f4 * f1;
                float af1[] = new float[4];
                af1[0] = Math.min(f1, f3);
                af1[1] = Math.max(f1, f3);
                af1[2] = f4;
                af1[3] = f5;
                arraylist.add(af1);
                maxY = Math.max(maxY, af1[1]);
                minY = Math.min(minY, af1[0]);
            }
        }

        if(arraylist.isEmpty())
            throw new RuntimeException("No valid column line found.");
        else
            return arraylist;
    }

    protected float findLimitsPoint(ArrayList arraylist)
    {
        lineStatus = 0;
        if(yLine < minY || yLine > maxY)
        {
            lineStatus = 1;
            return 0.0F;
        }
        for(int i = 0; i < arraylist.size(); i++)
        {
            float af[] = (float[])arraylist.get(i);
            if(yLine >= af[0] && yLine <= af[1])
                return af[2] * yLine + af[3];
        }

        lineStatus = 2;
        return 0.0F;
    }

    protected float[] findLimitsOneLine()
    {
        float f = findLimitsPoint(leftWall);
        if(lineStatus == 1 || lineStatus == 2)
            return null;
        float f1 = findLimitsPoint(rightWall);
        if(lineStatus == 2)
            return null;
        else
            return (new float[] {
                f, f1
            });
    }

    protected float[] findLimitsTwoLines()
    {
        boolean flag = false;
        float af[];
        float af1[];
        do
            do
            {
                do
                {
                    if(flag && currentLeading == 0.0F)
                        return null;
                    flag = true;
                    af = findLimitsOneLine();
                    if(lineStatus == 1)
                        return null;
                    yLine -= currentLeading;
                } while(lineStatus == 2);
                af1 = findLimitsOneLine();
                if(lineStatus == 1)
                    return null;
                if(lineStatus != 2)
                    break;
                yLine -= currentLeading;
            } while(true);
        while(af[0] >= af1[1] || af1[0] >= af[1]);
        return (new float[] {
            af[0], af[1], af1[0], af1[1]
        });
    }

    public void setColumns(float af[], float af1[])
    {
        maxY = -1E+021F;
        minY = 1E+021F;
        rightWall = convertColumn(af1);
        leftWall = convertColumn(af);
        rectangularWidth = -1F;
        rectangularMode = false;
    }

    public void setSimpleColumn(Phrase phrase, float f, float f1, float f2, float f3, float f4, int i)
    {
        addText(phrase);
        setSimpleColumn(f, f1, f2, f3, f4, i);
    }

    public void setSimpleColumn(float f, float f1, float f2, float f3, float f4, int i)
    {
        setLeading(f4);
        alignment = i;
        setSimpleColumn(f, f1, f2, f3);
    }

    public void setSimpleColumn(float f, float f1, float f2, float f3)
    {
        leftX = Math.min(f, f2);
        maxY = Math.max(f1, f3);
        minY = Math.min(f1, f3);
        rightX = Math.max(f, f2);
        yLine = maxY;
        rectangularWidth = rightX - leftX;
        if(rectangularWidth < 0.0F)
            rectangularWidth = 0.0F;
        rectangularMode = true;
    }

    public void setLeading(float f)
    {
        fixedLeading = f;
        multipliedLeading = 0.0F;
    }

    public void setLeading(float f, float f1)
    {
        fixedLeading = f;
        multipliedLeading = f1;
    }

    public float getLeading()
    {
        return fixedLeading;
    }

    public float getMultipliedLeading()
    {
        return multipliedLeading;
    }

    public void setYLine(float f)
    {
        yLine = f;
    }

    public float getYLine()
    {
        return yLine;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public void setIndent(float f)
    {
        indent = f;
        lastWasNewline = true;
    }

    public float getIndent()
    {
        return indent;
    }

    public void setFollowingIndent(float f)
    {
        followingIndent = f;
        lastWasNewline = true;
    }

    public float getFollowingIndent()
    {
        return followingIndent;
    }

    public void setRightIndent(float f)
    {
        rightIndent = f;
        lastWasNewline = true;
    }

    public float getRightIndent()
    {
        return rightIndent;
    }

    public int go()
        throws DocumentException
    {
        return go(false);
    }

    public int go(boolean flag)
        throws DocumentException
    {
        if(composite)
            return goComposite(flag);
        addWaitingPhrase();
        if(bidiLine == null)
            return 1;
        descender = 0.0F;
        linesWritten = 0;
        boolean flag1 = false;
        float f = spaceCharRatio;
        Object aobj[] = new Object[2];
        Object obj = null;
        Float float1 = new Float(0.0F);
        aobj[1] = float1;
        PdfDocument pdfdocument = null;
        PdfContentByte pdfcontentbyte = null;
        PdfContentByte pdfcontentbyte1 = null;
        firstLineY = (0.0F / 0.0F);
        int i = 1;
        if(runDirection != 0)
            i = runDirection;
        if(canvas != null)
        {
            pdfcontentbyte = canvas;
            pdfdocument = canvas.getPdfDocument();
            pdfcontentbyte1 = canvas.getDuplicate();
        } else
        if(!flag)
            throw new NullPointerException("ColumnText.go with simulate==false and text==null.");
        if(!flag)
            if(f == 0.0F)
                f = pdfcontentbyte1.getPdfWriter().getSpaceCharRatio();
            else
            if(f < 0.001F)
                f = 0.001F;
        float f1 = 0.0F;
        int j = 0;
        do
        {
            float f2 = lastWasNewline ? indent : followingIndent;
            PdfLine pdfline;
            float f3;
            if(rectangularMode)
            {
                if(rectangularWidth <= f2 + rightIndent)
                {
                    j = 2;
                    if(bidiLine.isEmpty())
                        j |= 1;
                    break;
                }
                if(bidiLine.isEmpty())
                {
                    j = 1;
                    break;
                }
                pdfline = bidiLine.processLine(leftX, rectangularWidth - f2 - rightIndent, alignment, i, arabicOptions);
                if(pdfline == null)
                {
                    j = 1;
                    break;
                }
                float af[] = pdfline.getMaxSize();
                if(isUseAscender() && Float.isNaN(firstLineY))
                    currentLeading = pdfline.getAscender();
                else
                    currentLeading = Math.max(fixedLeading + af[0] * multipliedLeading, af[1]);
                if(yLine > maxY || yLine - currentLeading < minY)
                {
                    j = 2;
                    bidiLine.restore();
                    break;
                }
                yLine -= currentLeading;
                if(!flag && !flag1)
                {
                    pdfcontentbyte1.beginText();
                    flag1 = true;
                }
                if(Float.isNaN(firstLineY))
                    firstLineY = yLine;
                updateFilledWidth(rectangularWidth - pdfline.widthLeft());
                f3 = leftX;
            } else
            {
                float f4 = yLine;
                float af1[] = findLimitsTwoLines();
                if(af1 == null)
                {
                    j = 2;
                    if(bidiLine.isEmpty())
                        j |= 1;
                    yLine = f4;
                    break;
                }
                if(bidiLine.isEmpty())
                {
                    j = 1;
                    yLine = f4;
                    break;
                }
                f3 = Math.max(af1[0], af1[2]);
                float f5 = Math.min(af1[1], af1[3]);
                if(f5 - f3 <= f2 + rightIndent)
                    continue;
                if(!flag && !flag1)
                {
                    pdfcontentbyte1.beginText();
                    flag1 = true;
                }
                pdfline = bidiLine.processLine(f3, f5 - f3 - f2 - rightIndent, alignment, i, arabicOptions);
                if(pdfline == null)
                {
                    j = 1;
                    yLine = f4;
                    break;
                }
            }
            if(!flag)
            {
                aobj[0] = obj;
                pdfcontentbyte1.setTextMatrix(f3 + (pdfline.isRTL() ? rightIndent : f2) + pdfline.indentLeft(), yLine);
                pdfdocument.writeLineToContent(pdfline, pdfcontentbyte1, pdfcontentbyte, aobj, f);
                obj = (PdfFont)aobj[0];
            }
            lastWasNewline = pdfline.isNewlineSplit();
            yLine -= pdfline.isNewlineSplit() ? extraParagraphSpace : 0.0F;
            linesWritten++;
            descender = pdfline.getDescender();
        } while(true);
        if(flag1)
        {
            pdfcontentbyte1.endText();
            canvas.add(pdfcontentbyte1);
        }
        return j;
    }

    public float getExtraParagraphSpace()
    {
        return extraParagraphSpace;
    }

    public void setExtraParagraphSpace(float f)
    {
        extraParagraphSpace = f;
    }

    public void clearChunks()
    {
        if(bidiLine != null)
            bidiLine.clearChunks();
    }

    public float getSpaceCharRatio()
    {
        return spaceCharRatio;
    }

    public void setSpaceCharRatio(float f)
    {
        spaceCharRatio = f;
    }

    public void setRunDirection(int i)
    {
        if(i < 0 || i > 3)
        {
            throw new RuntimeException("Invalid run direction: " + i);
        } else
        {
            runDirection = i;
            return;
        }
    }

    public int getRunDirection()
    {
        return runDirection;
    }

    public int getLinesWritten()
    {
        return linesWritten;
    }

    public int getArabicOptions()
    {
        return arabicOptions;
    }

    public void setArabicOptions(int i)
    {
        arabicOptions = i;
    }

    public float getDescender()
    {
        return descender;
    }

    public static float getWidth(Phrase phrase, int i, int j)
    {
        ColumnText columntext = new ColumnText(null);
        columntext.addText(phrase);
        columntext.addWaitingPhrase();
        PdfLine pdfline = columntext.bidiLine.processLine(0.0F, 20000F, 0, i, j);
        if(pdfline == null)
            return 0.0F;
        else
            return 20000F - pdfline.widthLeft();
    }

    public static float getWidth(Phrase phrase)
    {
        return getWidth(phrase, 1, 0);
    }

    public static void showTextAligned(PdfContentByte pdfcontentbyte, int i, Phrase phrase, float f, float f1, float f2, int j, int k)
    {
        if(i != 0 && i != 1 && i != 2)
            i = 0;
        pdfcontentbyte.saveState();
        ColumnText columntext = new ColumnText(pdfcontentbyte);
        float f3 = -1F;
        float f4 = 2.0F;
        float f5;
        float f6;
        switch(i)
        {
        case 0: // '\0'
            f5 = 0.0F;
            f6 = 20000F;
            break;

        case 2: // '\002'
            f5 = -20000F;
            f6 = 0.0F;
            break;

        default:
            f5 = -20000F;
            f6 = 20000F;
            break;
        }
        if(f2 == 0.0F)
        {
            f5 += f;
            f3 += f1;
            f6 += f;
            f4 += f1;
        } else
        {
            double d = ((double)f2 * 3.1415926535897931D) / 180D;
            float f7 = (float)Math.cos(d);
            float f8 = (float)Math.sin(d);
            pdfcontentbyte.concatCTM(f7, f8, -f8, f7, f, f1);
        }
        columntext.setSimpleColumn(phrase, f5, f3, f6, f4, 2.0F, i);
        if(j == 3)
            if(i == 0)
                i = 2;
            else
            if(i == 2)
                i = 0;
        columntext.setAlignment(i);
        columntext.setArabicOptions(k);
        columntext.setRunDirection(j);
        try
        {
            columntext.go();
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
        pdfcontentbyte.restoreState();
    }

    public static void showTextAligned(PdfContentByte pdfcontentbyte, int i, Phrase phrase, float f, float f1, float f2)
    {
        showTextAligned(pdfcontentbyte, i, phrase, f, f1, f2, 1, 0);
    }

    protected int goComposite(boolean flag)
        throws DocumentException
    {
        if(!rectangularMode)
            throw new DocumentException("Irregular columns are not supported in composite mode.");
        linesWritten = 0;
        descender = 0.0F;
        boolean flag1 = adjustFirstLine;
label0:
        do
        {
            if(compositeElements.isEmpty())
                return 1;
            Element element = (Element)compositeElements.getFirst();
            if(element.type() == 12)
            {
                Paragraph paragraph = (Paragraph)element;
                int i = 0;
                for(int j = 0; j < 2; j++)
                {
                    float f2 = yLine;
                    boolean flag2 = false;
                    if(compositeColumn == null)
                    {
                        compositeColumn = new ColumnText(canvas);
                        compositeColumn.setUseAscender(flag1 ? useAscender : false);
                        compositeColumn.setAlignment(paragraph.getAlignment());
                        compositeColumn.setIndent(paragraph.getIndentationLeft() + paragraph.getFirstLineIndent());
                        compositeColumn.setExtraParagraphSpace(paragraph.getExtraParagraphSpace());
                        compositeColumn.setFollowingIndent(paragraph.getIndentationLeft());
                        compositeColumn.setRightIndent(paragraph.getIndentationRight());
                        compositeColumn.setLeading(paragraph.getLeading(), paragraph.getMultipliedLeading());
                        compositeColumn.setRunDirection(runDirection);
                        compositeColumn.setArabicOptions(arabicOptions);
                        compositeColumn.setSpaceCharRatio(spaceCharRatio);
                        compositeColumn.addText(paragraph);
                        if(!flag1)
                            yLine -= paragraph.getSpacingBefore();
                        flag2 = true;
                    }
                    compositeColumn.leftX = leftX;
                    compositeColumn.rightX = rightX;
                    compositeColumn.yLine = yLine;
                    compositeColumn.rectangularWidth = rectangularWidth;
                    compositeColumn.rectangularMode = rectangularMode;
                    compositeColumn.minY = minY;
                    compositeColumn.maxY = maxY;
                    boolean flag3 = paragraph.getKeepTogether() && flag2 && !flag1;
                    i = compositeColumn.go(flag || flag3 && j == 0);
                    updateFilledWidth(compositeColumn.filledWidth);
                    if((i & 1) == 0 && flag3)
                    {
                        compositeColumn = null;
                        yLine = f2;
                        return 2;
                    }
                    if(flag || !flag3)
                        break;
                    if(j == 0)
                    {
                        compositeColumn = null;
                        yLine = f2;
                    }
                }

                flag1 = false;
                yLine = compositeColumn.yLine;
                linesWritten += compositeColumn.linesWritten;
                descender = compositeColumn.descender;
                if((i & 1) != 0)
                {
                    compositeColumn = null;
                    compositeElements.removeFirst();
                    yLine -= paragraph.getSpacingAfter();
                }
                if((i & 2) != 0)
                    return 2;
                continue;
            }
            if(element.type() == 14)
            {
                List list = (List)element;
                ArrayList arraylist = list.getItems();
                ListItem listitem = null;
                float f3 = list.getIndentationLeft();
                int k = 0;
                Stack stack = new Stack();
                for(int i1 = 0; i1 < arraylist.size(); i1++)
                {
                    Object obj = arraylist.get(i1);
                    if(obj instanceof ListItem)
                    {
                        if(k == listIdx)
                        {
                            listitem = (ListItem)obj;
                            break;
                        }
                        k++;
                    } else
                    if(obj instanceof List)
                    {
                        stack.push(((Object) (new Object[] {
                            list, new Integer(i1), new Float(f3)
                        })));
                        list = (List)obj;
                        arraylist = list.getItems();
                        f3 += list.getIndentationLeft();
                        i1 = -1;
                        continue;
                    }
                    if(i1 == arraylist.size() - 1 && !stack.isEmpty())
                    {
                        Object aobj[] = (Object[])stack.pop();
                        list = (List)aobj[0];
                        arraylist = list.getItems();
                        i1 = ((Integer)aobj[1]).intValue();
                        f3 = ((Float)aobj[2]).floatValue();
                    }
                }

                int j1 = 0;
                for(int l1 = 0; l1 < 2; l1++)
                {
                    float f6 = yLine;
                    boolean flag4 = false;
                    if(compositeColumn == null)
                    {
                        if(listitem == null)
                        {
                            listIdx = 0;
                            compositeElements.removeFirst();
                            continue label0;
                        }
                        compositeColumn = new ColumnText(canvas);
                        compositeColumn.setUseAscender(flag1 ? useAscender : false);
                        compositeColumn.setAlignment(listitem.getAlignment());
                        compositeColumn.setIndent(listitem.getIndentationLeft() + f3 + listitem.getFirstLineIndent());
                        compositeColumn.setExtraParagraphSpace(listitem.getExtraParagraphSpace());
                        compositeColumn.setFollowingIndent(compositeColumn.getIndent());
                        compositeColumn.setRightIndent(listitem.getIndentationRight() + list.getIndentationRight());
                        compositeColumn.setLeading(listitem.getLeading(), listitem.getMultipliedLeading());
                        compositeColumn.setRunDirection(runDirection);
                        compositeColumn.setArabicOptions(arabicOptions);
                        compositeColumn.setSpaceCharRatio(spaceCharRatio);
                        compositeColumn.addText(listitem);
                        if(!flag1)
                            yLine -= listitem.getSpacingBefore();
                        flag4 = true;
                    }
                    compositeColumn.leftX = leftX;
                    compositeColumn.rightX = rightX;
                    compositeColumn.yLine = yLine;
                    compositeColumn.rectangularWidth = rectangularWidth;
                    compositeColumn.rectangularMode = rectangularMode;
                    compositeColumn.minY = minY;
                    compositeColumn.maxY = maxY;
                    boolean flag5 = listitem.getKeepTogether() && flag4 && !flag1;
                    j1 = compositeColumn.go(flag || flag5 && l1 == 0);
                    updateFilledWidth(compositeColumn.filledWidth);
                    if((j1 & 1) == 0 && flag5)
                    {
                        compositeColumn = null;
                        yLine = f6;
                        return 2;
                    }
                    if(flag || !flag5)
                        break;
                    if(l1 == 0)
                    {
                        compositeColumn = null;
                        yLine = f6;
                    }
                }

                flag1 = false;
                yLine = compositeColumn.yLine;
                linesWritten += compositeColumn.linesWritten;
                descender = compositeColumn.descender;
                if(!Float.isNaN(compositeColumn.firstLineY) && !compositeColumn.firstLineYDone)
                {
                    if(!flag)
                        showTextAligned(canvas, 0, new Phrase(listitem.getListSymbol()), compositeColumn.leftX + f3, compositeColumn.firstLineY, 0.0F);
                    compositeColumn.firstLineYDone = true;
                }
                if((j1 & 1) != 0)
                {
                    compositeColumn = null;
                    listIdx++;
                    yLine -= listitem.getSpacingAfter();
                }
                if((j1 & 2) != 0)
                    return 2;
                continue;
            }
            if(element.type() == 23)
            {
                if(yLine < minY || yLine > maxY)
                    return 2;
                PdfPTable pdfptable = (PdfPTable)element;
                if(pdfptable.size() <= pdfptable.getHeaderRows())
                {
                    compositeElements.removeFirst();
                    continue;
                }
                float f = yLine;
                if(!flag1 && listIdx == 0)
                    f -= pdfptable.spacingBefore();
                float f1 = f;
                if(f < minY || f > maxY)
                    return 2;
                currentLeading = 0.0F;
                float f4 = leftX;
                float f5;
                if(pdfptable.isLockedWidth())
                {
                    f5 = pdfptable.getTotalWidth();
                    updateFilledWidth(f5);
                } else
                {
                    f5 = (rectangularWidth * pdfptable.getWidthPercentage()) / 100F;
                    pdfptable.setTotalWidth(f5);
                }
                int l = pdfptable.getHeaderRows();
                int k1 = pdfptable.getFooterRows();
                if(k1 > l)
                    k1 = l;
                int i2 = l - k1;
                float f7 = pdfptable.getHeaderHeight();
                float f8 = pdfptable.getFooterHeight();
                boolean flag6 = !flag1 && pdfptable.isSkipFirstHeader() && listIdx <= l;
                if(!flag6)
                {
                    f -= f7;
                    if(f < minY || f > maxY)
                    {
                        if(flag1)
                            compositeElements.removeFirst();
                        else
                            return 2;
                        continue;
                    }
                }
                if(listIdx < l)
                    listIdx = l;
                if(!pdfptable.isComplete())
                    f -= f8;
                int j2 = listIdx;
                do
                {
                    if(j2 >= pdfptable.size())
                        break;
                    float f9 = pdfptable.getRowHeight(j2);
                    if(f - f9 < minY)
                        break;
                    f -= f9;
                    j2++;
                } while(true);
                if(!pdfptable.isComplete())
                    f += f8;
                if(j2 < pdfptable.size())
                    if(pdfptable.isSplitRows() && (!pdfptable.isSplitLate() || j2 == listIdx && flag1))
                    {
                        if(!splittedRow)
                        {
                            splittedRow = true;
                            pdfptable = new PdfPTable(pdfptable);
                            compositeElements.set(0, pdfptable);
                            ArrayList arraylist1 = pdfptable.getRows();
                            for(int k2 = l; k2 < listIdx; k2++)
                                arraylist1.set(k2, null);

                        }
                        float f10 = f - minY;
                        PdfPRow pdfprow = pdfptable.getRow(j2).splitRow(f10);
                        if(pdfprow == null)
                        {
                            if(j2 == listIdx)
                                return 2;
                        } else
                        {
                            f = minY;
                            pdfptable.getRows().add(++j2, pdfprow);
                        }
                    } else
                    {
                        if(!pdfptable.isSplitRows() && j2 == listIdx && flag1)
                        {
                            compositeElements.removeFirst();
                            splittedRow = false;
                            continue;
                        }
                        if(j2 == listIdx && !flag1 && (!pdfptable.isSplitRows() || pdfptable.isSplitLate()) && (pdfptable.getFooterRows() == 0 || pdfptable.isComplete()))
                            return 2;
                    }
                flag1 = false;
                if(!flag)
                {
                    switch(pdfptable.getHorizontalAlignment())
                    {
                    case 2: // '\002'
                        f4 += rectangularWidth - f5;
                        break;

                    default:
                        f4 += (rectangularWidth - f5) / 2.0F;
                        break;

                    case 0: // '\0'
                        break;
                    }
                    PdfPTable pdfptable1 = PdfPTable.shallowCopy(pdfptable);
                    ArrayList arraylist3 = pdfptable.getRows();
                    ArrayList arraylist4 = pdfptable1.getRows();
                    if(!flag6)
                    {
                        for(int i3 = 0; i3 < i2; i3++)
                        {
                            PdfPRow pdfprow1 = (PdfPRow)arraylist3.get(i3);
                            arraylist4.add(pdfprow1);
                        }

                    } else
                    {
                        pdfptable1.setHeaderRows(k1);
                    }
                    for(int j3 = listIdx; j3 < j2; j3++)
                        arraylist4.add(arraylist3.get(j3));

                    if(j2 < pdfptable.size())
                        pdfptable1.setComplete(true);
                    for(int k3 = 0; k3 < k1 && pdfptable1.isComplete(); k3++)
                        arraylist4.add(arraylist3.get(k3 + i2));

                    float f11 = 0.0F;
                    if(pdfptable.isExtendLastRow())
                    {
                        PdfPRow pdfprow2 = (PdfPRow)arraylist4.get(arraylist4.size() - 1 - k1);
                        f11 = pdfprow2.getMaxHeights();
                        pdfprow2.setMaxHeights((f - minY) + f11);
                        f = minY;
                    }
                    if(canvases != null)
                        pdfptable1.writeSelectedRows(0, -1, f4, f1, canvases);
                    else
                        pdfptable1.writeSelectedRows(0, -1, f4, f1, canvas);
                    if(pdfptable.isExtendLastRow())
                    {
                        PdfPRow pdfprow3 = (PdfPRow)arraylist4.get(arraylist4.size() - 1 - k1);
                        pdfprow3.setMaxHeights(f11);
                    }
                } else
                if(pdfptable.isExtendLastRow() && minY > -1.073742E+009F)
                    f = minY;
                yLine = f;
                if(!flag6 && !pdfptable.isComplete())
                    yLine += f8;
                if(j2 >= pdfptable.size())
                {
                    yLine -= pdfptable.spacingAfter();
                    compositeElements.removeFirst();
                    splittedRow = false;
                    listIdx = 0;
                } else
                {
                    if(splittedRow)
                    {
                        ArrayList arraylist2 = pdfptable.getRows();
                        for(int l2 = listIdx; l2 < j2; l2++)
                            arraylist2.set(l2, null);

                    }
                    listIdx = j2;
                    return 2;
                }
            } else
            if(element.type() == 55)
            {
                if(!flag)
                {
                    DrawInterface drawinterface = (DrawInterface)element;
                    drawinterface.draw(canvas, leftX, minY, rightX, maxY, yLine);
                }
                compositeElements.removeFirst();
            } else
            {
                compositeElements.removeFirst();
            }
        } while(true);
    }

    public PdfContentByte getCanvas()
    {
        return canvas;
    }

    public void setCanvas(PdfContentByte pdfcontentbyte)
    {
        canvas = pdfcontentbyte;
        canvases = null;
        if(compositeColumn != null)
            compositeColumn.setCanvas(pdfcontentbyte);
    }

    public void setCanvases(PdfContentByte apdfcontentbyte[])
    {
        canvases = apdfcontentbyte;
        canvas = apdfcontentbyte[3];
        if(compositeColumn != null)
            compositeColumn.setCanvases(apdfcontentbyte);
    }

    public PdfContentByte[] getCanvases()
    {
        return canvases;
    }

    public boolean zeroHeightElement()
    {
        return composite && !compositeElements.isEmpty() && ((Element)compositeElements.getFirst()).type() == 55;
    }

    public boolean isUseAscender()
    {
        return useAscender;
    }

    public void setUseAscender(boolean flag)
    {
        useAscender = flag;
    }

    public static boolean hasMoreText(int i)
    {
        return (i & 1) == 0;
    }

    public float getFilledWidth()
    {
        return filledWidth;
    }

    public void setFilledWidth(float f)
    {
        filledWidth = f;
    }

    public void updateFilledWidth(float f)
    {
        if(f > filledWidth)
            filledWidth = f;
    }

    public boolean isAdjustFirstLine()
    {
        return adjustFirstLine;
    }

    public void setAdjustFirstLine(boolean flag)
    {
        adjustFirstLine = flag;
    }

    public static final int AR_NOVOWEL = 1;
    public static final int AR_COMPOSEDTASHKEEL = 4;
    public static final int AR_LIG = 8;
    public static final int DIGITS_EN2AN = 32;
    public static final int DIGITS_AN2EN = 64;
    public static final int DIGITS_EN2AN_INIT_LR = 96;
    public static final int DIGITS_EN2AN_INIT_AL = 128;
    public static final int DIGIT_TYPE_AN = 0;
    public static final int DIGIT_TYPE_AN_EXTENDED = 256;
    protected int runDirection;
    public static final float GLOBAL_SPACE_CHAR_RATIO = 0F;
    public static final int START_COLUMN = 0;
    public static final int NO_MORE_TEXT = 1;
    public static final int NO_MORE_COLUMN = 2;
    protected static final int LINE_STATUS_OK = 0;
    protected static final int LINE_STATUS_OFFLIMITS = 1;
    protected static final int LINE_STATUS_NOLINE = 2;
    protected float maxY;
    protected float minY;
    protected float leftX;
    protected float rightX;
    protected int alignment;
    protected ArrayList leftWall;
    protected ArrayList rightWall;
    protected BidiLine bidiLine;
    protected float yLine;
    protected float currentLeading;
    protected float fixedLeading;
    protected float multipliedLeading;
    protected PdfContentByte canvas;
    protected PdfContentByte canvases[];
    protected int lineStatus;
    protected float indent;
    protected float followingIndent;
    protected float rightIndent;
    protected float extraParagraphSpace;
    protected float rectangularWidth;
    protected boolean rectangularMode;
    private float spaceCharRatio;
    private boolean lastWasNewline;
    private int linesWritten;
    private float firstLineY;
    private boolean firstLineYDone;
    private int arabicOptions;
    protected float descender;
    protected boolean composite;
    protected ColumnText compositeColumn;
    protected LinkedList compositeElements;
    protected int listIdx;
    private boolean splittedRow;
    protected Phrase waitPhrase;
    private boolean useAscender;
    private float filledWidth;
    private boolean adjustFirstLine;
}
