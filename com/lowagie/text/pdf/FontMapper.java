// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Font;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont

public interface FontMapper
{

    public abstract BaseFont awtToPdf(Font font);

    public abstract Font pdfToAwt(BaseFont basefont, int i);
}
