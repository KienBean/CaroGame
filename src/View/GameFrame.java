package View;

import Controller.GameController;
import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private BoardPanel boardPanel;
    private JPanel sidePanel;
    private JPanel scorePanel;
    private JPanel userScorePanel;
    private JPanel aiScorePanel;
    private JLabel userScoreText;
    private JLabel aiScoreText;
    private JLabel statusLabel;
    private JButton newGameButton;
    private JButton exitButton;
    private JRadioButton userFirstButton;
    private JRadioButton aiFirstButton;
    private ButtonGroup modeGroup;
    private JLabel statsLabel;
    private JComboBox<String> difficultyComboBox;
    private GameController controller;

    // Màu sắc theme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color ACCENT_COLOR = new Color(231, 76, 60);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    private final Color BACKGROUND_COLOR = new Color(245, 245, 250);
    private final Color CARD_COLOR = new Color(255, 255, 255);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color LIGHT_TEXT = new Color(120, 120, 120);
    private final Color DESIGNER_COLOR = new Color(155, 89, 182);

    public GameFrame(GameController controller) {
        this.controller = controller;
        initializeFrame();
    }

    private void initializeFrame() {
        setTitle("🎮 Game Caro - Trí Tuệ Nhân Tạo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(BACKGROUND_COLOR);

        // Tạo board panel
        boardPanel = new BoardPanel(controller.getGameBoard());
        JPanel boardContainer = new JPanel(new BorderLayout());
        boardContainer.setBackground(new Color(235, 235, 245));
        boardContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 215), 3),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        boardContainer.add(boardPanel, BorderLayout.CENTER);

        // Tạo side panel
        sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(new Color(250, 250, 255));
        sidePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 2, 0, 0, new Color(220, 220, 230)),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        sidePanel.setPreferredSize(new Dimension(300, 0));

        // Thêm các component - ĐÃ ĐIỀU CHỈNH VỊ TRÍ
        sidePanel.add(createHeaderPanel());
        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(createScorePanel());
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(createStatsPanel());
        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(createButtonPanel()); // ĐƯA NÚT ĐIỀU KHIỂN LÊN TRÊN
        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(createModePanel());
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(createDifficultyPanel());
        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(createStatusPanel());
        sidePanel.add(Box.createVerticalGlue());

        add(boardContainer, BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);

        setMinimumSize(new Dimension(950, 650));
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setOpaque(false);
        headerPanel.setMaximumSize(new Dimension(250, 150));

        // Logo/Tiêu đề chính
        JLabel titleLabel = new JLabel("🎯 CARO MASTER");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Dòng chữ "Design by Kiên Đỗ" với hiệu ứng đặc biệt
        JPanel designerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, DESIGNER_COLOR.brighter(),
                    getWidth(), 0, new Color(142, 68, 173)
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                g2d.setColor(DESIGNER_COLOR.darker());
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 15, 15);
            }
        };
        designerPanel.setLayout(new BorderLayout());
        designerPanel.setPreferredSize(new Dimension(200, 30));
        designerPanel.setMaximumSize(new Dimension(200, 30));
        designerPanel.setOpaque(false);
        designerPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel designerLabel = new JLabel("✨ Design by Kiên Đỗ ✨", JLabel.CENTER);
        designerLabel.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 12));
        designerLabel.setForeground(Color.WHITE);
        designerPanel.add(designerLabel, BorderLayout.CENTER);

        JLabel subTitleLabel = new JLabel("Đấu Trí Cùng Trí Tuệ Nhân Tạo");
        subTitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subTitleLabel.setForeground(LIGHT_TEXT);
        subTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Divider trang trí
        JSeparator separator = createStyledSeparator();

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(designerPanel);
        headerPanel.add(Box.createVerticalStrut(10));
        headerPanel.add(subTitleLabel);
        headerPanel.add(Box.createVerticalStrut(20));
        headerPanel.add(separator);

        return headerPanel;
    }

    private JSeparator createStyledSeparator() {
        JSeparator separator = new JSeparator(JSeparator.HORIZONTAL) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 255, 255, 100),
                    getWidth(), 0, new Color(255, 255, 255, 30)
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), 2, 10, 10);
            }
        };
        separator.setMaximumSize(new Dimension(250, 2));
        return separator;
    }

    private JPanel createScorePanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 15, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(250, 110));

        userScorePanel = createScoreCard("👤 NGƯỜI CHƠI", "X", "0", new Color(231, 76, 60));
        aiScorePanel = createScoreCard("🤖 MÁY", "O", "0", new Color(52, 152, 219));

        panel.add(userScorePanel);
        panel.add(aiScorePanel);

        return panel;
    }
    private JPanel createScoreCard(String title, String symbol, String score, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(0, 0, 0, 40));
                g2d.fillRoundRect(2, 2, getWidth()-2, getHeight()-2, 20, 20);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, color.brighter(),
                    getWidth(), getHeight(), color.darker()
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 20, 20);
                
                g2d.setColor(color.darker().darker());
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 20, 20);
            }
        };
        
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(115, 100));
        card.setOpaque(false);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(8, 5, 8, 5));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel symbolLabel = new JLabel(symbol, JLabel.CENTER);
        symbolLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        symbolLabel.setForeground(Color.WHITE);
        symbolLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel scoreLabel = new JLabel(score, JLabel.CENTER);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(titleLabel);
        content.add(Box.createVerticalStrut(5));
        content.add(symbolLabel);
        content.add(Box.createVerticalStrut(3));
        content.add(scoreLabel);

        card.add(content, BorderLayout.CENTER);

        if (title.contains("NGƯỜI")) {
            userScoreText = scoreLabel;
        } else {
            aiScoreText = scoreLabel;
        }

        return card;
    }

    private JPanel createModePanel() {
        JPanel panel = createStyledPanel("⚡ CHẾ ĐỘ CHƠI", 250, 120);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel modeDescription = new JLabel("<html><div style='text-align: center; color: #666; font-size: 11px;'>"
                + "Chọn ai sẽ đi trước trong ván chơi"
                + "</div></html>");
        modeDescription.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel chứa radio buttons - sử dụng GridLayout để cân đối
        JPanel radioPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        radioPanel.setOpaque(false);
        radioPanel.setMaximumSize(new Dimension(220, 70));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        userFirstButton = createStyledRadioButton("🧍 NGƯỜI ĐI TRƯỚC", true);
        aiFirstButton = createStyledRadioButton("🤖 MÁY ĐI TRƯỚC", false);

        modeGroup = new ButtonGroup();
        modeGroup.add(userFirstButton);
        modeGroup.add(aiFirstButton);

        // Đặt kích thước cố định cho các radio button
        userFirstButton.setPreferredSize(new Dimension(200, 30));
        aiFirstButton.setPreferredSize(new Dimension(200, 30));
        
        userFirstButton.setMaximumSize(new Dimension(200, 30));
        aiFirstButton.setMaximumSize(new Dimension(200, 30));

        radioPanel.add(userFirstButton);
        radioPanel.add(aiFirstButton);

        panel.add(Box.createVerticalStrut(5));
        panel.add(modeDescription);
        panel.add(Box.createVerticalStrut(10));
        panel.add(radioPanel);

        return panel;
    }

    private JRadioButton createStyledRadioButton(String text, boolean selected) {
        JRadioButton radio = new JRadioButton(text, selected);
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        radio.setForeground(TEXT_COLOR);
        radio.setOpaque(false);
        radio.setFocusPainted(false);
        radio.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Căn giữa nội dung trong radio button
        radio.setHorizontalTextPosition(SwingConstants.LEFT);
        radio.setIconTextGap(12);
        
        // Tạo custom icon với kích thước cân đối
        radio.setIcon(new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int iconSize = 16;
                int centerX = x;
                int centerY = y;
                
                if (radio.isSelected()) {
                    // Vòng tròn được chọn - màu chính
                    g2d.setColor(PRIMARY_COLOR);
                    g2d.fillOval(centerX, centerY, iconSize, iconSize);
                    
                    // Chấm trắng bên trong
                    g2d.setColor(Color.WHITE);
                    g2d.fillOval(centerX + 4, centerY + 4, iconSize - 8, iconSize - 8);
                    
                    // Viền
                    g2d.setColor(PRIMARY_COLOR.darker());
                    g2d.setStroke(new BasicStroke(1.5f));
                    g2d.drawOval(centerX, centerY, iconSize, iconSize);
                } else {
                    // Vòng tròn không được chọn - màu xám nhạt
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.fillOval(centerX, centerY, iconSize, iconSize);
                    
                    // Chấm trắng bên trong lớn hơn
                    g2d.setColor(Color.WHITE);
                    g2d.fillOval(centerX + 2, centerY + 2, iconSize - 4, iconSize - 4);
                    
                    // Viền xám
                    g2d.setColor(new Color(180, 180, 180));
                    g2d.setStroke(new BasicStroke(1.5f));
                    g2d.drawOval(centerX, centerY, iconSize, iconSize);
                }
            }

            @Override
            public int getIconWidth() {
                return 20; // Tăng khoảng cách icon
            }

            @Override
            public int getIconHeight() {
                return 16;
            }
        });
        
        return radio;
    }
    private JPanel createDifficultyPanel() {
        JPanel panel = createStyledPanel("🎯 ĐỘ KHÓ", 250, 90);
        
        // Panel nội dung
        JPanel contentPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 12));
        contentPanel.setOpaque(false);
        contentPanel.setMaximumSize(new Dimension(220, 60));

        JLabel label = new JLabel("Mức độ:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_COLOR);
        
        String[] difficulties = {"🎮 Dễ", "⚡ Trung bình", "🔥 Khó"};
        difficultyComboBox = new JComboBox<>(difficulties);
        difficultyComboBox.setSelectedIndex(1); // Mặc định chọn Trung bình
        
        // Styling cho combobox
        difficultyComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        difficultyComboBox.setBackground(Color.WHITE);
        difficultyComboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 210), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        difficultyComboBox.setFocusable(false);
        difficultyComboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        difficultyComboBox.setPreferredSize(new Dimension(120, 30));
        
        // Custom renderer để hiển thị đúng text
        difficultyComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );
                label.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
                if (isSelected) {
                    label.setBackground(PRIMARY_COLOR);
                    label.setForeground(Color.WHITE);
                } else {
                    label.setBackground(Color.WHITE);
                    label.setForeground(TEXT_COLOR);
                }
                return label;
            }
        });
        
        contentPanel.add(label);
        contentPanel.add(difficultyComboBox);
        
        panel.add(contentPanel);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = createStyledPanel("🎮 ĐIỀU KHIỂN", 250, 120);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        newGameButton = createStyledButton("🔄 Bắt Đầu Mới", SUCCESS_COLOR, 220, 45);
        exitButton = createStyledButton("🚪 Thoát Game", ACCENT_COLOR, 220, 45);

        newGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Thêm label mô tả để làm nổi bật
        JLabel controlDescription = new JLabel("<html><div style='text-align: center; color: #666; font-size: 11px;'>"
                + "Điều khiển trò chơi"
                + "</div></html>");
        controlDescription.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(8));
        panel.add(controlDescription);
        panel.add(Box.createVerticalStrut(12));
        panel.add(newGameButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(exitButton);

        return panel;
    }
    private JButton createStyledButton(String text, Color color, int width, int height) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color startColor, endColor;
                if (getModel().isPressed()) {
                    startColor = color.darker();
                    endColor = color.darker().darker();
                } else if (getModel().isRollover()) {
                    startColor = color.brighter();
                    endColor = color;
                } else {
                    startColor = color;
                    endColor = color.darker();
                }
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, startColor,
                    0, getHeight(), endColor
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(width, height));
        button.setMaximumSize(new Dimension(width, height));
        
        return button;
    }

    private JPanel createStatsPanel() {
        JPanel panel = createStyledPanel("📊 THỐNG KÊ", 250, 80); // Tăng chiều cao
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        // Tạo panel nội dung cho thống kê
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.setMaximumSize(new Dimension(220, 50));
        
        statsLabel = new JLabel("👤 0 - 🤖 0 - 🤝 0");
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 16)); // Tăng font size
        statsLabel.setForeground(PRIMARY_COLOR);
        statsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Thêm dòng mô tả nhỏ
        JLabel descriptionLabel = new JLabel("Thắng - Thua - Hòa");
        descriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        descriptionLabel.setForeground(LIGHT_TEXT);
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(statsLabel);
        contentPanel.add(Box.createVerticalStrut(3));
        contentPanel.add(descriptionLabel);
        
        panel.add(contentPanel);
        
        return panel;
    }

    private JPanel createStatusPanel() {
        JPanel panel = createStyledPanel("📱 TRẠNG THÁI", 250, 100);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        statusLabel = new JLabel("<html><div style='text-align: center;'>"
                + "<b style='color: #2C3E50;'>Người chơi đi trước</b><br>"
                + "<span style='color: #E74C3C; font-size: 14px;'>Lượt của bạn ❌</span>"
                + "</div></html>");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel turnIndicator = new JLabel("🎯 Đang chờ...");
        turnIndicator.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        turnIndicator.setForeground(LIGHT_TEXT);
        turnIndicator.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(turnIndicator);

        return panel;
    }

    private JPanel createStyledPanel(String title, int width, int height) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 240), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panel.setMaximumSize(new Dimension(width, height));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titleLabel);

        return panel;
    }

    // Getter methods
    public BoardPanel getBoardPanel() {
        return boardPanel;
    }

    public JLabel getStatusLabel() {
        return statusLabel;
    }

    public JButton getNewGameButton() {
        return newGameButton;
    }

    public JButton getExitButton() {
        return exitButton;
    }

    public JRadioButton getUserFirstButton() {
        return userFirstButton;
    }

    public JRadioButton getAiFirstButton() {
        return aiFirstButton;
    }

    public JComboBox<String> getDifficultyComboBox() {
        return difficultyComboBox;
    }

    public void updateScores(int userScore, int aiScore) {
        if (userScoreText != null) {
            userScoreText.setText(String.valueOf(userScore));
        }
        if (aiScoreText != null) {
            aiScoreText.setText(String.valueOf(aiScore));
        }
    }

    public void updateStats(int humanWins, int aiWins, int draws) {
        if (statsLabel != null) {
            statsLabel.setText(String.format("👤 %d - 🤖 %d - 🤝 %d", humanWins, aiWins, draws));
        }
    }

    public void updateGameStatus(boolean isUserTurn, boolean isUserFirst) {
        if (isUserFirst) {
            if (isUserTurn) {
                statusLabel.setText("<html><div style='text-align: center;'>"
                        + "<b style='color: #2C3E50;'>Người chơi đi trước</b><br>"
                        + "<span style='color: #E74C3C; font-size: 14px;'>Lượt của bạn ❌</span>"
                        + "</div></html>");
            } else {
                statusLabel.setText("<html><div style='text-align: center;'>"
                        + "<b style='color: #2C3E50;'>Người chơi đi trước</b><br>"
                        + "<span style='color: #3498DB; font-size: 14px;'>Máy đang suy nghĩ... 🤖</span>"
                        + "</div></html>");
            }
        } else {
            if (isUserTurn) {
                statusLabel.setText("<html><div style='text-align: center;'>"
                        + "<b style='color: #2C3E50;'>Máy đi trước</b><br>"
                        + "<span style='color: #E74C3C; font-size: 14px;'>Lượt của bạn ❌</span>"
                        + "</div></html>");
            } else {
                statusLabel.setText("<html><div style='text-align: center;'>"
                        + "<b style='color: #2C3E50;'>Máy đi trước</b><br>"
                        + "<span style='color: #3498DB; font-size: 14px;'>Máy đang suy nghĩ... 🤖</span>"
                        + "</div></html>");
            }
        }
    }

    public void showGameOver(String message, boolean isUserWinner) {
        String color = isUserWinner ? "#E74C3C" : "#3498DB";
        String icon = isUserWinner ? "🎉" : "🤖";
        statusLabel.setText("<html><div style='text-align: center;'>"
                + "<b style='color: " + color + "; font-size: 14px;'>" + icon + " " + message + "</b><br>"
                + "<span style='color: #7F8C8D; font-size: 11px;'>Chọn 'Bắt đầu mới' để chơi lại!</span>"
                + "</div></html>");
    }

    public void resetGameUI(boolean isUserFirst) {
        if (isUserFirst) {
            statusLabel.setText("<html><div style='text-align: center;'>"
                    + "<b style='color: #2C3E50;'>Người chơi đi trước</b><br>"
                    + "<span style='color: #E74C3C; font-size: 14px;'>Lượt của bạn ❌</span>"
                    + "</div></html>");
        } else {
            statusLabel.setText("<html><div style='text-align: center;'>"
                    + "<b style='color: #2C3E50;'>Máy đi trước</b><br>"
                    + "<span style='color: #3498DB; font-size: 14px;'>Đang chờ máy... 🤖</span>"
                    + "</div></html>");
        }
    }
}