package com.ddlab.rnd.ui;

import com.ddlab.gitpusher.core.GitType;
import com.ddlab.gitpusher.core.IGitPusher;
import com.ddlab.gitpusher.core.UserAccount;
import com.ddlab.rnd.constants.MessageBundle;
import com.ddlab.rnd.setting.PublisherSetting;
import com.ddlab.tornado.executors.RepoExecutor;
import com.ddlab.tornado.executors.RepoFetchTask;
//import com.intellij.openapi.progress.ProgressManager;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.progress.ProgressIndicator;
import com.intellij.openapi.progress.ProgressManager;
import com.intellij.openapi.progress.Task;
import com.intellij.openapi.ui.Messages;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static com.ddlab.tornado.common.CommonConstants.FETCH_REPO_MSG;

@Slf4j
@Getter
@Setter
public class CodePublishPanelComponent {

    private JPanel mainPanel;
    private JTextArea textArea;
    private JButton testBtn;
    private JComboBox hostedGitTypeCombo;
    private JComboBox slGitUserNameCombo;
    private JComboBox avlRepoCombo;

    public CodePublishPanelComponent() {
        createMainPanel();

        createHostedGitTypeLable();

        createdHostedGitTypeCombo();

        createSelectedGitUserNameLabel();

        createSelectedGitUserNameCombo();

        createAvlRepoLable();

        createAvlRepoCombo();

        createTestButton();

        createScrollPaneTextArea();

        initializeData();

    }

    // ~~~~~~ All private Methods

    private void createMainPanel() {
        mainPanel = new JPanel();
        mainPanel.setBounds(100, 100, 700, 400);
        mainPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        GridBagLayout gbl_contentPanel = new GridBagLayout();
        gbl_contentPanel.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        gbl_contentPanel.rowHeights = new int[]{0, 0, 0};
        gbl_contentPanel.columnWeights = new double[]{0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, Double.MIN_VALUE};
        mainPanel.setLayout(gbl_contentPanel);
    }

    private void createHostedGitTypeLable() {
        JLabel slGitActTypeLbl = new JLabel("Select Hosted Git Type: ");
        GridBagConstraints gbc_slGitActTypeLbl = new GridBagConstraints();
        gbc_slGitActTypeLbl.anchor = GridBagConstraints.EAST;
        gbc_slGitActTypeLbl.insets = new Insets(0, 0, 5, 5);
        gbc_slGitActTypeLbl.gridx = 0;
        gbc_slGitActTypeLbl.gridy = 0;
        mainPanel.add(slGitActTypeLbl, gbc_slGitActTypeLbl);
    }

    private void createdHostedGitTypeCombo() {
        hostedGitTypeCombo = new JComboBox();
//        hostedGitTypeCombo.setModel(new DefaultComboBoxModel(new String[]{"Github (github.com)", "Gitlab (gitlab.com)"}));
        GridBagConstraints gbc_hostedGitTypeCombo = new GridBagConstraints();
        gbc_hostedGitTypeCombo.gridwidth = 9;
        gbc_hostedGitTypeCombo.insets = new Insets(0, 0, 5, 5);
        gbc_hostedGitTypeCombo.fill = GridBagConstraints.HORIZONTAL;
        gbc_hostedGitTypeCombo.gridx = 1;
        gbc_hostedGitTypeCombo.gridy = 0;
        mainPanel.add(hostedGitTypeCombo, gbc_hostedGitTypeCombo);
    }

    private void createSelectedGitUserNameLabel() {
        JLabel slGitUserNameLbl = new JLabel("Select Git User Name:");
        GridBagConstraints gbc_slGitUserNameLbl = new GridBagConstraints();
        gbc_slGitUserNameLbl.insets = new Insets(0, 0, 5, 5);
        gbc_slGitUserNameLbl.gridx = 0;
        gbc_slGitUserNameLbl.gridy = 1;
        mainPanel.add(slGitUserNameLbl, gbc_slGitUserNameLbl);
    }

    private void createSelectedGitUserNameCombo() {
        slGitUserNameCombo = new JComboBox();
//        slGitUserNameCombo.setModel(new DefaultComboBoxModel(new String[]{"ramahari.pradhan2github.com", "sahu_tufani@github.com", "sonalika.chaturbedi@github.com"}));
        GridBagConstraints gbc_slGitUserNameCombo = new GridBagConstraints();
        gbc_slGitUserNameCombo.gridwidth = 9;
        gbc_slGitUserNameCombo.insets = new Insets(0, 0, 5, 5);
        gbc_slGitUserNameCombo.fill = GridBagConstraints.HORIZONTAL;
        gbc_slGitUserNameCombo.gridx = 1;
        gbc_slGitUserNameCombo.gridy = 1;
        mainPanel.add(slGitUserNameCombo, gbc_slGitUserNameCombo);
    }

    private void createAvlRepoLable() {
        JLabel avlRepoLbl = new JLabel("Available Repositories:");
        GridBagConstraints gbc_avlRepoLbl = new GridBagConstraints();
        gbc_avlRepoLbl.insets = new Insets(0, 0, 5, 5);
        gbc_avlRepoLbl.gridx = 0;
        gbc_avlRepoLbl.gridy = 2;
        mainPanel.add(avlRepoLbl, gbc_avlRepoLbl);
    }

