// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec.wmf;

import com.lowagie.text.pdf.PdfContentByte;
import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Stack;

// Referenced classes of package com.lowagie.text.pdf.codec.wmf:
//            MetaPen, MetaBrush, MetaFont, MetaObject

public class MetaState
{

    public MetaState()
    {
        currentBackgroundColor = Color.white;
        currentTextColor = Color.black;
        backgroundMode = 2;
        polyFillMode = 1;
        lineJoin = 1;
        savedStates = new Stack();
        MetaObjects = new ArrayList();
        currentPoint = new Point(0, 0);
        currentPen = new MetaPen();
        currentBrush = new MetaBrush();
        currentFont = new MetaFont();
    }

    public MetaState(MetaState metastate)
    {
        currentBackgroundColor = Color.white;
        currentTextColor = Color.black;
        backgroundMode = 2;
        polyFillMode = 1;
        lineJoin = 1;
        setMetaState(metastate);
    }

    public void setMetaState(MetaState metastate)
    {
        savedStates = metastate.savedStates;
        MetaObjects = metastate.MetaObjects;
        currentPoint = metastate.currentPoint;
        currentPen = metastate.currentPen;
        currentBrush = metastate.currentBrush;
        currentFont = metastate.currentFont;
        currentBackgroundColor = metastate.currentBackgroundColor;
        currentTextColor = metastate.currentTextColor;
        backgroundMode = metastate.backgroundMode;
        polyFillMode = metastate.polyFillMode;
        textAlign = metastate.textAlign;
        lineJoin = metastate.lineJoin;
        offsetWx = metastate.offsetWx;
        offsetWy = metastate.offsetWy;
        extentWx = metastate.extentWx;
        extentWy = metastate.extentWy;
        scalingX = metastate.scalingX;
        scalingY = metastate.scalingY;
    }

    public void addMetaObject(MetaObject metaobject)
    {
        for(int i = 0; i < MetaObjects.size(); i++)
            if(MetaObjects.get(i) == null)
            {
                MetaObjects.set(i, metaobject);
                return;
            }

        MetaObjects.add(metaobject);
    }

    public void selectMetaObject(int i, PdfContentByte pdfcontentbyte)
    {
        MetaObject metaobject = (MetaObject)MetaObjects.get(i);
        if(metaobject == null)
            return;
        switch(metaobject.getType())
        {
        default:
            break;

        case 2: // '\002'
            currentBrush = (MetaBrush)metaobject;
            int j = currentBrush.getStyle();
            if(j == 0)
            {
                Color color = currentBrush.getColor();
                pdfcontentbyte.setColorFill(color);
            } else
            if(j == 2)
            {
                Color color1 = currentBackgroundColor;
                pdfcontentbyte.setColorFill(color1);
            }
            break;

        case 1: // '\001'
            currentPen = (MetaPen)metaobject;
            int k = currentPen.getStyle();
            if(k == 5)
                break;
            Color color2 = currentPen.getColor();
            pdfcontentbyte.setColorStroke(color2);
            pdfcontentbyte.setLineWidth(Math.abs(((float)currentPen.getPenWidth() * scalingX) / (float)extentWx));
            switch(k)
            {
            case 1: // '\001'
                pdfcontentbyte.setLineDash(18F, 6F, 0.0F);
                break;

            case 3: // '\003'
                pdfcontentbyte.setLiteral("[9 6 3 6]0 d\n");
                break;

            case 4: // '\004'
                pdfcontentbyte.setLiteral("[9 3 3 3 3 3]0 d\n");
                break;

            case 2: // '\002'
                pdfcontentbyte.setLineDash(3F, 0.0F);
                break;

            default:
                pdfcontentbyte.setLineDash(0.0F);
                break;
            }
            break;

        case 3: // '\003'
            currentFont = (MetaFont)metaobject;
            break;
        }
    }

    public void deleteMetaObject(int i)
    {
        MetaObjects.set(i, null);
    }

    public void saveState(PdfContentByte pdfcontentbyte)
    {
        pdfcontentbyte.saveState();
        MetaState metastate = new MetaState(this);
        savedStates.push(metastate);
    }

