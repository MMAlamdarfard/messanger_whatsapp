package eu.siacs.whatsapp.xmpp;

import eu.siacs.whatsapp.entities.Account;

public interface OnMessageAcknowledged {
    boolean onMessageAcknowledged(Account account, Jid to, String id);
}