    private void createAvlRepoCombo() {
        avlRepoCombo = new JComboBox();
//        avlRepoCombo.setModel(new DefaultComboBoxModel(new String[]{"Sample1", "Sample2", "Sample 3"}));
        avlRepoCombo.setPreferredSize(new Dimension(200, avlRepoCombo.getPreferredSize().height));

        GridBagConstraints gbc_avlRepoCombo = new GridBagConstraints();
        gbc_avlRepoCombo.gridwidth = 9;
        gbc_avlRepoCombo.insets = new Insets(0, 0, 5, 5);
        gbc_avlRepoCombo.fill = GridBagConstraints.HORIZONTAL;
        gbc_avlRepoCombo.gridx = 1;
        gbc_avlRepoCombo.gridy = 2;
        mainPanel.add(avlRepoCombo, gbc_avlRepoCombo);
    }

    private void createTestButton() {
        testBtn = new JButton("Test");
        GridBagConstraints gbc_testBtn = new GridBagConstraints();
        gbc_testBtn.insets = new Insets(0, 0, 5, 5);
        gbc_testBtn.gridx = 11;
        gbc_testBtn.gridy = 2;
        mainPanel.add(testBtn, gbc_testBtn);

        testBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                log.debug("Button was pressed!");
                String selectedGitType = hostedGitTypeCombo.getSelectedItem().toString();
                log.debug("Selected Git Type: " + selectedGitType);
                String selectedGitUserName = slGitUserNameCombo.getSelectedItem().toString();
                log.debug("Selected Git User Name: " + selectedGitUserName);
                String gitNUser = selectedGitType+"~"+selectedGitUserName;

                        // Get username and token from Setting
                PublisherSetting setting = PublisherSetting.getInstance();
                Map<String, String> tableInfoMap = setting.getGitInfoTableMap();
                log.debug("Table Info Map: "+tableInfoMap);
                String gitToken = tableInfoMap.get(gitNUser);
                log.debug("Token: "+gitToken);
                UserAccount userAccount = new UserAccount(selectedGitUserName, gitToken);
//                IGitPusher gitPusher = GitType.fromString(selectedGitType).getGitPusher(userAccount);
//                String[] repos = gitPusher.getExistingRepos();
//                for(String repo : repos) {
////                    log.debug("Repo Name: "+repo);
//                    avlRepoCombo.addItem(repo);
//                }

//                String[] s = {"Apple", "Orange", "PineApple","Mango", "Guava"};
//                for(String s1 : s){
//                    avlRepoCombo.addItem(s1);
//                }
                CompletableFuture<String[]> future = getRepos(selectedGitType, userAccount);
                future.thenAccept(result -> {
                    ApplicationManager.getApplication().invokeLater(() -> {
                        for(String value : result) {
                            log.debug("Git Repo Value: "+value);
                            avlRepoCombo.addItem(value);
                        }
                    });

                });

            }
        });
    }

    private CompletableFuture<String[]> getRepos(String selectedGitType, UserAccount userAccount) {
        CompletableFuture<String[]> future = new CompletableFuture<>();
        ProgressManager.getInstance().run(new Task.Backgroundable(null, "Compute Value") {
            @Override
            public void run(@NotNull ProgressIndicator indicator) {
                IGitPusher gitPusher = GitType.fromString(selectedGitType).getGitPusher(userAccount);
                String[] repos = gitPusher.getExistingRepos();
//                try {
//                    TimeUnit.SECONDS.sleep(10);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//                String[] repos = {"Apple", "Orange", "PineApple","Mango", "Guava"};
                future.complete(repos);
            }
        });
        return future;

    }


    private void createScrollPaneTextArea() {
        JScrollPane txtScrollPane = new JScrollPane();
        txtScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        txtScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        String shortDesc = MessageBundle.message("short.desc");
//        txtScrollPane.setBorder(BorderFactory.createTitledBorder("Provide short description for your repository"));
        txtScrollPane.setBorder(BorderFactory.createTitledBorder(shortDesc));
        GridBagConstraints gbc_txtScrollPane = new GridBagConstraints();
        gbc_txtScrollPane.gridwidth = 3;
        gbc_txtScrollPane.insets = new Insets(0, 0, 5, 5);
        gbc_txtScrollPane.fill = GridBagConstraints.BOTH;
        gbc_txtScrollPane.gridx = 0;
        gbc_txtScrollPane.gridy = 3;
        mainPanel.add(txtScrollPane, gbc_txtScrollPane);
        createTextArea();
        txtScrollPane.setViewportView(textArea);
    }

    private void createTextArea() {
        textArea = new JTextArea(5, 20); // rows, columns → gives preferred size
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
    }

    private void initializeData() {
        // Populate all combo boxes
        PublisherSetting setting = PublisherSetting.getInstance();
        Map<String,String> tableInfoMap = setting.getGitInfoTableMap();
        log.debug("tableInfoMap: {}", tableInfoMap);
        tableInfoMap.forEach((key,value) -> {
            String[] keys = key.split("~");
            String hostedGitType = keys[0];
            String gitUserName = keys[1];
            hostedGitTypeCombo.addItem(hostedGitType);
            slGitUserNameCombo.addItem(gitUserName);
        });
    }

    private void autoResizePanel() {
        SwingUtilities.invokeLater(() -> {
            mainPanel.revalidate();
            mainPanel.repaint();
            Window window = SwingUtilities.getWindowAncestor(mainPanel);
            if (window instanceof JFrame) {
                ((JFrame) window).pack(); // auto-resizes frame to fit new preferred sizes
            }
        });

    }

}
