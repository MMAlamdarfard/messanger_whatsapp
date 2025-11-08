package eu.siacs.whatsapp.xmpp.jingle;

import eu.siacs.whatsapp.entities.Account;
import im.conversations.android.xmpp.model.stanza.Iq;

public interface OnJinglePacketReceived {
	void onJinglePacketReceived(Account account, Iq packet);
}
