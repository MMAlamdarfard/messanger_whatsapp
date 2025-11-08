package eu.siacs.whatsapp.xmpp;

import eu.siacs.whatsapp.crypto.axolotl.AxolotlService;

public interface OnKeyStatusUpdated {
	void onKeyStatusUpdated(AxolotlService.FetchStatus report);
}
