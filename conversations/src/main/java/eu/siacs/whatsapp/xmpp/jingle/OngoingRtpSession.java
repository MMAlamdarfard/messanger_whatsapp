package eu.siacs.whatsapp.xmpp.jingle;

import eu.siacs.whatsapp.entities.Account;
import eu.siacs.whatsapp.services.CallIntegration;
import eu.siacs.whatsapp.xmpp.Jid;

import java.util.Set;

public interface OngoingRtpSession {
    Account getAccount();

    Jid getWith();

    String getSessionId();

    CallIntegration getCallIntegration();

    Set<Media> getMedia();
}
