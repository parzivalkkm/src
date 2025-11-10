// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf.parser:
//            GraphicsState, ContentOperator, Matrix

public abstract class PdfContentStreamProcessor
{
    private static class EndText
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            pdfcontentstreamprocessor.textMatrix = null;
            pdfcontentstreamprocessor.textLineMatrix = null;
        }

        private EndText()
        {
        }

    }

    private static class BeginText
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            pdfcontentstreamprocessor.textMatrix = new Matrix();
            pdfcontentstreamprocessor.textLineMatrix = pdfcontentstreamprocessor.textMatrix;
        }

        private BeginText()
        {
        }

    }

    private static class PopGraphicsState
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            pdfcontentstreamprocessor.gsStack.pop();
        }

        private PopGraphicsState()
        {
        }

    }

    private static class ModifyCurrentTransformationMatrix
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            float f = ((PdfNumber)arraylist.get(0)).floatValue();
            float f1 = ((PdfNumber)arraylist.get(1)).floatValue();
            float f2 = ((PdfNumber)arraylist.get(2)).floatValue();
            float f3 = ((PdfNumber)arraylist.get(3)).floatValue();
            float f4 = ((PdfNumber)arraylist.get(4)).floatValue();
            float f5 = ((PdfNumber)arraylist.get(5)).floatValue();
            Matrix matrix = new Matrix(f, f1, f2, f3, f4, f5);
            GraphicsState graphicsstate = (GraphicsState)pdfcontentstreamprocessor.gsStack.peek();
            graphicsstate.ctm = graphicsstate.ctm.multiply(matrix);
        }

        private ModifyCurrentTransformationMatrix()
        {
        }

    }

    private static class PushGraphicsState
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            GraphicsState graphicsstate = (GraphicsState)pdfcontentstreamprocessor.gsStack.peek();
            GraphicsState graphicsstate1 = new GraphicsState(graphicsstate);
            pdfcontentstreamprocessor.gsStack.push(graphicsstate1);
        }

        private PushGraphicsState()
        {
        }

    }

    private static class ProcessGraphicsStateResource
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfName pdfname = (PdfName)arraylist.get(0);
            PdfDictionary pdfdictionary = pdfcontentstreamprocessor.resources.getAsDict(PdfName.EXTGSTATE);
            if(pdfdictionary == null)
                throw new IllegalArgumentException("Resources do not contain ExtGState entry. Unable to process operator " + pdfliteral);
            PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(pdfname);
            if(pdfdictionary1 == null)
                throw new IllegalArgumentException(pdfname + " is an unknown graphics state dictionary");
            PdfArray pdfarray = pdfdictionary1.getAsArray(PdfName.FONT);
            if(pdfarray != null)
            {
                CMapAwareDocumentFont cmapawaredocumentfont = new CMapAwareDocumentFont((PRIndirectReference)pdfarray.getPdfObject(0));
                float f = pdfarray.getAsNumber(1).floatValue();
                pdfcontentstreamprocessor.gs().font = cmapawaredocumentfont;
                pdfcontentstreamprocessor.gs().fontSize = f;
            }
        }

        private ProcessGraphicsStateResource()
        {
        }

    }

    private static class SetTextWordSpacing
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            pdfcontentstreamprocessor.gs().wordSpacing = pdfnumber.floatValue();
        }

        private SetTextWordSpacing()
        {
        }

    }

    private static class SetTextCharacterSpacing
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            pdfcontentstreamprocessor.gs().characterSpacing = pdfnumber.floatValue();
        }

        private SetTextCharacterSpacing()
        {
        }

    }

    private static class SetTextHorizontalScaling
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            pdfcontentstreamprocessor.gs().horizontalScaling = pdfnumber.floatValue();
        }

        private SetTextHorizontalScaling()
        {
        }

    }

    private static class SetTextLeading
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            pdfcontentstreamprocessor.gs().leading = pdfnumber.floatValue();
        }

        private SetTextLeading()
        {
        }

    }

    private static class SetTextRise
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            pdfcontentstreamprocessor.gs().rise = pdfnumber.floatValue();
        }

        private SetTextRise()
        {
        }

    }

    private static class SetTextRenderMode
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            pdfcontentstreamprocessor.gs().renderMode = pdfnumber.intValue();
        }

        private SetTextRenderMode()
        {
        }

    }

    private static class SetTextFont
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfName pdfname = (PdfName)arraylist.get(0);
            float f = ((PdfNumber)arraylist.get(1)).floatValue();
            PdfDictionary pdfdictionary = pdfcontentstreamprocessor.resources.getAsDict(PdfName.FONT);
            CMapAwareDocumentFont cmapawaredocumentfont = new CMapAwareDocumentFont((PRIndirectReference)pdfdictionary.get(pdfname));
            pdfcontentstreamprocessor.gs().font = cmapawaredocumentfont;
            pdfcontentstreamprocessor.gs().fontSize = f;
        }

        private SetTextFont()
        {
        }

    }

    private static class TextMoveStartNextLine
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            float f = ((PdfNumber)arraylist.get(0)).floatValue();
            float f1 = ((PdfNumber)arraylist.get(1)).floatValue();
            Matrix matrix = new Matrix(f, f1);
            pdfcontentstreamprocessor.textMatrix = matrix.multiply(pdfcontentstreamprocessor.textLineMatrix);
            pdfcontentstreamprocessor.textLineMatrix = pdfcontentstreamprocessor.textMatrix;
        }

        private TextMoveStartNextLine()
        {
        }

    }

    private static class TextMoveStartNextLineWithLeading
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            float f = ((PdfNumber)arraylist.get(1)).floatValue();
            ArrayList arraylist1 = new ArrayList(1);
            arraylist1.add(0, new PdfNumber(-f));
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("TL"), arraylist1);
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("Td"), arraylist);
        }

        private TextMoveStartNextLineWithLeading()
        {
        }

    }

    private static class TextSetTextMatrix
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            float f = ((PdfNumber)arraylist.get(0)).floatValue();
            float f1 = ((PdfNumber)arraylist.get(1)).floatValue();
            float f2 = ((PdfNumber)arraylist.get(2)).floatValue();
            float f3 = ((PdfNumber)arraylist.get(3)).floatValue();
            float f4 = ((PdfNumber)arraylist.get(4)).floatValue();
            float f5 = ((PdfNumber)arraylist.get(5)).floatValue();
            pdfcontentstreamprocessor.textLineMatrix = new Matrix(f, f1, f2, f3, f4, f5);
            pdfcontentstreamprocessor.textMatrix = pdfcontentstreamprocessor.textLineMatrix;
        }

        private TextSetTextMatrix()
        {
        }

    }

    private static class TextMoveNextLine
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            ArrayList arraylist1 = new ArrayList(2);
            arraylist1.add(0, new PdfNumber(0));
            arraylist1.add(1, new PdfNumber(pdfcontentstreamprocessor.gs().leading));
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("Td"), arraylist1);
        }

        private TextMoveNextLine()
        {
        }

    }

    private static class ShowText
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfString pdfstring = (PdfString)arraylist.get(0);
            pdfcontentstreamprocessor.displayPdfString(pdfstring, 0.0F);
        }

        private ShowText()
        {
        }

    }

    private static class MoveNextLineAndShowText
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("T*"), new ArrayList(0));
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("Tj"), arraylist);
        }

        private MoveNextLineAndShowText()
        {
        }

    }

    private static class MoveNextLineAndShowTextWithSpacing
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfNumber pdfnumber = (PdfNumber)arraylist.get(0);
            PdfNumber pdfnumber1 = (PdfNumber)arraylist.get(1);
            PdfString pdfstring = (PdfString)arraylist.get(2);
            ArrayList arraylist1 = new ArrayList(1);
            arraylist1.add(0, pdfnumber);
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("Tw"), arraylist1);
            ArrayList arraylist2 = new ArrayList(1);
            arraylist2.add(0, pdfnumber1);
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("Tc"), arraylist2);
            ArrayList arraylist3 = new ArrayList(1);
            arraylist3.add(0, pdfstring);
            pdfcontentstreamprocessor.invokeOperator(new PdfLiteral("'"), arraylist3);
        }

        private MoveNextLineAndShowTextWithSpacing()
        {
        }

    }

    private static class ShowTextArray
        implements ContentOperator
    {

        public void invoke(PdfContentStreamProcessor pdfcontentstreamprocessor, PdfLiteral pdfliteral, ArrayList arraylist)
        {
            PdfArray pdfarray = (PdfArray)arraylist.get(0);
            float f = 0.0F;
            for(java.util.ListIterator listiterator = pdfarray.listIterator(); listiterator.hasNext();)
            {
                Object obj = listiterator.next();
                if(obj instanceof PdfString)
                {
                    pdfcontentstreamprocessor.displayPdfString((PdfString)obj, f);
                    f = 0.0F;
                } else
                {
                    f = ((PdfNumber)obj).floatValue();
                }
            }

        }

        private ShowTextArray()
        {
        }

    }


    public PdfContentStreamProcessor()
    {
        gsStack = new Stack();
        populateOperators();
        reset();
    }

    private void populateOperators()
    {
        operators = new HashMap();
        operators.put("q", new PushGraphicsState());
        operators.put("Q", new PopGraphicsState());
        operators.put("cm", new ModifyCurrentTransformationMatrix());
        operators.put("gs", new ProcessGraphicsStateResource());
        operators.put("Tc", new SetTextCharacterSpacing());
        operators.put("Tw", new SetTextWordSpacing());
        operators.put("Tz", new SetTextHorizontalScaling());
        operators.put("TL", new SetTextLeading());
        operators.put("Tf", new SetTextFont());
        operators.put("Tr", new SetTextRenderMode());
        operators.put("Ts", new SetTextRise());
        operators.put("BT", new BeginText());
        operators.put("ET", new EndText());
        operators.put("Td", new TextMoveStartNextLine());
        operators.put("TD", new TextMoveStartNextLineWithLeading());
        operators.put("Tm", new TextSetTextMatrix());
        operators.put("T*", new TextMoveNextLine());
        operators.put("Tj", new ShowText());
        operators.put("'", new MoveNextLineAndShowText());
        operators.put("\"", new MoveNextLineAndShowTextWithSpacing());
        operators.put("TJ", new ShowTextArray());
    }

    public void reset()
    {
        gsStack.removeAllElements();
        gsStack.add(new GraphicsState());
        textMatrix = null;
        textLineMatrix = null;
        resources = null;
    }

    public GraphicsState gs()
    {
        return (GraphicsState)gsStack.peek();
    }

    public Matrix getCurrentTextMatrix()
    {
        return textMatrix;
    }

    public Matrix getCurrentTextLineMatrix()
    {
        return textLineMatrix;
    }

    public void invokeOperator(PdfLiteral pdfliteral, ArrayList arraylist)
    {
        ContentOperator contentoperator = (ContentOperator)operators.get(pdfliteral.toString());
        if(contentoperator == null)
        {
            return;
        } else
        {
            contentoperator.invoke(this, pdfliteral, arraylist);
            return;
        }
    }

    private String encode(String s)
    {
        byte abyte0[] = s.getBytes();
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < abyte0.length; i++)
        {
            String s1 = gs().font.encode(abyte0, i, 1);
            if(s1 == null)
            {
                s1 = gs().font.encode(abyte0, i, 2);
                i++;
            }
            stringbuffer.append(s1);
        }

        return stringbuffer.toString();
    }

    public abstract void displayText(String s, Matrix matrix);

    public float getStringWidth(String s, float f)
    {
        CMapAwareDocumentFont cmapawaredocumentfont = gs().font;
        char ac[] = s.toCharArray();
        float f1 = 0.0F;
        for(int i = 0; i < ac.length; i++)
        {
            float f2 = (float)cmapawaredocumentfont.getWidth(ac[i]) / 1000F;
            float f3 = ac[i] != ' ' ? 0.0F : gs().wordSpacing;
            f1 += ((f2 - f / 1000F) * gs().fontSize + gs().characterSpacing + f3) * gs().horizontalScaling;
        }

        return f1;
    }

    public void displayPdfString(PdfString pdfstring, float f)
    {
        String s = encode(pdfstring.toUnicodeString());
        float f1 = getStringWidth(s, f);
        Matrix matrix = (new Matrix(f1, 0.0F)).multiply(textMatrix);
        displayText(s, matrix);
        textMatrix = matrix;
    }

    public void processContent(byte abyte0[], PdfDictionary pdfdictionary)
    {
        reset();
        resources = pdfdictionary;
        try
        {
            PdfContentParser pdfcontentparser = new PdfContentParser(new PRTokeniser(abyte0));
            PdfLiteral pdfliteral;
            for(ArrayList arraylist = new ArrayList(); pdfcontentparser.parse(arraylist).size() > 0; invokeOperator(pdfliteral, arraylist))
                pdfliteral = (PdfLiteral)arraylist.get(arraylist.size() - 1);

        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    private Map operators;
    private PdfDictionary resources;
    private Stack gsStack;
    private Matrix textMatrix;
    private Matrix textLineMatrix;






}
