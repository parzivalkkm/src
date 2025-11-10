// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.ocsp.ResponderID;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jce.X509Principal;

// Referenced classes of package org.bouncycastle.ocsp:
//            OCSPException

public class RespID
{

    public RespID(ResponderID responderid)
    {
        id = responderid;
    }

    public RespID(X500Principal x500principal)
    {
        try
        {
            id = new ResponderID(new X509Principal(x500principal.getEncoded()));
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("can't decode name.");
        }
    }

    public RespID(PublicKey publickey)
        throws OCSPException
    {
        try
        {
            MessageDigest messagedigest = MessageDigest.getInstance("SHA1");
            ASN1InputStream asn1inputstream = new ASN1InputStream(publickey.getEncoded());
            SubjectPublicKeyInfo subjectpublickeyinfo = SubjectPublicKeyInfo.getInstance(asn1inputstream.readObject());
            messagedigest.update(subjectpublickeyinfo.getPublicKeyData().getBytes());
            DEROctetString deroctetstring = new DEROctetString(messagedigest.digest());
            id = new ResponderID(deroctetstring);
        }
        catch(Exception exception)
        {
            throw new OCSPException("problem creating ID: " + exception, exception);
        }
    }

    public ResponderID toASN1Object()
    {
        return id;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof RespID))
        {
            return false;
        } else
        {
            RespID respid = (RespID)obj;
            return id.equals(respid.id);
        }
    }

    public int hashCode()
    {
        return id.hashCode();
    }

    ResponderID id;
}