    public void restoreState(int i, PdfContentByte pdfcontentbyte)
    {
        int j;
        if(i < 0)
            j = Math.min(-i, savedStates.size());
        else
            j = Math.max(savedStates.size() - i, 0);
        if(j == 0)
            return;
        MetaState metastate;
        for(metastate = null; j-- != 0; metastate = (MetaState)savedStates.pop())
            pdfcontentbyte.restoreState();

        setMetaState(metastate);
    }

    public void cleanup(PdfContentByte pdfcontentbyte)
    {
        for(int i = savedStates.size(); i-- > 0;)
            pdfcontentbyte.restoreState();

    }

    public float transformX(int i)
    {
        return (((float)i - (float)offsetWx) * scalingX) / (float)extentWx;
    }

    public float transformY(int i)
    {
        return (1.0F - ((float)i - (float)offsetWy) / (float)extentWy) * scalingY;
    }

    public void setScalingX(float f)
    {
        scalingX = f;
    }

    public void setScalingY(float f)
    {
        scalingY = f;
    }

    public void setOffsetWx(int i)
    {
        offsetWx = i;
    }

    public void setOffsetWy(int i)
    {
        offsetWy = i;
    }

    public void setExtentWx(int i)
    {
        extentWx = i;
    }

    public void setExtentWy(int i)
    {
        extentWy = i;
    }

    public float transformAngle(float f)
    {
        float f1 = scalingY >= 0.0F ? f : -f;
        return (float)(scalingX >= 0.0F ? f1 : 3.1415926535897931D - (double)f1);
    }

    public void setCurrentPoint(Point point)
    {
        currentPoint = point;
    }

    public Point getCurrentPoint()
    {
        return currentPoint;
    }

    public MetaBrush getCurrentBrush()
    {
        return currentBrush;
    }

    public MetaPen getCurrentPen()
    {
        return currentPen;
    }

    public MetaFont getCurrentFont()
    {
        return currentFont;
    }

    public Color getCurrentBackgroundColor()
    {
        return currentBackgroundColor;
    }

    public void setCurrentBackgroundColor(Color color)
    {
        currentBackgroundColor = color;
    }

    public Color getCurrentTextColor()
    {
        return currentTextColor;
    }

    public void setCurrentTextColor(Color color)
    {
        currentTextColor = color;
    }

    public int getBackgroundMode()
    {
        return backgroundMode;
    }

    public void setBackgroundMode(int i)
    {
        backgroundMode = i;
    }

    public int getTextAlign()
    {
        return textAlign;
    }

    public void setTextAlign(int i)
    {
        textAlign = i;
    }

    public int getPolyFillMode()
    {
        return polyFillMode;
    }

    public void setPolyFillMode(int i)
    {
        polyFillMode = i;
    }

    public void setLineJoinRectangle(PdfContentByte pdfcontentbyte)
    {
        if(lineJoin != 0)
        {
            lineJoin = 0;
            pdfcontentbyte.setLineJoin(0);
        }
    }

    public void setLineJoinPolygon(PdfContentByte pdfcontentbyte)
    {
        if(lineJoin == 0)
        {
            lineJoin = 1;
            pdfcontentbyte.setLineJoin(1);
        }
    }

    public boolean getLineNeutral()
    {
        return lineJoin == 0;
    }

    public static final int TA_NOUPDATECP = 0;
    public static final int TA_UPDATECP = 1;
    public static final int TA_LEFT = 0;
    public static final int TA_RIGHT = 2;
    public static final int TA_CENTER = 6;
    public static final int TA_TOP = 0;
    public static final int TA_BOTTOM = 8;
    public static final int TA_BASELINE = 24;
    public static final int TRANSPARENT = 1;
    public static final int OPAQUE = 2;
    public static final int ALTERNATE = 1;
    public static final int WINDING = 2;
    public Stack savedStates;
    public ArrayList MetaObjects;
    public Point currentPoint;
    public MetaPen currentPen;
    public MetaBrush currentBrush;
    public MetaFont currentFont;
    public Color currentBackgroundColor;
    public Color currentTextColor;
    public int backgroundMode;
    public int polyFillMode;
    public int lineJoin;
    public int textAlign;
    public int offsetWx;
    public int offsetWy;
    public int extentWx;
    public int extentWy;
    public float scalingX;
    public float scalingY;
}
