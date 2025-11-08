package eu.siacs.whatsapp.xmpp;

import eu.siacs.whatsapp.entities.Account;

public interface OnStatusChanged {
	void onStatusChanged(Account account);
}
