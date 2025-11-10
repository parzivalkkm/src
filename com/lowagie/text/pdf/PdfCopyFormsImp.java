// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfCopyFieldsImp, PdfReader, IntHashtable, AcroFields

class PdfCopyFormsImp extends PdfCopyFieldsImp
{

    PdfCopyFormsImp(OutputStream outputstream)
        throws DocumentException
    {
        super(outputstream);
    }

    public void copyDocumentFields(PdfReader pdfreader)
        throws DocumentException
    {
        if(!pdfreader.isOpenedWithFullPermissions())
            throw new IllegalArgumentException("PdfReader not opened with owner password");
        if(readers2intrefs.containsKey(pdfreader))
        {
            pdfreader = new PdfReader(pdfreader);
        } else
        {
            if(pdfreader.isTampered())
                throw new DocumentException("The document was reused.");
            pdfreader.consolidateNamedDestinations();
            pdfreader.setTampered(true);
        }
        pdfreader.shuffleSubsetNames();
        readers2intrefs.put(pdfreader, new IntHashtable());
        fields.add(pdfreader.getAcroFields());
        updateCalculationOrder(pdfreader);
    }

    void mergeFields()
    {
        for(int i = 0; i < fields.size(); i++)
        {
            HashMap hashmap = ((AcroFields)fields.get(i)).getFields();
            mergeWithMaster(hashmap);
        }

    }
}
