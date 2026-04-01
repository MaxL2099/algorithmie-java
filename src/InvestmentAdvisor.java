import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.net.URI;
import java.net.http.*;
import java.util.*;
import java.util.List;

public class InvestmentAdvisor extends JFrame {

    // ⚠️  Créez votre clé gratuite sur https://console.groq.com → API Keys
    private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
    private static final String MODEL   = "llama-3.3-70b-versatile";

    private JTextField amountField;
    private JPanel resultsPanel;
    private JScrollPane scrollPane;
    private JButton analyzeBtn;

    private final Color BG      = new Color(10, 12, 20);
    private final Color CARD_BG = new Color(18, 22, 38);
    private final Color ACCENT  = new Color(99, 220, 180);
    private final Color ACCENT2 = new Color(100, 149, 237);
    private final Color TEXT    = new Color(230, 235, 245);
    private final Color MUTED   = new Color(120, 130, 160);
    private final Color GOLD    = new Color(255, 210, 80);
    private final Color GREEN   = new Color(80, 220, 130);
    private final Color RED     = new Color(255, 90, 100);

    public InvestmentAdvisor() {
        setTitle("💰 Conseiller Investissement IA · Groq");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 700);
        setMinimumSize(new Dimension(700, 550));
        setLocationRelativeTo(null);
        setBackground(BG);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(10, 12, 26), getWidth(), getHeight(), new Color(14, 20, 40));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(40, 55, 90, 40));
                g2.setStroke(new BasicStroke(0.5f));
                for (int x = 0; x < getWidth(); x += 40) g2.drawLine(x, 0, x, getHeight());
                for (int y = 0; y < getHeight(); y += 40) g2.drawLine(0, y, getWidth(), y);
            }
        };
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        topPanel.add(createInputSection(), BorderLayout.SOUTH);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setOpaque(false);
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        scrollPane = new JScrollPane(resultsPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        styleScrollBar(scrollPane.getVerticalScrollBar());

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        setContentPane(mainPanel);
        setVisible(true);
    }

    // ===================== UI =====================

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JLabel titleLabel = new JLabel("CONSEILLER INVESTISSEMENT IA") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, ACCENT, getWidth(), 0, ACCENT2);
                g2.setPaint(gp);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), 0, fm.getAscent());
            }
        };
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        titleLabel.setPreferredSize(new Dimension(500, 30));

        JLabel subLabel = new JLabel("Idées générées par IA · LLaMA 3 70B via Groq (gratuit)");
        subLabel.setFont(new Font("Serif", Font.ITALIC, 14));
        subLabel.setForeground(MUTED);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 4));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subLabel);

        JLabel emojiLabel = new JLabel("⚡", SwingConstants.RIGHT);
        emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));

        panel.add(textPanel, BorderLayout.CENTER);
        panel.add(emojiLabel, BorderLayout.EAST);
        panel.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 1, 0, new Color(60, 80, 130, 120)),
                BorderFactory.createEmptyBorder(0, 0, 20, 0)
        ));
        return panel;
    }

    private JPanel createInputSection() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 0, 24, 0));

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        inputRow.setOpaque(false);

        JLabel label = new JLabel("Montant disponible (€) :");
        label.setFont(new Font("Monospaced", Font.PLAIN, 13));
        label.setForeground(TEXT);

        amountField = new JTextField(16) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(22, 28, 50));
                g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                g2.setColor(new Color(70, 100, 160, 150));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                super.paintComponent(g);
            }
        };
        amountField.setFont(new Font("Monospaced", Font.PLAIN, 16));
        amountField.setForeground(ACCENT);
        amountField.setCaretColor(ACCENT);
        amountField.setOpaque(false);
        amountField.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        amountField.setPreferredSize(new Dimension(200, 42));

        analyzeBtn = createStyledButton("Analyser →");
        analyzeBtn.addActionListener(e -> analyzeAndShow());
        amountField.addActionListener(e -> analyzeAndShow());

        inputRow.add(label);
        inputRow.add(amountField);
        inputRow.add(analyzeBtn);

        wrapper.add(inputRow, BorderLayout.WEST);
        return wrapper;
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text) {
            private boolean hover = false;
            { addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                public void mouseExited(MouseEvent e)  { hover = false; repaint(); }
            }); }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c1 = !isEnabled() ? new Color(50,60,80) : hover ? new Color(80,200,160) : ACCENT;
                Color c2 = !isEnabled() ? new Color(50,60,80) : hover ? new Color(80,130,220) : ACCENT2;
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), 0, c2);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(isEnabled() ? Color.WHITE : MUTED);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
            }
        };
        btn.setFont(new Font("Monospaced", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(130, 42));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ===================== LOGIC =====================

    private void analyzeAndShow() {
        String text = amountField.getText().trim().replace(",", ".").replace("€", "").replace(" ", "");
        double amount;
        try {
            amount = Double.parseDouble(text);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            shakeField();
            showMessage("⚠  Veuillez entrer un montant valide (ex: 5000)", RED);
            return;
        }

        if (API_KEY.equals("VOTRE_CLE_GROQ_ICI")) {
            showMessage("⚠  Ajoutez votre clé Groq dans le code (variable API_KEY) · console.groq.com", GOLD);
            return;
        }

        analyzeBtn.setEnabled(false);
        analyzeBtn.setText("Chargement...");
        showLoading(amount);

        double finalAmount = amount;
        new Thread(() -> {
            try {
                List<InvestmentIdea> ideas = fetchIdeasFromGroq(finalAmount);
                SwingUtilities.invokeLater(() -> {
                    displayIdeas(finalAmount, ideas);
                    analyzeBtn.setEnabled(true);
                    analyzeBtn.setText("Analyser →");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    showMessage("❌  Erreur API : " + ex.getMessage(), RED);
                    analyzeBtn.setEnabled(true);
                    analyzeBtn.setText("Analyser →");
                });
            }
        }).start();
    }

    private List<InvestmentIdea> fetchIdeasFromGroq(double amount) throws Exception {
        String prompt = String.format(
                "Tu es un conseiller financier expert. L'utilisateur dispose de %.0f euros.\n" +
                        "Genere entre 5 et 8 idees d'investissement adaptees a ce montant pour faire fructifier cet argent.\n\n" +
                        "Reponds UNIQUEMENT avec un tableau JSON valide, sans texte avant ou apres, sans balises markdown.\n" +
                        "Format exact (respecte exactement ces champs) :\n" +
                        "[\n" +
                        "  {\n" +
                        "    \"emoji\": \"emoji unique representant l'idee\",\n" +
                        "    \"title\": \"Nom court de l'idee\",\n" +
                        "    \"description\": \"Description claire de 2-3 phrases.\",\n" +
                        "    \"tip\": \"Un conseil pratique court.\",\n" +
                        "    \"horizon\": \"ex: Court terme (1-2 ans)\",\n" +
                        "    \"risk\": \"Faible\",\n" +
                        "    \"expectedReturn\": \"ex: 5-8%% / an\",\n" +
                        "    \"minAmount\": 500\n" +
                        "  }\n" +
                        "]\n\n" +
                        "Regles importantes :\n" +
                        "- Le champ risk doit etre exactement l'un de : Nul, Faible, Moyen, Eleve, Tres eleve\n" +
                        "- Toutes les idees doivent etre realisables avec %.0f euros\n" +
                        "- Contexte : marche francais et europeen\n" +
                        "- Reponds UNIQUEMENT avec le JSON brut, rien d'autre",
                amount, amount
        );

        // Build request body (OpenAI-compatible format used by Groq)
        String body = "{" +
                "\"model\":\"" + MODEL + "\"," +
                "\"max_tokens\":2000," +
                "\"temperature\":0.7," +
                "\"messages\":[" +
                "{\"role\":\"system\",\"content\":\"Tu es un conseiller financier expert. Tu reponds uniquement en JSON valide, sans markdown.\"}," +
                "{\"role\":\"user\",\"content\":" + jsonString(prompt) + "}" +
                "]}";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + API_KEY)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception("HTTP " + response.statusCode() + " : " + response.body());
        }

        // Extract content from OpenAI-format response
        String raw = response.body();
        int contentIdx = raw.indexOf("\"content\":\"");
        if (contentIdx < 0) throw new Exception("Réponse inattendue de l'API");
        int start = contentIdx + 11;
        int end = raw.indexOf("\",\"role\"", start);
        if (end < 0) end = raw.lastIndexOf("\"}");
        String content = raw.substring(start, end)
                .replace("\\n", "\n")
                .replace("\\\"", "\"")
                .replace("\\\\", "\\")
                .trim();

        // Remove markdown fences if model added them anyway
        if (content.contains("```")) {
            content = content.replaceAll("(?s)```[a-z]*\\n?", "").replace("```", "").trim();
        }

        // Find JSON array
        int arrStart = content.indexOf('[');
        int arrEnd   = content.lastIndexOf(']');
        if (arrStart < 0 || arrEnd < 0) throw new Exception("JSON introuvable dans la réponse");
        content = content.substring(arrStart, arrEnd + 1);

        return parseIdeasFromJson(content);
    }

    // ===================== JSON PARSER (sans dépendance externe) =====================

    private List<InvestmentIdea> parseIdeasFromJson(String json) {
        List<InvestmentIdea> ideas = new ArrayList<>();
        json = json.trim();
        if (json.startsWith("[")) json = json.substring(1);
        if (json.endsWith("]"))  json = json.substring(0, json.length() - 1);

        // Split on object boundaries
        List<String> objects = splitJsonObjects(json);
        for (String obj : objects) {
            if (obj.trim().isEmpty()) continue;
            ideas.add(new InvestmentIdea(
                    extractField(obj, "emoji"),
                    extractField(obj, "title"),
                    extractField(obj, "description"),
                    extractField(obj, "tip"),
                    extractField(obj, "horizon"),
                    extractField(obj, "risk"),
                    extractField(obj, "expectedReturn"),
                    parseDouble(extractField(obj, "minAmount"))
            ));
        }
        return ideas;
    }

    private List<String> splitJsonObjects(String json) {
        List<String> objects = new ArrayList<>();
        int depth = 0;
        int start = -1;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') { if (depth == 0) start = i; depth++; }
            else if (c == '}') {
                depth--;
                if (depth == 0 && start >= 0) {
                    objects.add(json.substring(start, i + 1));
                    start = -1;
                }
            }
        }
        return objects;
    }

    private String extractField(String obj, String field) {
        String key = "\"" + field + "\"";
        int idx = obj.indexOf(key);
        if (idx < 0) return "—";
        int colon = obj.indexOf(':', idx + key.length());
        if (colon < 0) return "—";
        String rest = obj.substring(colon + 1).trim();
        if (rest.startsWith("\"")) {
            StringBuilder sb = new StringBuilder();
            int i = 1;
            while (i < rest.length()) {
                char c = rest.charAt(i);
                if (c == '\\' && i + 1 < rest.length()) { sb.append(rest.charAt(i + 1)); i += 2; }
                else if (c == '"') break;
                else { sb.append(c); i++; }
            }
            return sb.toString();
        } else {
            int end = rest.indexOf(',');
            int end2 = rest.indexOf('}');
            if (end < 0) end = end2;
            else if (end2 >= 0) end = Math.min(end, end2);
            return end > 0 ? rest.substring(0, end).trim() : rest.trim();
        }
    }

    private double parseDouble(String s) {
        try { return Double.parseDouble(s.replaceAll("[^0-9.]", "")); }
        catch (Exception e) { return 0; }
    }

    private String jsonString(String s) {
        return "\"" + s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "") + "\"";
    }

    // ===================== DISPLAY =====================

    private void showLoading(double amount) {
        resultsPanel.removeAll();
        JPanel card = new GlowCard(CARD_BG, ACCENT2.darker());
        card.setLayout(new FlowLayout(FlowLayout.LEFT, 14, 14));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel lbl = new JLabel("⚡  Analyse de " + formatAmount(amount) + " en cours par LLaMA 3 70B...");
        lbl.setForeground(ACCENT2);
        lbl.setFont(new Font("Monospaced", Font.PLAIN, 13));
        card.add(lbl);
        resultsPanel.add(card);
        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    private void displayIdeas(double amount, List<InvestmentIdea> ideas) {
        resultsPanel.removeAll();

        JPanel summary = new GlowCard(new Color(30, 45, 80), new Color(50, 90, 160, 80));
        summary.setLayout(new BorderLayout());
        summary.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        summary.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        JLabel left = new JLabel("⚡  " + formatAmount(amount) + "  ·  " + ideas.size() + " idées générées par LLaMA 3 70B");
        left.setFont(new Font("Monospaced", Font.BOLD, 13));
        left.setForeground(TEXT);
        JLabel right = new JLabel("Groq ✓  gratuit");
        right.setFont(new Font("Monospaced", Font.PLAIN, 11));
        right.setForeground(ACCENT);
        right.setHorizontalAlignment(SwingConstants.RIGHT);
        summary.add(left, BorderLayout.CENTER);
        summary.add(right, BorderLayout.EAST);
        resultsPanel.add(summary);
        resultsPanel.add(Box.createVerticalStrut(14));

        for (InvestmentIdea idea : ideas) {
            resultsPanel.add(createIdeaCard(idea));
            resultsPanel.add(Box.createVerticalStrut(10));
        }

        JPanel disc = new GlowCard(new Color(20, 25, 45), new Color(60, 60, 100, 80));
        disc.setLayout(new FlowLayout(FlowLayout.LEFT, 14, 10));
        disc.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        JLabel dLabel = new JLabel("⚠  Ces informations sont générées par IA et ne constituent pas un conseil financier professionnel.");
        dLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        dLabel.setForeground(MUTED);
        disc.add(dLabel);
        resultsPanel.add(disc);

        resultsPanel.revalidate();
        resultsPanel.repaint();
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
    }

    private JPanel createIdeaCard(InvestmentIdea idea) {
        Color borderColor;
        switch (idea.risk) {
            case "Nul": case "Faible": borderColor = GREEN; break;
            case "Moyen": borderColor = GOLD; break;
            default: borderColor = RED; break;
        }

        JPanel card = new GlowCard(CARD_BG, borderColor.darker());
        card.setLayout(new BorderLayout(0, 8));
        card.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titleRow.setOpaque(false);
        JLabel iconLabel = new JLabel(idea.emoji);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        JLabel titleLabel = new JLabel(idea.title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        titleLabel.setForeground(TEXT);
        titleRow.add(iconLabel);
        titleRow.add(titleLabel);
        titleRow.add(Box.createHorizontalStrut(6));
        titleRow.add(createBadge(idea.risk, borderColor));
        titleRow.add(createBadge("Rendement: " + idea.expectedReturn, ACCENT2));
        topRow.add(titleRow, BorderLayout.CENTER);

        JLabel minLabel = new JLabel("À partir de " + formatAmount(idea.minAmount));
        minLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
        minLabel.setForeground(MUTED);
        minLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        topRow.add(minLabel, BorderLayout.EAST);

        JTextArea desc = new JTextArea(idea.description);
        desc.setFont(new Font("SansSerif", Font.PLAIN, 13));
        desc.setForeground(new Color(175, 185, 210));
        desc.setOpaque(false);
        desc.setEditable(false);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setBorder(null);

        JPanel bottomSection = new JPanel(new BorderLayout());
        bottomSection.setOpaque(false);
        bottomSection.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        JLabel tipLabel = new JLabel("💡 " + idea.tip);
        tipLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        tipLabel.setForeground(new Color(160, 170, 200));
        JLabel horizonLabel = new JLabel("⏱ Horizon : " + idea.horizon);
        horizonLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
        horizonLabel.setForeground(MUTED);
        bottomSection.add(tipLabel, BorderLayout.NORTH);
        bottomSection.add(horizonLabel, BorderLayout.SOUTH);

        card.add(topRow, BorderLayout.NORTH);
        card.add(desc, BorderLayout.CENTER);
        card.add(bottomSection, BorderLayout.SOUTH);
        return card;
    }

    private void showMessage(String msg, Color color) {
        resultsPanel.removeAll();
        JPanel card = new GlowCard(new Color(20, 20, 35), color.darker());
        card.setLayout(new FlowLayout(FlowLayout.LEFT, 14, 14));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel lbl = new JLabel(msg);
        lbl.setForeground(color);
        lbl.setFont(new Font("Monospaced", Font.PLAIN, 13));
        card.add(lbl);
        resultsPanel.add(card);
        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    // ===================== HELPERS =====================

    private JLabel createBadge(String text, Color color) {
        JLabel badge = new JLabel(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 8, 8);
                super.paintComponent(g);
            }
        };
        badge.setFont(new Font("Monospaced", Font.PLAIN, 10));
        badge.setForeground(color);
        badge.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        badge.setOpaque(false);
        return badge;
    }

    private void shakeField() {
        final int[] counter = {0};
        javax.swing.Timer t = new javax.swing.Timer(30, null);
        t.addActionListener(e -> {
            counter[0]++;
            if (counter[0] > 10) { t.stop(); return; }
            Point p = amountField.getLocation();
            amountField.setLocation(p.x + (counter[0] % 2 == 0 ? 5 : -5), p.y);
        });
        t.start();
    }

    private void styleScrollBar(JScrollBar bar) {
        bar.setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override protected void configureScrollBarColors() {
                thumbColor = new Color(60, 90, 150, 120);
                trackColor = new Color(20, 25, 45);
            }
            @Override protected JButton createDecreaseButton(int o) { return emptyBtn(); }
            @Override protected JButton createIncreaseButton(int o) { return emptyBtn(); }
            private JButton emptyBtn() {
                JButton b = new JButton(); b.setPreferredSize(new Dimension(0, 0)); return b;
            }
        });
    }

    private String formatAmount(double amount) {
        if (amount >= 1_000_000) return String.format("%.1fM €", amount / 1_000_000);
        if (amount >= 1_000)     return String.format("%.0fK €", amount / 1_000);
        return String.format("%.0f €", amount);
    }

    // ===================== INNER CLASSES =====================

    static class InvestmentIdea {
        String emoji, title, description, tip, horizon, risk, expectedReturn;
        double minAmount;
        InvestmentIdea(String e, String t, String d, String tip, String h, String r, String ret, double min) {
            emoji = e; title = t; description = d; this.tip = tip;
            horizon = h; risk = r; expectedReturn = ret; minAmount = min;
        }
    }

    class GlowCard extends JPanel {
        Color bg, glowColor;
        GlowCard(Color bg, Color glowColor) { this.bg = bg; this.glowColor = glowColor; setOpaque(false); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int i = 6; i >= 0; i--) {
                g2.setColor(new Color(glowColor.getRed(), glowColor.getGreen(), glowColor.getBlue(), 10 + i * 5));
                g2.setStroke(new BasicStroke(i * 1.5f));
                g2.drawRoundRect(i, i, getWidth()-1-i*2, getHeight()-1-i*2, 14, 14);
            }
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
            g2.setColor(glowColor);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(InvestmentAdvisor::new);
    }
}