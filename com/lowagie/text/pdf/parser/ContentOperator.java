// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import com.lowagie.text.pdf.PdfLiteral;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf.parser:
//            PdfContentStreamProcessor

public interface ContentOperator
{

    public abstract void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist);
}
