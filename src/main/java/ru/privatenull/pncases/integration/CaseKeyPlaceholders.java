package ru.privatenull.pncases.integration;

import org.pnfolder.pnlibrary.api.placeholders.annotation.Argument;
import org.pnfolder.pnlibrary.api.placeholders.annotation.Placeholder;
import org.pnfolder.pnlibrary.api.placeholders.annotation.Placeholders;
import org.pnfolder.pnlibrary.api.placeholders.annotation.Viewer;
import org.pnfolder.pnlibrary.api.placeholders.argument.ArgumentValue;
import org.pnfolder.pnlibrary.api.placeholders.info.ViewerInfo;
import org.pnfolder.pnlibrary.api.placeholders.reply.Reply;

/** %pncases_keys_<кейс>%: ключи игрока для кейса. */
@Placeholders("keys")
public final class CaseKeyPlaceholders {
    private final RuntimeData data;

    CaseKeyPlaceholders(RuntimeData data) {
        this.data = data;
    }

    @Placeholder(value = "Ключи игрока для кейса", bare = true, defaultText = "0")
    public Reply<String> of(@Viewer ViewerInfo viewer, @Argument ArgumentValue<String> id) {
        if (!viewer.hasPlayer()) return Reply.of("0");
        return Reply.of(data.keys(viewer.getPlayerId(), id.required()));
    }
}
