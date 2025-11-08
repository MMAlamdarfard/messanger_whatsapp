package eu.siacs.whatsapp.xmpp.jingle;

import eu.siacs.whatsapp.entities.DownloadableFile;

public interface OnFileTransmissionStatusChanged {
	void onFileTransmitted(DownloadableFile file);

	void onFileTransferAborted();
}
