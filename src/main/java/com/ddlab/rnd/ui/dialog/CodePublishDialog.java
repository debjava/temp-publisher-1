package com.ddlab.rnd.ui.dialog;

import com.ddlab.rnd.ui.CodePublishPanelComponent;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.DialogWrapper;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class CodePublishDialog extends DialogWrapper {

    private JPanel panel;
    private CodePublishPanelComponent  codePublishPanelComponent;
    private Project project;

    public CodePublishDialog(@Nullable Project project, File selectedRepo, boolean canBeParent) {
        super(project, canBeParent);
        this.project = project;
        setTitle("Temporary Title ...");
        init();
    }

    @Override
    protected @Nullable JComponent createCenterPanel() {
        panel = createUIAndGetPanel();
        return panel;
    }

    @Override
    protected void doOKAction() {
//        saveSettings();
        close(1);
//        new RepoExecutor(this).createRepo();
    }



    // ~~~~~~~~ private methods ~~~~~~~~
    private JPanel createUIAndGetPanel() {
        codePublishPanelComponent = new CodePublishPanelComponent();
        return codePublishPanelComponent.getMainPanel();
    }

//    public GridBagLayout getPanelLayout() {
//        GridBagLayout gridBagLayout = new GridBagLayout();
//        gridBagLayout.columnWidths = new int[] { 0, 0, 0 };
//        gridBagLayout.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0 };
//        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
//        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
//        return gridBagLayout;
//    }
}
