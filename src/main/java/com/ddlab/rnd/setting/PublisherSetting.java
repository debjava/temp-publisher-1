package com.ddlab.rnd.setting;

import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;

@State(
        name = "codepublishersettings",
        storages = @Storage("codepublishersettings.xml")
)
@Getter
@Setter
public class PublisherSetting implements PersistentStateComponent<PublisherSetting> {

//    private Map<String, String> gitInfoMap;
    private LinkedHashMap<String, String> gitInfoTableMap = new LinkedHashMap<String, String>();

    public static PublisherSetting getInstance() {
        return com.intellij.openapi.application.ApplicationManager.getApplication().getService(PublisherSetting.class);
    }

    @Override
    public @Nullable PublisherSetting getState() {
        return this;
    }

    @Override
    public void loadState(@NotNull PublisherSetting state) {
        this.gitInfoTableMap = state.gitInfoTableMap;
    }
}
