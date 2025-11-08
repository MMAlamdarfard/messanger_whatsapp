package eu.siacs.whatsapp.xmpp;

import eu.siacs.whatsapp.entities.Contact;

public interface OnContactStatusChanged {
	void onContactStatusChanged(final Contact contact, final boolean online);
}
