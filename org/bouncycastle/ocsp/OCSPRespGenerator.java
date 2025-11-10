// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.IOException;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.ocsp.*;

// Referenced classes of package org.bouncycastle.ocsp:
//            OCSPResp, BasicOCSPResp, OCSPException

public class OCSPRespGenerator
{

    public OCSPRespGenerator()
    {
    }

    public OCSPResp generate(int i, Object obj)
        throws OCSPException
    {
        if(obj == null)
            return new OCSPResp(new OCSPResponse(new OCSPResponseStatus(i), null));
        if(obj instanceof BasicOCSPResp)
        {
            BasicOCSPResp basicocspresp = (BasicOCSPResp)obj;
            DEROctetString deroctetstring;
            try
            {
                deroctetstring = new DEROctetString(basicocspresp.getEncoded());
            }
            catch(IOException ioexception)
            {
                throw new OCSPException("can't encode object.", ioexception);
            }
            ResponseBytes responsebytes = new ResponseBytes(OCSPObjectIdentifiers.id_pkix_ocsp_basic, deroctetstring);
            return new OCSPResp(new OCSPResponse(new OCSPResponseStatus(i), responsebytes));
        } else
        {
            throw new OCSPException("unknown response object");
        }
    }

    public static final int SUCCESSFUL = 0;
    public static final int MALFORMED_REQUEST = 1;
    public static final int INTERNAL_ERROR = 2;
    public static final int TRY_LATER = 3;
    public static final int SIG_REQUIRED = 5;
    public static final int UNAUTHORIZED = 6;
}
