// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import com.lowagie.text.pdf.CMapAwareDocumentFont;

// Referenced classes of package com.lowagie.text.pdf.parser:
//            Matrix

public class GraphicsState
{

    public GraphicsState()
    {
        ctm = new Matrix();
        characterSpacing = 0.0F;
        wordSpacing = 0.0F;
        horizontalScaling = 1.0F;
        leading = 0.0F;
        font = null;
        fontSize = 0.0F;
        renderMode = 0;
        rise = 0.0F;
        knockout = true;
    }

    public GraphicsState(GraphicsState graphicsstate)
    {
        ctm = graphicsstate.ctm;
        characterSpacing = graphicsstate.characterSpacing;
        wordSpacing = graphicsstate.wordSpacing;
        horizontalScaling = graphicsstate.horizontalScaling;
        leading = graphicsstate.leading;
        font = graphicsstate.font;
        fontSize = graphicsstate.fontSize;
        renderMode = graphicsstate.renderMode;
        rise = graphicsstate.rise;
        knockout = graphicsstate.knockout;
    }

    Matrix ctm;
    float characterSpacing;
    float wordSpacing;
    float horizontalScaling;
    float leading;
    CMapAwareDocumentFont font;
    float fontSize;
    int renderMode;
    float rise;
    boolean knockout;
}
